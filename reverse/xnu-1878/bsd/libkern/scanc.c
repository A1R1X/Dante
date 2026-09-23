

#include <libkern/libkern.h>

int
scanc(u_int size, u_char *cp, const u_char table[], int mask0)
{
	u_char *end;
	u_char mask;

	mask = mask0;
	for (end = &cp[size]; cp != end && (table[*cp] & mask) == 0; ++cp);
	return (end - cp);
}
