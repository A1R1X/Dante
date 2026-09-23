

#include <libkern/libkern.h>

int
skpc(int mask0, int size, char *cp0)
{
	register u_char *cp, *end, mask;

	mask = mask0;
	cp = (u_char *)cp0;
	for (end = &cp[size]; cp < end && *cp == mask; ++cp);
	return (end - cp);
}
