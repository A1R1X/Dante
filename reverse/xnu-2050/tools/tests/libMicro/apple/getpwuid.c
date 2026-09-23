

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <stdbool.h>
#include <errno.h>
#include <string.h>

#include "../libmicro.h"
#include <pwd.h>

#if DEBUG
# define debug(fmt, args...)    (void) fprintf(stderr, fmt "\n" , ##args)
#else
# define debug(fmt, args...)
#endif

extern int gL1CacheEnabled;

typedef struct {
} tsd_t;

#define BUFSIZE 200
#define INVALID_ID  -1

static uid_t  uid_min = INVALID_ID;
static int    uid_range = 0;  

static int    optCachehit =   100;  

int
benchmark_init()
{
    debug("benchmark_init");
    (void) sprintf(lm_optstr, "l:c:u:");

    lm_tsdsize = sizeof (tsd_t);
    lm_defB = 100;

    (void) sprintf(lm_usage,
                "\n     ------- getpwuid specific options (default: *)\n"
                "       [-c hitrate%% (100%%*)]\n"
                "       [-u UID range (min-max)]\n"
                "       [-l]\n"
                "\n" );
    return (0);
}

int
parse_range(uid_t *min, int *offset, char *buf)
{
    char *value, *tmp_ptr = strdup(buf);
    int range=0;
    debug("parse_range");

    value = strsep(&tmp_ptr, "-");
    *min = atoi(value);
    debug("min = %d", *min);
    if (tmp_ptr) {
        value = strsep(&tmp_ptr, "-");
        range = atoi(value);
        if (range < *min) {
            printf("max id should be larger than min id\n");
            return -1;
        }
        *offset = range - *min + 1;
        debug("range = %d", *offset);
    }
    else {
        printf("argument should be in the form of min-max\n");
        return -1;
    }

    return 0;
}

int
benchmark_optswitch(int opt, char *optarg)
{
    debug("benchmark_optswitch");

    switch (opt) {
    case 'c':    
        optCachehit = atoi(optarg);
        debug("optCachehit = %d\n", optCachehit);
        if (optCachehit > 100 || optCachehit < 0) {
            printf("cache hit rate should be in between 0%% and 100%%");
            return (-1);
        }
        break;
            
    case 'l':
        gL1CacheEnabled = atoi(optarg);
        break;

    case 'u':    
        return parse_range( &uid_min, &uid_range, optarg);
        break;

    default:
        return -1;
    }

    return 0;
}

int
benchmark_initrun()
{
    uid_t i, range;
    struct passwd *passwd = NULL;

    debug("\nbenchmark_initrun");

    
    if (optCachehit < 100) {
    
        range = (int) ((float) uid_range * ((float) optCachehit / 100));
        for (i = uid_min; i < uid_min+range; i++)
            passwd = getpwuid( i );
    }

    return (0);
}

int
benchmark(void *tsd, result_t *res)
{
    int         i, err;
    struct passwd *passwd = NULL;

    res->re_errors = 0;

    debug("in to benchmark - optB = %i", lm_optB);
    for (i = 0; i < lm_optB; i++) {
        uid_t uid = uid_min + random() % uid_range ;

        
        
        if (lm_optT > 1) {
            struct passwd pd;
            struct passwd *pwd_ptr = &pd;
            struct passwd *tmp_ptr;
            char pbuf[BUFSIZE];

            err = getpwuid_r( uid, pwd_ptr, pbuf, BUFSIZE, &tmp_ptr );
            if (err) {
                debug("error: %s", strerror(err));
                res->re_errors++;
            }
            else if (!tmp_ptr) {
                debug("not found: UID %d", uid);
                res->re_errors++;
            }
        }
        else {
            errno = 0;
            passwd = getpwuid( uid );

            if (!passwd) {
                if (errno) {
                    debug("error: %s", strerror(errno));
                    res->re_errors++;
                }
                else {
                    debug("not found: UID %d", uid);
                    res->re_errors++;
                }
            }
        }
    }
    res->re_count = i;

    return (0);
}

int
benchmark_finirun(void *tsd)
{
    
    debug("benchmark_finirun ");

    return (0);
}

char *
benchmark_result()
{
    static char    result = '\0';
    debug("benchmark_result");
    return (&result);
}

