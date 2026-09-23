

#ifdef	__sun
#pragma ident	"@(#)socket.c	1.3	05/08/04 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>

#include "../libmicro.h"

typedef struct {
	int fd;
	char* file;
} tsd_t;

int
benchmark_initbatch(void *tsd)
{
	return (0);
}

int
benchmark_finirun()
{
	return (0);
}

int
benchmark_init()
{
	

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
	return (0);
}

char *
benchmark_result()
{
	static char		result = '\0';
	(void) fprintf(stderr, "null_call (getppid)\n");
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
	return (0);
}

int
benchmark_initworker(void *tsd)
{
	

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
		

		getppid();
	}
	res->re_count = i;

	return (0);
}
