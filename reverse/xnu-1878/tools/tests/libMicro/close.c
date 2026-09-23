

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <fcntl.h>

#include "libmicro.h"

#define	DEFF			"/dev/null"
static char			*optf = DEFF;
static int 			optb = 0;

typedef struct {
	int			*ts_fds;
} tsd_t;

int
benchmark_init()
{
	lm_tsdsize = sizeof (tsd_t);

	lm_defB = 256;

	(void) sprintf(lm_optstr, "f:b");

	(void) sprintf(lm_usage,
	    "       [-f file-to-close (default %s)]\n"
	    "       [-b] (try to close an unopened fd)\n"
	    "notes: measures close()",
	    DEFF);

	return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
	switch (opt) {
	case 'f':
		optf = optarg;
		break;
	case 'b':
		optb = 1;
		break;
	default:
		return (-1);
	}

	return (0);
}

int
benchmark_initrun()
{
	(void) setfdlimit(lm_optB * lm_optT + 10);

	return (0);
}

int
benchmark_initworker(void *tsd)
{
	tsd_t			*ts = (tsd_t *)tsd;

	ts->ts_fds = (int *)malloc(lm_optB * sizeof (int));
	if (ts->ts_fds == NULL) {
		return (1);
	}
	return (0);
}

int
benchmark_initbatch(void *tsd)
{
	tsd_t			*ts = (tsd_t *)tsd;
	int			i;
	int			errors = 0;

	for (i = 0; i < lm_optB; i++) {
		ts->ts_fds[i] = ((optb == 0) ?
		    open(optf, O_RDONLY) : i + 1024);
		if (ts->ts_fds[i] == -1) {
			errors++;
		}
	}

	return (errors);
}

int
benchmark(void *tsd, result_t *res)
{
	tsd_t			*ts = (tsd_t *)tsd;
	int			i;

	for (i = 0; i < lm_optB; i++) {
		if (close(ts->ts_fds[i]) == -1 && !optb) {
			res->re_errors++;
		}
	}
	res->re_count = i;

	return (0);
}
