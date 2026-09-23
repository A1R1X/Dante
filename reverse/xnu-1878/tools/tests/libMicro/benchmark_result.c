

#include <unistd.h>
#include <stdio.h>
#include <stdlib.h>

#include "libmicro.h"

char *
benchmark_result()
{
	static char		result = '\0';

	return (&result);
}
