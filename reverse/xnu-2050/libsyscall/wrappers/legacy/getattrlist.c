

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#undef __DARWIN_UNIX03
#define __DARWIN_UNIX03 1

#include <sys/attr.h>
#include "_errno.h"

#ifdef NO_SYSCALL_LEGACY
extern int __getattrlist(const char *, void *, void *, size_t, unsigned int);
#else 
extern int __getattrlist(const char *, void *, void *, size_t, unsigned long);
#endif 

int
#ifdef __LP64__
getattrlist(const char *path, void *attrList, void *attrBuf,
	size_t attrBufSize, unsigned int options)
#else 
getattrlist(const char *path, void *attrList, void *attrBuf,
	size_t attrBufSize, unsigned long options)
#endif 
{
	int ret = __getattrlist(path, attrList, attrBuf, attrBufSize, options);

	
	if (ret < 0 && errno == EOPNOTSUPP)
		errno = ENOTSUP;
	return ret;
}

#endif 
