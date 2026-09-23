

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <stdbool.h>
#include <errno.h>
#include <string.h>
#include <netdb.h>

#include "../libmicro.h"

#if DEBUG
# define debug(fmt, args...)    (void) fprintf(stderr, fmt "\n" , ##args)
#else
# define debug(fmt, args...)
#endif

extern int gL1CacheEnabled;

typedef struct {
} tsd_t;

int
benchmark_init()
{
    debug("benchmark_init");

    (void) sprintf(lm_optstr,  "l:");
    lm_tsdsize = sizeof (tsd_t);
    lm_defB = 100;

    return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
    debug("benchmark_optswitch");

    switch (opt) {
        case 'l':
            gL1CacheEnabled = atoi(optarg);
            break;
    }

    return 0;
}

int
benchmark_initrun()
{
    debug("\nbenchmark_initrun");

    return (0);
}

int
benchmark(void *tsd, result_t *res)
{
    int         i, err;
    struct addrinfo *addi;

    res->re_errors = 0;

    debug("in to benchmark - optB = %i", lm_optB);
    for (i = 0; i < lm_optB; i++) {

        err = getaddrinfo(NULL, "ssh", NULL, &addi);

        if (err) {
            debug("error: %s", gai_strerror(err));
            res->re_errors++;
        }

        freeaddrinfo (addi);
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

