

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <stdbool.h>
#include <errno.h>
#include <string.h>

#include "../libmicro.h"
#include <membership.h>
#include <pwd.h>
#include <uuid/uuid.h>

#if DEBUG
# define debug(fmt, args...)    (void) fprintf(stderr, fmt "\n" , ##args)
#else
# define debug(fmt, args...)
#endif

extern int gL1CacheEnabled;

typedef struct {
} tsd_t;

#define BUFSIZE 200

static int  optRecords =    100;  
static int  optCachehit =   100;  

static char *default_uprefix = "local_test_";

#define USERNAME_LEN	20
static char *username_list;

int
benchmark_init()
{
    debug("benchmark_init");
    (void) sprintf(lm_optstr,  "l:c:r:u:");

    lm_tsdsize = sizeof (tsd_t);
    lm_defB = 100;

    (void) sprintf(lm_usage,
                "\n     ------- getpwnam specific options (default: *)\n"
                "       [-c hitrate%% (100%%*)]\n"
                "       [-r total number of records (100*)]\n"
		"	[-u username_prefix (local_test_)]\n"
                "\n" );
    return (0);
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

    case 'r':    
        optRecords = atoi(optarg);
        debug("optRecords = %d\n", optRecords);
        break;

    case 'u':
	default_uprefix = strdup(optarg);
	debug("default_uprefix = %s\n", default_uprefix);
	break;

    default:
        return -1;
    }

    return 0;
}

int
benchmark_initrun()
{
    int i;

    debug("\nbenchmark_initrun");

    
    if (optCachehit < 100) {
        optRecords  = (int) ((float) optRecords * ((float) optCachehit / 100));
        debug("# of records adjusted to %d for cache hit rate %d%%\n", optRecords, optCachehit);
    }

    
    
    if (lm_optB < optRecords) {
        lm_optB = optRecords;
        debug("Adjusting batch size to %d to match the lookups required in benchmark run\n", lm_optB);
    }

    
    
    username_list = malloc( optRecords * USERNAME_LEN );
    if (!username_list) {
        debug ("malloc error");
        exit (1);
    }

    for (i = 0; i < optRecords; i++) {
        sprintf(&username_list[i*USERNAME_LEN], "%s%d", default_uprefix, i+1);
        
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
        int index = (random() % optRecords) * USERNAME_LEN;

        if (lm_optT > 1) {
            struct passwd pd;
            struct passwd *pwd_ptr = &pd;
            struct passwd *tmp_ptr;
            char pbuf[BUFSIZE];

            err = getpwnam_r( &username_list[index], pwd_ptr, pbuf, BUFSIZE, &tmp_ptr);
            if (err) {
                printf("error: %s -> %s", &username_list[index], strerror(err));
                res->re_errors++;
            }
            else if (!tmp_ptr) {
                debug("not found: %s", &username_list[index]);
                res->re_errors++;
            }
        }
        else {
            errno = 0;
            passwd = getpwnam( &username_list[index] );

            if (!passwd) {
                if (errno) {
                    debug("error: %s -> %s", &username_list[index], strerror(errno));
                    res->re_errors++;
                }
                else {
                    debug("not found: %s", &username_list[index]);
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
    
    debug("benchmark_finirun: deallocating structures");

    free (username_list);

    return (0);
}

char *
benchmark_result()
{
    static char    result = '\0';
    debug("benchmark_result");
    return (&result);
}

