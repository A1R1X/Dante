

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/types.h>
#include <sys/socket.h>
#include "_errno.h"

int __accept_nocancel(int, struct sockaddr *, socklen_t *);

int
accept(int s, struct sockaddr *addr, socklen_t *addrlen)
{
	int ret = __accept_nocancel(s, addr, addrlen);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif 
