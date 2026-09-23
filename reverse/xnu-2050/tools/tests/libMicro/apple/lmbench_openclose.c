

 
#ifdef	__sun
#pragma ident	"@(#)lmbench_openclose.c	1.4	06/21/06 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>

#include "../libmicro.h"

#define	DEFF			"/dev/null"
static char			*optf = DEFF;

int
benchmark_init()
{

	(void) sprintf(lm_optstr, "f:");

	lm_tsdsize = 0;

	(void) sprintf(lm_usage,
	    "       [-f file-to-stat (default %s)]\n"
	    "notes: measures stat()\n",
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
	int			fd;

	res->re_errors = 0;
	

 	i = 0;

	while (i++ < lm_optB) {
		fd = open(optf, 0);
		if (fd == -1) {
			res->re_errors++;
		}
		close(fd);
	}

	res->re_count += lm_optB;

	return (0);
}
