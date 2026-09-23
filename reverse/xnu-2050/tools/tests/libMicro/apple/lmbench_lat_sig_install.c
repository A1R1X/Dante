

#ifdef	__sun
#pragma ident	"@(#)lmbench_lat_sig_install.c	1.0	08/16/06 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <setjmp.h>
#include <signal.h>

#include "../libmicro.h"

 
static int optp = 1;
static int optw = 0;
static int optn = -1;

u_int64_t	caught, n;
double	adj;
void	handler(int s) { }
jmp_buf	prot_env;

typedef struct {
        int     ts_once;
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
	    "       [-p <parallelism>]\n"	    
	    "       [-w <warmup>]\n"
	    "       [-n <repetitions>]\n"
	    "notes: measures lmbench lat_sig install\n");
	lm_defB = 1;   
	return (0);
}

int
benchmark_fini()
{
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
	
	switch (opt) {
	case 'w':
		optw = sizetoint(optarg);
		break;
	case 'n':
		optn = sizetoint(optarg);
		break;
	case 'p':
		optp = sizetoint(optarg);
		break;
	default:
		return (-1);
	}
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
	

	struct	sigaction sa, old;
	int i;
	
	for (i = 0; i < lm_optB; i++) {
		sa.sa_handler = handler;
		sigemptyset(&sa.sa_mask);	
		sa.sa_flags = 0;
		sigaction(SIGUSR1, &sa, &old);
	}
	res->re_count = i;

	return (0);
}
