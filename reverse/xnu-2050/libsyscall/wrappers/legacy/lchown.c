

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/types.h>
#include "_errno.h"

int __lchown(const char *, uid_t, gid_t);

int
lchown(const char *path, uid_t owner, gid_t group)
{
	int ret = __lchown(path, owner, group);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif
