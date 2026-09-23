

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#include "_errno.h"
#include <sys/types.h>
#include <sys/mman.h>
#include <mach/vm_param.h>

extern int __mprotect(void *, size_t, int);

int
mprotect(void *addr, size_t len, int prot)
{
	void	*aligned_addr;
	size_t	offset;
	int	rv;

	

	offset = ((uintptr_t) addr) & PAGE_MASK;
	aligned_addr = (void *) (((uintptr_t) addr) & ~PAGE_MASK);
	len += offset;
	rv = __mprotect(aligned_addr, len, prot);
	if (rv == -1 && errno == ENOMEM) {
		

		errno = EINVAL;
	}
	return rv;
}

#endif 
