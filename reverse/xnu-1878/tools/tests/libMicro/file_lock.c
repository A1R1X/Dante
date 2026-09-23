

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <string.h>
#include <errno.h>
#include <fcntl.h>

#include "libmicro.h"

static int 			file;

int
block(int index)
{
	struct flock		fl;

	fl.l_type = F_WRLCK;
	fl.l_whence = SEEK_SET;
	fl.l_start = index;
	fl.l_len = 1;
	return (fcntl(file, F_SETLKW, &fl) == -1);
}

int
unblock(int index)
{
	struct flock		fl;

	fl.l_type = F_UNLCK;
	fl.l_whence = SEEK_SET;
	fl.l_start = index;
	fl.l_len = 1;
	return (fcntl(file, F_SETLK, &fl) == -1);
}
int
benchmark_init()
{
	char			fname[80];
	int	errors = 0;

	(void) sprintf(fname, "/private/tmp/oneflock.%ld", getpid());

	file = open(fname, O_CREAT | O_TRUNC | O_RDWR, 0600);

	if (file == -1) {
		errors++;
	}
	if (unlink(fname)) {
		errors++;
	}

	lm_tsdsize = 0;

	return (errors);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	int			e = 0;

	for (i = 0; i < lm_optB; i ++) {
		e += block(0);
		e += unblock(0);
	}
	res->re_count = i;
	res->re_errors = e;

	return (0);
}
