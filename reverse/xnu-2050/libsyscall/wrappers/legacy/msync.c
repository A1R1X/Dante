

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#include <sys/types.h>
#include <sys/mman.h>
#include <mach/vm_param.h>

int __msync_nocancel(void *, size_t, int);

int
msync(void *addr, size_t len, int flags)
{
	size_t	offset;

	

	offset = ((uintptr_t) addr) & PAGE_MASK;
	addr = (void *) (((uintptr_t) addr) & ~PAGE_MASK);
	len += offset;
	return __msync_nocancel(addr, len, flags);
}

#endif 
