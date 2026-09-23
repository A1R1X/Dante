

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>

#include "libmicro.h"

#define	DEFB		10
#define	DEFC		"A=$$"

static char			*optc = DEFC;

int
benchmark_init()
{
	lm_tsdsize = 0;

	(void) sprintf(lm_optstr, "c:");

	(void) sprintf(lm_usage,
	    "       [-c command (default %s)]\n"
	    "notes: measures system()\n",
	    DEFC);

	(void) sprintf(lm_header, "%8s", "command");

	return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
	switch (opt) {
	case 'c':
		optc = optarg;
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

	for (i = 0; i < lm_optB; i++) {
		if (system(optc) != 0) {
			res->re_errors++;
		}
	}
	res->re_count = lm_optB;

	return (0);
}

char *
benchmark_result()
{
	static char	result[256];

	(void) sprintf(result, "%8s", optc);

	return (result);
}
