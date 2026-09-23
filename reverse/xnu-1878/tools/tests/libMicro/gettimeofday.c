

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <sys/time.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "note: measures gettimeofday()");
	lm_tsdsize = 0;
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	struct timeval t;

	for (i = 0; i < lm_optB; i += 10) {
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
		(void) gettimeofday(&t, NULL);
	}
	res->re_count = i;

	return (0);
}
