

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "note: measures getpid()");

	lm_tsdsize = 0;

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;

	for (i = 0; i < lm_optB; i ++) {
		(void) getpid();
	}
	res->re_count = i;

	return (0);
}
