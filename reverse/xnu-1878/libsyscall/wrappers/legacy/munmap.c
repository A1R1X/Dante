

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#include <sys/types.h>
#include <sys/mman.h>
#include <mach/vm_param.h>

extern int __munmap(void *, size_t);

int
munmap(void *addr, size_t len)
{
	size_t	offset;

	if (len == 0) {
		

		return 0;
	}
	

	offset = ((uintptr_t) addr) & PAGE_MASK;
	addr = (void *) (((uintptr_t) addr) & ~PAGE_MASK);
	len += offset;
	return __munmap(addr, len);
}

#endif 
