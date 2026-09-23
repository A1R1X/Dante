

#ifdef	__sun
#pragma ident	"@(#)vm_allocate.c	1.0	09/17/06 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <string.h>
#include <mach/mach.h>

#include "../libmicro.h"

typedef struct {
        int     ts_once;
} tsd_t;

unsigned char * arena;
unsigned int    arenaSize = 1;

static int 	optt = 0;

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
	lm_defB = 1;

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
	

	
	
	
	if ( optt > 0 ) {
		arenaSize = optt;
	}
	
	vm_allocate( mach_task_self(), (vm_address_t *) &arena, arenaSize * vm_page_size, 1);
	
	vm_deallocate( mach_task_self(), (vm_address_t) arena, arenaSize * vm_page_size);
	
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
		

		 
		if (vm_allocate( mach_task_self(), (vm_address_t *) &arena, arenaSize * vm_page_size, 1))
			abort();
		if (vm_deallocate( mach_task_self(), (vm_address_t) arena, arenaSize * vm_page_size))
			abort();

	}
	res->re_count = i;
	

	return (0);
}
