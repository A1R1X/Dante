

#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <ucontext.h>

#include "libmicro.h"

int
benchmark_init()
{

	(void) sprintf(lm_usage, "notes: measures setcontext()\n");

	lm_tsdsize = 0;

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	volatile int		i;

	ucontext_t uc;

	i = 0;

	(void) getcontext(&uc);

	if (i++ < lm_optB)
		(void) setcontext(&uc);

	res->re_count += lm_optB;

	return (0);
}
