

#include <sys/cdefs.h>

#if __DARWIN_UNIX03

#include <sys/types.h>
#include <sys/stat.h>
#include "_errno.h"

extern int __fchmod(int fd, mode_t mode);

int
fchmod(int fd, mode_t mode)
{
	int res = __fchmod(fd, mode);

	if (res >= 0 || errno != EPERM || (mode & (S_ISUID | S_ISGID)) == 0)
		return res;
	if (mode & S_ISGID) {
		res = __fchmod(fd, mode ^ S_ISGID);
		if (res >= 0 || errno != EPERM)
			return res;
	}
	if (mode & S_ISUID) {
		res = __fchmod(fd, mode ^ S_ISUID);
		if (res >= 0 || errno != EPERM)
			return res;
	}
	if ((mode & (S_ISUID | S_ISGID)) == (S_ISUID | S_ISGID))
		res = __fchmod(fd, mode ^ (S_ISUID | S_ISGID));
	return res;
}

#endif 
