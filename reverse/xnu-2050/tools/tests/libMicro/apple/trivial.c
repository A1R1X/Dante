

#ifdef	__sun
#pragma ident	"@(#)trivial.c	1.0	08/17/06 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <stdbool.h>
#include <string.h>

#include "../libmicro.h"

#if DEBUG
# define debug(fmt, args...)	(void) fprintf(stderr, fmt "\n" , ##args)
#else
# define debug(fmt, args...)
#endif

typedef struct {
        int     ts_once;
} tsd_t;

static char *	optc; 
static bool 	opte = false;
static int 		optt = 1;

int
benchmark_init()
{
	debug("benchmark_init\n");
	

	(void) sprintf(lm_optstr, "c:et:");
	

	lm_tsdsize = sizeof (tsd_t);

	(void) sprintf(lm_usage,
		"		[-c string]\n"
		"		[-e] optional parameter\n"
	    "       [-t int (default 1)]\n"
	    "notes: measures nothing\n");
	
	optc = malloc(20);
	return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
	debug("benchmark_optswitch\n");
	
	switch (opt) {
	case 'c':
		strncpy(optc, optarg, 20);
		debug("optc = %s\n", optc);
		break;
	case 'e':
		opte = true;
		debug("opte = %s\n", opte? "true": "false");
		break;
	case 't':
		optt = sizetoint(optarg);
		debug("optt = %d\n", optt);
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
	

	tsd_t			*ts = (tsd_t *)tsd;
	ts->ts_once = optt;
	debug("benchmark_initworker: ts_once = %i\n",ts->ts_once);	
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
	

	tsd_t			*ts = (tsd_t *)tsd;
	int			i;
	
	debug("in to benchmark - optB = %i : ts_once = %i\n", lm_optB, ts->ts_once);
	for (i = 0; i < lm_optB; i++) {
		

		 ts->ts_once++;
	}
	res->re_count = i;
	debug("out of benchmark - optB = %i : ts_once = %i\n", lm_optB, ts->ts_once);

	return (0);
}

int
benchmark_finibatch(void *tsd)
{
	tsd_t			*ts = (tsd_t *)tsd;
	

	ts->ts_once = optt;
	debug("benchmark_finibatch: ts_once = %i\n",ts->ts_once);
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
	free(optc);
	return (0);
}

