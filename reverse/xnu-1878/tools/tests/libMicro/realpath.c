

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>

#include "libmicro.h"

#define	DEFF			"/"
#define	MAXPATHLEN		1024

static char			*optf = DEFF;

int
benchmark_init()
{
	(void) sprintf(lm_optstr, "f:");

	lm_tsdsize = 0;

	(void) sprintf(lm_usage,
	    "       [-f directory (default = %s)]\n"
	    "notes: measures realpath()\n",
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
benchmark(void *tsd, result_t *res)
{
	int			i;
	char			path[MAXPATHLEN];

	for (i = 0; i < lm_optB; i++) {
		if (realpath(optf, path) == NULL)
			res->re_errors++;
	}
	res->re_count = i;

	return (0);
}
