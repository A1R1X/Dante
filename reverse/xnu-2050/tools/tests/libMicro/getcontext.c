

#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <ucontext.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "notes: measures getcontext()\n");

	lm_tsdsize = 0;

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;

	for (i = 0; i < lm_optB; i += 10) {
		ucontext_t uc;
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
		(void) getcontext(&uc);
	}
	res->re_count = i;

	return (0);
}
