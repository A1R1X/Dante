

#include <string.h>

int recurse1(int x, int y, char *s);

int
recurse2(int x, int y, char *s)
{
	char			str[32];

	if (x < y) {
		return (recurse1(x + 1, y, str));
	}

	return (x);
}
