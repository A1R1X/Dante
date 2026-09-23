

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#include "libmicro.h"

#define	DEFD		100

static int			optd = DEFD;

int recurse2(int x, int y, char *s);

int
recurse1(int x, int y, char *s)
{
	char			str[32];

	if (x < y) {
		return (recurse2(x + 1, y, str));
	}

	return (x);
}

int
benchmark_init()
{
	lm_tsdsize = 0;

	(void) sprintf(lm_optstr, "d:");

	(void) sprintf(lm_usage,
	    "       [-d depth-limit (default = %d)]\n"
	    "notes: measures recursion performance\n",
	    DEFD);

	return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
	switch (opt) {
	case 'd':
		optd = atoi(optarg);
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
		(void) recurse1(0, optd, NULL);
	}
	res->re_count = i;

	return (0);
}
