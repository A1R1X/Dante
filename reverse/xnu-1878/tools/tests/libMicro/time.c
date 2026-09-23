

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>

#include "libmicro.h"

int
benchmark_init()
{
	lm_tsdsize = 0;

	(void) sprintf(lm_usage,
	    "notes: measures time()\n");

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;

	for (i = 0; i < lm_optB; i += 10) {
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
		(void) time(NULL);
	}
	res->re_count += i;

	return (0);
}
