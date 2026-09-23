

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/types.h>
#include <sys/socket.h>
#include "_errno.h"

ssize_t __sendto_nocancel(int, const void *, size_t, int, const struct sockaddr *, socklen_t);

ssize_t
sendto(int s, const void *msg, size_t len, int flags, const struct sockaddr *to, socklen_t tolen)
{
	int ret = __sendto_nocancel(s, msg, len, flags, to, tolen);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif
