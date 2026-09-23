

#import "PowerSubscriptions.h"
#import "PowerConfig.h"
#import "DebugLog.h"

static NSString * const kPWSubsKey = @"power_subscriptions";
static NSString * const kPWManualKey = @"power_configs";
static const NSTimeInterval kPWRefreshEvery = 3600;          
static const NSTimeInterval kPWRetryAfterFailure = 10 * 60;

@implementation PowerSubscriptions {
    dispatch_queue_t _queue;       
    volatile BOOL _refreshing;
    NSTimeInterval _lastAttempt;
}

+ (instancetype)shared {
    static PowerSubscriptions *s;
    static dispatch_once_t once;
    dispatch_once(&once, ^{ s = [[PowerSubscriptions alloc] init]; });
    return s;
}

- (instancetype)init {
    self = [super init];
    if (self) _queue = dispatch_queue_create("org.dante.power.subs", NULL);
    return self;
}

#pragma mark - Хранение

- (NSArray *)stored {
    return [[NSUserDefaults standardUserDefaults] objectForKey:kPWSubsKey] ?: @[];
}

- (void)store:(NSArray *)subs {
    NSUserDefaults *ud = [NSUserDefaults standardUserDefaults];
    [ud setObject:subs forKey:kPWSubsKey];
    [ud synchronize];
}

- (NSArray *)allLines {
    NSMutableArray *out = [NSMutableArray array];
    NSMutableSet *seen = [NSMutableSet set];
    NSArray *manual = [[NSUserDefaults standardUserDefaults] objectForKey:kPWManualKey] ?: @[];
    for (NSString *l in manual) if (![seen containsObject:l]) { [seen addObject:l]; [out addObject:l]; }
    @synchronized (self) {
        for (NSDictionary *sub in [self stored]) {
            for (NSString *l in [sub objectForKey:@"lines"]) {
                if (![seen containsObject:l]) { [seen addObject:l]; [out addObject:l]; }
            }
        }
    }
    return out;
}

- (NSArray *)subscriptions {
    NSMutableArray *out = [NSMutableArray array];
    @synchronized (self) {
        for (NSDictionary *sub in [self stored]) {
            NSMutableDictionary *d = [NSMutableDictionary dictionaryWithDictionary:sub];
            [d setObject:@([[sub objectForKey:@"lines"] count]) forKey:@"count"];
            [d removeObjectForKey:@"lines"];
            [out addObject:d];
        }
    }
    return out;
}

- (BOOL)removeAtIndex:(NSUInteger)index {
    @synchronized (self) {
        NSMutableArray *subs = [NSMutableArray arrayWithArray:[self stored]];
        if (index >= subs.count) return NO;
        [subs removeObjectAtIndex:index];
        [self store:subs];
    }
    return YES;
}

#pragma mark - Загрузка

static NSArray *PWFetchLines(NSString *urlText, NSString **error) {
    NSURL *url = [NSURL URLWithString:urlText];
    if (!url) { if (error) *error = @"это не URL"; return nil; }
    NSURLRequest *request = [NSURLRequest requestWithURL:url
                                             cachePolicy:NSURLRequestReloadIgnoringLocalCacheData
                                         timeoutInterval:20];
    NSURLResponse *response = nil;
    NSError *err = nil;
    NSData *body = [NSURLConnection sendSynchronousRequest:request returningResponse:&response error:&err];
    NSInteger code = [response isKindOfClass:[NSHTTPURLResponse class]]
                   ? [(NSHTTPURLResponse *)response statusCode] : 0;
    if (!body.length || (code && code != 200)) {
        if (error) *error = err.localizedDescription ?: [NSString stringWithFormat:@"HTTP %ld", (long)code];
        return nil;
    }
    NSString *text = [[NSString alloc] initWithData:body encoding:NSUTF8StringEncoding];
    if (!text) { if (error) *error = @"ответ не похож на текст"; return nil; }
    
    
    NSArray *lines = [PowerConfig linesFromText:text];
    if (!lines.count) { if (error) *error = @"в списке ни одного сервера"; return nil; }
    return lines;
}

- (NSString *)addURL:(NSString *)url error:(NSString **)error {
    NSString *err = nil;
    NSArray *lines = PWFetchLines(url, &err);
    if (!lines) { if (error) *error = err; return nil; }
    NSUInteger total;
    @synchronized (self) {
        NSMutableArray *subs = [NSMutableArray arrayWithArray:[self stored]];
        NSDictionary *entry = @{ @"url": url, @"lines": lines,
                                 @"fetchedAt": @([NSDate timeIntervalSinceReferenceDate]) };
        NSUInteger existing = NSNotFound;
        for (NSUInteger i = 0; i < subs.count; i++) {
            if ([[[subs objectAtIndex:i] objectForKey:@"url"] isEqualToString:url]) { existing = i; break; }
        }
        if (existing != NSNotFound) [subs replaceObjectAtIndex:existing withObject:entry];
        else [subs addObject:entry];
        [self store:subs];

        
        NSUserDefaults *ud = [NSUserDefaults standardUserDefaults];
        NSMutableArray *manual = [NSMutableArray arrayWithArray:[ud objectForKey:kPWManualKey] ?: @[]];
        NSUInteger before = manual.count;
        [manual removeObjectsInArray:lines];
        if (manual.count != before) {
            [ud setObject:manual forKey:kPWManualKey];
            [ud synchronize];
        }
        total = subs.count;
    }
    DCon(@"repo: source added, %lu payloads", (unsigned long)lines.count);
    return [NSString stringWithFormat:@"серверов %lu, подписок %lu", (unsigned long)lines.count, (unsigned long)total];
}

- (NSString *)refreshIndex:(NSUInteger)i added:(NSUInteger *)addedOut removed:(NSUInteger *)removedOut {
    NSDictionary *sub;
    @synchronized (self) {
        NSArray *subs = [self stored];
        if (i >= subs.count) return nil;
        sub = [subs objectAtIndex:i];
    }
    NSString *url = [sub objectForKey:@"url"];
    NSString *err = nil;
    NSArray *lines = PWFetchLines(url, &err);
    NSTimeInterval now = [NSDate timeIntervalSinceReferenceDate];
    @synchronized (self) {
        NSMutableArray *subs = [NSMutableArray arrayWithArray:[self stored]];
        
        NSUInteger at = NSNotFound;
        for (NSUInteger k = 0; k < subs.count; k++) {
            if ([[[subs objectAtIndex:k] objectForKey:@"url"] isEqualToString:url]) { at = k; break; }
        }
        if (at == NSNotFound) return nil;
        NSMutableDictionary *d = [NSMutableDictionary dictionaryWithDictionary:[subs objectAtIndex:at]];
        [d setObject:@(now) forKey:@"triedAt"];
        if (!lines) {
            [d setObject:err ?: @"ошибка" forKey:@"lastError"];
            [subs replaceObjectAtIndex:at withObject:d];
            [self store:subs];
            return [NSString stringWithFormat:@"%@ — не обновилась (%@), оставлен прежний список", url, err];
        }
        NSArray *old = [d objectForKey:@"lines"] ?: @[];
        NSUInteger added = 0, removed = 0;
        for (NSString *l in lines) if (![old containsObject:l]) added++;
        for (NSString *l in old) if (![lines containsObject:l]) removed++;
        [d setObject:lines forKey:@"lines"];
        [d setObject:@(now) forKey:@"fetchedAt"];
        [d removeObjectForKey:@"lastError"];
        [subs replaceObjectAtIndex:at withObject:d];
        [self store:subs];
        if (addedOut) *addedOut += added;
        if (removedOut) *removedOut += removed;
        return [NSString stringWithFormat:@"%@ — %lu серверов (+%lu −%lu)", url,
                (unsigned long)lines.count, (unsigned long)added, (unsigned long)removed];
    }
}

- (NSString *)refreshAllOnQueue {
    NSUInteger count;
    @synchronized (self) { count = [self stored].count; }
    if (!count) return @"repo: no sources";
    NSMutableArray *report = [NSMutableArray array];
    NSUInteger added = 0, removed = 0, failed = 0;
    for (NSUInteger i = 0; i < count; i++) {
        NSString *r = [self refreshIndex:i added:&added removed:&removed];
        if (r) [report addObject:r];
        if ([r rangeOfString:@"не обновилась"].location != NSNotFound) failed++;
    }
    NSUInteger total = [self allLines].count;
    DCon(@"repo: %lu/%lu sources synced, %lu payloads (+%lu -%lu)", (unsigned long)(count - failed),
         (unsigned long)count, (unsigned long)total, (unsigned long)added, (unsigned long)removed);
    DLog(@"[power] подписки обновлены: %@", [report componentsJoinedByString:@"; "]);
    
    NSString *summary = failed == count
        ? @"repo: sync failed"
        : [NSString stringWithFormat:@"repo: %lu payloads (+%lu -%lu)", (unsigned long)total,
           (unsigned long)added, (unsigned long)removed];
    return [[@[summary] arrayByAddingObjectsFromArray:report] componentsJoinedByString:@"\n"];
}

- (NSString *)refreshAllNow {
    __block NSString *r;
    dispatch_sync(_queue, ^{ @autoreleasepool { r = [self refreshAllOnQueue]; } });
    return r;
}

- (void)refreshIfStale {
    if (_refreshing) return;
    NSTimeInterval now = [NSDate timeIntervalSinceReferenceDate];
    if (now - _lastAttempt < 60) return;                 
    BOOL due = NO;
    @synchronized (self) {
        for (NSDictionary *sub in [self stored]) {
            double fetched = [[sub objectForKey:@"fetchedAt"] doubleValue];
            double tried = [[sub objectForKey:@"triedAt"] doubleValue];
            BOOL failed = [sub objectForKey:@"lastError"] != nil;
            if (now - fetched >= kPWRefreshEvery && (!failed || now - tried >= kPWRetryAfterFailure)) {
                due = YES;
                break;
            }
        }
    }
    if (!due) return;
    _refreshing = YES;
    _lastAttempt = now;
    dispatch_async(_queue, ^{
        @autoreleasepool {
            [self refreshAllOnQueue];
            self->_refreshing = NO;
        }
    });
}

@end
