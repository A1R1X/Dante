

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <sys/resource.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "notes: measures getrusage(RUSAGE_SELF)\n");
	lm_tsdsize = 0;
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	struct rusage		u;

	for (i = 0; i < lm_optB; i += 10) {
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
		(void) getrusage(RUSAGE_SELF, &u);
	}
	res->re_count = i;

	return (0);
}
