

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "notes: measures nothing()\n");

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int	i;
	int	nop();

	for (i = 0; i < lm_optB; i++)
		(void) nop(); 

	res->re_count = i;

	return (0);
}
