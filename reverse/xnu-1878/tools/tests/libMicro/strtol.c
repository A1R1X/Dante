

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "note: measures strtol()");
	lm_tsdsize = 0;
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;

	for (i = 0; i < lm_optB; i += 10) {
		(void) strtol("1", NULL, 10);
		(void) strtol("11", NULL, 10);
		(void) strtol("123", NULL, 10);
		(void) strtol("1234", NULL, 10);
		(void) strtol("12345", NULL, 10);
		(void) strtol("123456", NULL, 10);
		(void) strtol("1234567", NULL, 10);
		(void) strtol("12345678", NULL, 10);
		(void) strtol("123456789", NULL, 10);
		(void) strtol("1234567890", NULL, 10);
	}
	res->re_count = i;

	return (0);
}
