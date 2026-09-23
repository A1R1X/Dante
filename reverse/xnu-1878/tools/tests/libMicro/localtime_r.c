

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "notes: measures localtime_r()\n");
	lm_tsdsize = 0;

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	struct tm		tms;
	static time_t		clock1 = 0L;
	static time_t		clock2 = 1L;

	for (i = 0; i < lm_optB; i += 10) {
		(void) localtime_r(&clock1, &tms);
		(void) localtime_r(&clock2, &tms);
		(void) localtime_r(&clock1, &tms);
		(void) localtime_r(&clock2, &tms);
		(void) localtime_r(&clock1, &tms);
		(void) localtime_r(&clock2, &tms);
		(void) localtime_r(&clock1, &tms);
		(void) localtime_r(&clock2, &tms);
		(void) localtime_r(&clock1, &tms);
		(void) localtime_r(&clock2, &tms);
	}
	res->re_count = i;

	return (0);
}
