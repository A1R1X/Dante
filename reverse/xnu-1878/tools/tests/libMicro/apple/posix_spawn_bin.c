

#ifdef  __sun
#pragma ident   "@(#)posix_spawn_bin.c  1.0     08/21/08 Apple Inc."
#endif

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <spawn.h>

int
main(int argc, char *argv[])
{
	int left;
        int pid;

	if (argc == 1) {
		exit(1);
	}

	left = atoi(argv[1]);

	left--;

	if (left <= 0) {
		exit(0);
	} else {
		char buffer[80];
		(void) sprintf(buffer, "%d", left);
		argv[1] = buffer;
		if (posix_spawn(&pid, argv[0], NULL, NULL, argv, NULL)) {
			exit(2);
		}
	}

	return (0);
}
