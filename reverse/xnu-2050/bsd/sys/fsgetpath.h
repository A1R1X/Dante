

#ifndef	_FSGETPATH_H_
#define _FSGETPATH_H_

#include <sys/types.h>
#include <sys/mount.h>

#ifdef __APPLE_API_PRIVATE

#ifndef KERNEL
__BEGIN_DECLS

#include <sys/syscall.h>
#include <unistd.h>

#define	fsgetpath(buf, bufsize, fsid, objid)  \
	(ssize_t)syscall(SYS_fsgetpath, buf, (size_t)bufsize, fsid, (uint64_t)objid)

__END_DECLS
#endif 

#endif 

#endif 
