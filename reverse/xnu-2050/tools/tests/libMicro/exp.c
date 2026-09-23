

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#include "libmicro.h"

int
benchmark_init()
{
	(void) sprintf(lm_usage, "note: measures exp()");
	lm_nsecs_per_op = 25;
	lm_tsdsize = 0;
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	
        double                  t = 0.0;

	for (i = 0; i < lm_optB; i += 10) {
		double value = 1.0 / (i + .01);
#if 1 
                t += exp(value);
                t += exp(value + 1.0);
                t += exp(value + 2.0);
                t += exp(value + 3.0);
                t += exp(value + 4.0);
                t += exp(value + 5.0);
                t += exp(value + 6.0);
                t += exp(value + 7.0);
                t += exp(value + 8.0);
                t += exp(value + 9.0);
        }
        res->re_count = i;

        return ((int)(t - t));
#else
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
		(void) exp(value);
	}
	res->re_count = i;

	return (0);
#endif 
}
