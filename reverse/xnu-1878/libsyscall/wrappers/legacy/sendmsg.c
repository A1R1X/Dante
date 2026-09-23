

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/types.h>
#include <sys/socket.h>
#include "_errno.h"

ssize_t __sendmsg_nocancel(int, const struct msghdr *, int);

ssize_t
sendmsg(int s, const struct msghdr *msg, int flags)
{
	int ret = __sendmsg_nocancel(s, msg, flags);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif
