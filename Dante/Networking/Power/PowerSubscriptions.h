

#import <Foundation/Foundation.h>

@interface PowerSubscriptions : NSObject

+ (instancetype)shared;

- (NSArray *)allLines;

- (NSString *)addURL:(NSString *)url error:(NSString **)error;

- (NSArray *)subscriptions;
- (BOOL)removeAtIndex:(NSUInteger)index;

- (NSString *)refreshAllNow;

- (void)refreshIfStale;

@end
