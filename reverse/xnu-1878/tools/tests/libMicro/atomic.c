

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <atomic.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "note: measures atomic_add_32_nv()");

	lm_tsdsize = 0;

	return (0);
}

static unsigned int value = 0;

int
benchmark(void *tsd, result_t *res)
{
	unsigned int			i;
	for (i = 0; i < lm_optB; i += 10) {
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
		(void) atomic_add_32_nv(&value, 1);
	}
	res->re_count = i;

	return (0);
}
