

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <setjmp.h>

#include "libmicro.h"

typedef struct {
	jmp_buf			ts_env;
} tsd_t;

int
benchmark_init()
{
	lm_tsdsize = sizeof (tsd_t);

	lm_tsdsize = 0;

	(void) sprintf(lm_usage, "notes: measures siglongjmp()\n");

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	tsd_t			*ts = (tsd_t *)tsd;

#if 1 
	volatile int i = 0;
#else 
	int i = 0;
#endif 

	(void) sigsetjmp(ts->ts_env, 1);

	if (i++ < lm_optB)
		siglongjmp(ts->ts_env, 0);

	res->re_count = lm_optB;

	return (0);
}
