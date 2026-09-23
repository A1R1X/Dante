

#include <mach/mig_errors.h>

int
mig_strncpy(
    char *dest,
    const char *src,
    int len)
{
    int i;

    if (len <= 0) {
		return 0;
	}

    for (i = 1; i < len; i++) {
		if (!(*dest++ = *src++)) {
			return i;
		}
	}

    *dest = '\0';
    return i;
}
