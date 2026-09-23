

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <setjmp.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "notes: measures longjmp()\n");
	lm_tsdsize = 0;
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
#if 1  
	volatile int		i = 0;
#else 
	int i = 0;
#endif 
	
	jmp_buf			env;

	(void) setjmp(env);
	i++;
	if (i < lm_optB)
		longjmp(env, 0);

	res->re_count = i;

	return (0);
}
