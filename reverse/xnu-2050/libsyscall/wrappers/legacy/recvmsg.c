

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/socket.h>
#include "_errno.h"

ssize_t __recvmsg_nocancel(int, struct msghdr *, int);

ssize_t
recvmsg(int s, struct msghdr *msg, int flags)
{
	int ret = __recvmsg_nocancel(s, msg, flags);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif
