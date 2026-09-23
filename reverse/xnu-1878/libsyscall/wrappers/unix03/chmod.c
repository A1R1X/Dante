

#include <sys/cdefs.h>

#if __DARWIN_UNIX03

#include <sys/types.h>
#include <sys/stat.h>
#include "_errno.h"

extern int __chmod(const char *path, mode_t mode);

int
chmod(const char *path, mode_t mode)
{
	int res = __chmod(path, mode);

	if (res >= 0 || errno != EPERM || (mode & (S_ISUID | S_ISGID)) == 0)
		return res;
	if (mode & S_ISGID) {
		res = __chmod(path, mode ^ S_ISGID);
		if (res >= 0 || errno != EPERM)
			return res;
	}
	if (mode & S_ISUID) {
		res = __chmod(path, mode ^ S_ISUID);
		if (res >= 0 || errno != EPERM)
			return res;
	}
	if ((mode & (S_ISUID | S_ISGID)) == (S_ISUID | S_ISGID))
		res = __chmod(path, mode ^ (S_ISUID | S_ISGID));
	return res;
}

#endif 
