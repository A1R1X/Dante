

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <stdbool.h>
#include <errno.h>
#include <string.h>

#include "../libmicro.h"
#include <grp.h>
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

static int  optRecords =    10;  

static char *default_gprefix = "ds_test_group";

#define GROUPNAME_LEN	30
static char *grpname_list;

int
benchmark_init()
{
    debug("benchmark_init");
    (void) sprintf(lm_optstr,  "l:r:g:");

    lm_tsdsize = sizeof (tsd_t);
    lm_defB = 100;

    (void) sprintf(lm_usage,
                "\n     ------- getgrnam specific options (default: *)\n"
                "       [-r total number of group records (10*)]\n"
                "       [-g group prefix(ds_test_group)]\n"
                "\n" );
    return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
    debug("benchmark_optswitch");

    switch (opt) {
    case 'r':    
        optRecords = atoi(optarg);
        debug("optRecords = %d\n", optRecords);
        break;

    case 'l':
        gL1CacheEnabled = atoi(optarg);
        break;

    case 'g':	
	default_gprefix = strdup(optarg);
	debug("default_gprefix = %s\n", default_gprefix);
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

    
    
    grpname_list = malloc( optRecords * GROUPNAME_LEN );
    if (!grpname_list) {
        debug ("malloc error");
        exit (1);
    }

    for (i = 0; i < optRecords; i++) {
        sprintf(&grpname_list[i*GROUPNAME_LEN], "%s%d", default_gprefix, i+1);
        debug("creating group name %s", &grpname_list[i*GROUPNAME_LEN]);
    }

    return (0);
}

int
benchmark(void *tsd, result_t *res)
{
    int          i, err;
    struct group *grp = NULL;

    res->re_errors = 0;

    debug("in to benchmark - optB = %i", lm_optB);
    srandom(getpid());

    for (i = 0; i < lm_optB; i++) {
        int index = (random() % optRecords) * GROUPNAME_LEN;

        if (lm_optT > 1) {
            struct group gd;
            struct group *grp_ptr = &gd;
            struct group *tmp_ptr;
            char gbuf[BUFSIZE];

            err = getgrnam_r( &grpname_list[index], grp_ptr, gbuf, BUFSIZE, &tmp_ptr);
            
            
            if (err) {
                debug("error: %s -> %s",  &grpname_list[index], strerror(err));
                res->re_errors++;
            }
            else if ( !tmp_ptr) {
                debug("not found: %s",  &grpname_list[index] );
                res->re_errors++;
            }
        }
        else {
            errno = 0;
            grp = getgrnam( &grpname_list[index] );

            if (!grp) {
                if (errno) {
                    debug("error: %s -> %s", &grpname_list[index], strerror(errno));
                    res->re_errors++;
                }
                else {
                    debug("not found: %s",  &grpname_list[index] );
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
    
    debug("benchmark_finiworker: deallocating structures");

    free (grpname_list);

    return (0);
}

char *
benchmark_result()
{
    static char    result = '\0';
    debug("benchmark_result");
    return (&result);
}

