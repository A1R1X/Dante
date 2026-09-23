

#import <Foundation/Foundation.h>
#import "PowerConfig.h"
#import "PowerSession.h"

int main(int argc, const char *argv[]) {
    @autoreleasepool {
        if (argc < 2) {
            fprintf(stderr, "usage: %s vless://... [vless://...]\n", argv[0]);
            return 2;
        }
        for (int i = 1; i < argc; i++) {
            PowerConfig *c = [PowerConfig configFromURI:@(argv[i])];
            if (!c) { printf("%-40s не разобрался\n", argv[i]); continue; }
            if (![c isSupported]) {
                printf("%-40s не поддержан: %s\n", [c.name UTF8String],
                       [[c unsupportedReason] UTF8String]);
                continue;
            }
            printf("%-40s (%s:%u) пробую...\n", [c.name UTF8String],
                   [c.host UTF8String], c.port);
            PowerSession *s = [[PowerSession alloc] initWithConfig:c];
            int ms = 0;
            PWProbeResult r = [s probeThroughHost:@"www.google.com" port:80
                                          timeout:10.0 latencyMillis:&ms];
            printf("  -> %s (%d мс)\n", r == PWProbeOK ? "OK" :
                   r == PWProbeNoRoute ? "сеть не пускает" :
                   r == PWProbeTLSFailed ? "TLS не встал" :
                   r == PWProbeRejected ? "сервер отказал" : "не поддержан", ms);
        }
    }
    return 0;
}
