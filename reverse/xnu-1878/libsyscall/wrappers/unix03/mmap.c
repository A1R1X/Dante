

#include <sys/cdefs.h>

#if __DARWIN_UNIX03

#include <sys/mman.h>
#include <mach/vm_param.h>
#include <errno.h>

void *__mmap(void *addr, size_t len, int prot, int flags, int fildes, off_t off);

void *
mmap(void *addr, size_t len, int prot, int flags, int fildes, off_t off)
{
	

	extern void cthread_set_errno_self(int);
	if ((off & PAGE_MASK) ||
	    (((flags & MAP_PRIVATE) != MAP_PRIVATE) &&
	     ((flags & MAP_SHARED) != MAP_SHARED)) ||
	    (len == 0)) {
		cthread_set_errno_self(EINVAL);
		return(MAP_FAILED);
	}

	return(__mmap(addr, len, prot, flags, fildes, off));
}

#endif 
