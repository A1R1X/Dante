

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <sys/times.h>
#include <limits.h>

#include "libmicro.h"

int
benchmark_init()
{

	lm_tsdsize = 0;

	(void) sprintf(lm_usage,
	    "notes: measures times()\n");

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	struct tms 		buf;

	for (i = 0; i < lm_optB; i += 10) {
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
		(void) times(&buf);
	}
	res->re_count += i;

	return (0);
}
