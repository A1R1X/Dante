

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <sys/types.h>
#include <fcntl.h>

#include "libmicro.h"

#define	DEFF			"/dev/null"

static char			*optf = DEFF;
static int			fd = -1;

int
benchmark_init()
{
	(void) sprintf(lm_optstr, "f:");
	lm_tsdsize = 0;

	(void) sprintf(lm_usage,
	    "       [-f file-to-fcntl (default %s)]\n"
	    "notes: measures fcntl()\n",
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
benchmark_initrun()
{
	if ((fd = open(optf, O_RDONLY)) == -1) {
		perror("open");
		exit(1);
	}
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	int			flags;

	for (i = 0; i < lm_optB; i++) {
		if (fcntl(fd, F_GETFL, &flags) == -1)
			res->re_errors++;
	}
	res->re_count = i;

	return (0);
}
