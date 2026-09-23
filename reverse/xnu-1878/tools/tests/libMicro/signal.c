

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <string.h>
#include <signal.h>

#include "libmicro.h"

#ifdef __sun
static void
nop()
{
}
#else
static void
nop(int sig)
{
}
#endif

int
benchmark_init()
{
	lm_tsdsize = 0;

	(void) sprintf(lm_usage, "notes: measures signal()\n");

	return (0);
}

int
benchmark_initrun()
{
	struct sigaction act;

	act.sa_handler = nop;
	act.sa_flags = 0;

	(void) sigemptyset(&act.sa_mask);
	(void) sigaction(SIGUSR1, &act, NULL);

	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	int			i;
	int			pid;

	pid = getpid();

	for (i = 0; i < lm_optB; i += 10) {
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
		(void) kill(pid, SIGUSR1);
	}
	res->re_count += i;

	return (0);
}
