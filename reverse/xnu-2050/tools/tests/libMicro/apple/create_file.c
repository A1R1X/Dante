

#ifdef	__sun
#pragma ident	"@(#)trivial.c	1.0	08/17/06 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <stdbool.h>
#include <string.h>

#include <fcntl.h>

#include "../libmicro.h"

#if DEBUG
# define debug(fmt, args...)	(void) fprintf(stderr, fmt "\n" , ##args)
#else
# define debug(fmt, args...)
#endif

#define MAXPATHLEN	1024

typedef struct {
        int     ts_once;
} tsd_t;

static char *	optf; 

int
benchmark_init()
{
	debug("benchmark_init\n");
	

	(void) sprintf(lm_optstr, "f:");
	

	lm_tsdsize = sizeof (tsd_t);

	(void) sprintf(lm_usage,
		"		-f filename\n"
	    "notes: measures file creation using open(2)\n");
	
	optf = malloc(MAXPATHLEN);
	sprintf(optf, "/tmp/create_file_%d", getpid());
	return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
	debug("benchmark_optswitch\n");
	
	switch (opt) {
	case 'f':
		strncpy(optf, optarg, 20);
		(void)fprintf(stderr, "optf = %s\n", optf);
		break;
	default:
		return (-1);
	}
	return (0);
}

int
benchmark_initrun()
{
	debug("benchmark_initrun\n");
	return (0);
}

int
benchmark_initworker(void *tsd)
{
	

	return (0);
}

int
benchmark_initbatch(void *tsd)
{
	

	tsd_t			*ts = (tsd_t *)tsd;
	
	 ts->ts_once++;
	 ts->ts_once--;
	debug("benchmark_initbatch: ts_once = %i\n",ts->ts_once);
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	

	int			i;
	
	debug("in to benchmark - optB = %i : ts_once = %i\n", lm_optB, ts->ts_once);
	for (i = 0; i < lm_optB; i++) {
		 if (!open(optf, O_CREAT))
		 	res->re_errors++;
	}
	res->re_count = i;
	debug("out of benchmark - optB = %i : ts_once = %i\n", lm_optB, ts->ts_once);

	return (0);
}

int
benchmark_finibatch(void *tsd)
{

	return (0);
}

int
benchmark_finiworker(void *tsd)
{
	tsd_t			*ts = (tsd_t *)tsd;
	
	 ts->ts_once++;
	 ts->ts_once--;
	debug("benchmark_finiworker: ts_once = %i\n",ts->ts_once);
	return (0);
}

char *
benchmark_result()
{
	static char		result = '\0';
	debug("benchmark_result\n");
	return (&result);
}

int
benchmark_finirun()
{
	debug("benchmark_finirun\n");
	return (0);
}

int
benchmark_fini()
{
	debug("benchmark_fini\n");
	free(optf);
	return (0);
}

