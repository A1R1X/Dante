

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "note: measures lrand48()");
	lm_nsecs_per_op = 10;
	lm_tsdsize = 0;
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;

	for (i = 0; i < lm_optB; i += 10) {
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
		(void) lrand48();
	}
	res->re_count = i;

	return (0);
}
