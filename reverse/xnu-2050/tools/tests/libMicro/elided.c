

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int
main(int argc, char *argv[])
{
	char			 *tmp = strrchr(argv[0], '/');

	if (tmp == NULL)
		tmp = argv[0];
	else
		tmp++;

	(void) printf(
	    "#\n"
	    "# benchmark %s not compiled/supported on this platform\n"
	    "#\n",
	    tmp);

	return (0);
}
