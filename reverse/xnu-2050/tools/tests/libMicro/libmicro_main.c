

#include <stdlib.h>

extern int actual_main(int, char **);

int
main(int argc, char *argv[])
{
	return (actual_main(argc, argv));
}
