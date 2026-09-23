

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/types.h>
#include <sys/socket.h>
#include "_errno.h"

int __connect_nocancel(int, const struct sockaddr *, socklen_t);

int
connect(int s, const struct sockaddr *name, socklen_t namelen)
{
	int ret = __connect_nocancel(s, name, namelen);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif 
