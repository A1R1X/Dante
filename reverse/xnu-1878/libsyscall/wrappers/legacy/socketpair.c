

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/types.h>
#include <sys/socket.h>

#include "_errno.h"

extern int __socketpair(int, int, int, int [2]);

int
socketpair(int domain, int type, int protocol, int socket_vector[2])
{
	int ret = __socketpair(domain, type, protocol, socket_vector);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif
