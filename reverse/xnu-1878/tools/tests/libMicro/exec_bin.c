

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int
main(int argc, char *argv[])
{
	int left;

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
		if (execv(argv[0], argv)) {
			exit(2);
		}
	}

	return (0);
}
