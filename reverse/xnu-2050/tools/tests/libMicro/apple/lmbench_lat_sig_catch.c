

#ifdef	__sun
#pragma ident	"@(#)lmbench_lat_sig_catch.c	1.0	08/16/06 Apple Inc."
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
        int     pid;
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
	

	(void) sprintf(lm_optstr, "p:w:n");
	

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
	

	tsd_t* ts = (tsd_t*)tsd;
	struct	sigaction sa, old;
	
	sa.sa_handler = handler;
	(void) sigemptyset(&sa.sa_mask);	
	sa.sa_flags = 0;
	(void) sigaction(SIGUSR1, &sa, &old);

    ts->pid = getpid();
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
	

	int i;
	tsd_t* ts = (tsd_t*)tsd;
	
	for (i = 0; i < lm_optB; i++) {
		(void) kill(ts->pid, SIGUSR1);
	}
	res->re_count = i;

	return (0);
}
