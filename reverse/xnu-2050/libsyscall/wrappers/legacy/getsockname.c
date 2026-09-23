

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/socket.h>
#include "_errno.h"

extern int __getsockname(int, struct sockaddr * __restrict, socklen_t * __restrict);

int
getsockname(int socket, struct sockaddr * __restrict address,
	socklen_t * __restrict address_len)
{
	int ret = __getsockname(socket, address, address_len);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif 
