

#ifdef	__sun
#pragma ident	"@(#)lmbench_fstat.c	1.4	06/21/06 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>

#include "../libmicro.h"

typedef struct {
	char			*ts_buf;
	int			ts_fd;
} tsd_t;

#define	DEFF			"/dev/null"
#define	DEFS			1024

static char			*optf = DEFF;

int
benchmark_init()
{

	(void) sprintf(lm_optstr, "f:");

	lm_tsdsize = 0;

	(void) sprintf(lm_usage,
	    "       [-f file-to-stat (default %s)]\n"
	    "notes: measures lmbench_fstat()\n",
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
	default:
		return (-1);
	}
	return (0);
}

int
benchmark_initbatch(void *tsd)
{
	tsd_t			*ts = (tsd_t *)tsd;

	if (ts->ts_buf == NULL) {
		
		ts->ts_fd = open(optf, O_RDONLY);
	}

	

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	struct stat		sbuf;
	tsd_t			*ts = (tsd_t *)tsd;

	res->re_errors = 0;
	

 	i = 0;

    for (i = 0; i < lm_optB; i++) {
		if (fstat(ts->ts_fd, &sbuf) == -1)
			res->re_errors++;
	}

	res->re_count += lm_optB;

	return (0);
}
