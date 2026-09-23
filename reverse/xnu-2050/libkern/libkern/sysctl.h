

#ifndef	LIBKERN_SYSCTL_H
#define LIBKERN_SYSCTL_H

#include <sys/cdefs.h>

__BEGIN_DECLS

#include <sys/types.h>

int     sysctlbyname(const char *, void *, size_t *, void *, size_t);

__END_DECLS

#endif	
