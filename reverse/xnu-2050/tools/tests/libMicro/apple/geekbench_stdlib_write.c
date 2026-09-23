

#ifdef	__sun
#pragma ident	"@(#)geekbench_stdlib_write.c	1.0	08/17/06 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <string.h>

#include "../libmicro.h"

typedef struct {
        int     ts_once;
} tsd_t;

unsigned char * arena;
unsigned int    arenaSize = 1048576;

static int 	optt = 1;

int
benchmark_initbatch(void *tsd)
{
	

	
	
	return (0);
}

int
benchmark_finirun()
{
	(void) fprintf(stderr, "benchmark_finirun\n");
	return (0);
}

int
benchmark_init()
{
	(void) fprintf(stderr, "benchmark_init\n");
	

	(void) sprintf(lm_optstr, "t:");
	

	lm_tsdsize = sizeof (tsd_t);

	(void) sprintf(lm_usage,
	    "       [-t int (default 1)]\n"
	    "notes: measures nothing\n");
	return (0);
}

int
benchmark_fini()
{
	(void) fprintf(stderr, "benchmark_fini\n");
	return (0);
}

int
benchmark_finibatch(void *tsd)
{
	tsd_t			*ts = (tsd_t *)tsd;
	

	ts->ts_once = optt;
	
	return (0);
}

char *
benchmark_result()
{
	static char		result = '\0';
	(void) fprintf(stderr, "benchmark_result\n");
	return (&result);
}

int
benchmark_finiworker(void *tsd)
{
	
	
	return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
	(void) fprintf(stderr, "benchmark_optswitch\n");
	
	switch (opt) {
	case 't':
		optt = sizetoint(optarg);
		break;
	default:
		return (-1);
	}
	return (0);
}

int
benchmark_initworker(void *tsd)
{
	

	
	
	
	arena = ( unsigned char * )malloc( arenaSize);
	return (0);
}

int
benchmark_initrun()
{
	
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	

	
	int			i;
	
	
	for (i = 0; i < lm_optB; i++) {
		

		 
		 memset( arena, 0, arenaSize );
	}
	res->re_count = i;
	

	return (0);
}
