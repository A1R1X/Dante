

#ifdef  __sun
#pragma ident   "@(#)posix_spawn.c  1.0     08/21/08 Apple Inc."
#endif

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/wait.h>
#include <spawn.h>

#include "../libmicro.h"

static char exec_path[1024];
static char *argv[3];

int
benchmark_init()
{
	lm_defB = 128;
	lm_tsdsize = 0;

	(void) sprintf(lm_usage,
	    "notes: measures posix_spawn time of simple process()\n");

	return (0);
}

int
benchmark_initbatch(void *tsd)
{
	char			buffer[80];

	(void) strcpy(exec_path, lm_procpath);
	(void) strcat(exec_path, "/posix_spawn_bin");

	(void) sprintf(buffer, "%d", lm_optB);
	argv[0] = exec_path;
	argv[1] = strdup(buffer);
	argv[2] = NULL;

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int c;
	int pid;
	int status;

	if (( c = posix_spawn(&pid, exec_path, NULL, NULL, argv, NULL) != 0))
	{
		res->re_errors++;
	}

	if (waitpid(pid, &status, 0) < 0)
	{
		res->re_errors++;
	}

	if (WIFEXITED(status) && WEXITSTATUS(status) != 0)
	{
		res->re_errors++;
	}
	
	res->re_count = lm_optB;

	return (0);
}
