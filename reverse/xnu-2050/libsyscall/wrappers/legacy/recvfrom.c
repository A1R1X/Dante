

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/socket.h>
#include "_errno.h"

ssize_t __recvfrom_nocancel(int, void *, size_t, int, struct sockaddr * __restrict, socklen_t * __restrict);

ssize_t
recvfrom(int s, void *buf, size_t len, int flags, struct sockaddr * __restrict from, socklen_t * __restrict fromlen)
{
	int ret = __recvfrom_nocancel(s, buf, len, flags, from, fromlen);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif
