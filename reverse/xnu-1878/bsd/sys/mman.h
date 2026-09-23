

#ifndef	_SYS_MMAN_H_
#define _SYS_MMAN_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#include <sys/_types.h>

#ifndef	_MODE_T
typedef	__darwin_mode_t	mode_t;
#define _MODE_T
#endif

#ifndef _OFF_T
typedef __darwin_off_t	off_t;
#define _OFF_T
#endif

#ifndef _SIZE_T
#define _SIZE_T
typedef __darwin_size_t	size_t;
#endif

#define	PROT_NONE	0x00	
#define	PROT_READ	0x01	
#define	PROT_WRITE	0x02	
#define	PROT_EXEC	0x04	

#define	MAP_SHARED	0x0001		
#define	MAP_PRIVATE	0x0002		
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	MAP_COPY	MAP_PRIVATE	
#endif	

#define	MAP_FIXED	 0x0010	
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	MAP_RENAME	 0x0020	
#define	MAP_NORESERVE	 0x0040	
#define	MAP_RESERVED0080 0x0080	
#define	MAP_NOEXTEND	 0x0100	
#define	MAP_HASSEMAPHORE 0x0200	
#define MAP_NOCACHE	 0x0400 
#define MAP_JIT		 0x0800 
#endif	

#define MCL_CURRENT	0x0001	
#define MCL_FUTURE	0x0002	

#define MAP_FAILED	((void *)-1)	

#define MS_ASYNC	0x0001	
#define MS_INVALIDATE	0x0002	
#define	MS_SYNC		0x0010	

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define MS_KILLPAGES    0x0004  
#define MS_DEACTIVATE   0x0008  

#define	MAP_FILE	0x0000	
#define	MAP_ANON	0x1000	
#endif	

#define	POSIX_MADV_NORMAL	0	
#define	POSIX_MADV_RANDOM	1	
#define	POSIX_MADV_SEQUENTIAL	2	
#define	POSIX_MADV_WILLNEED	3	
#define	POSIX_MADV_DONTNEED	4	

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	MADV_NORMAL		POSIX_MADV_NORMAL
#define	MADV_RANDOM		POSIX_MADV_RANDOM
#define	MADV_SEQUENTIAL		POSIX_MADV_SEQUENTIAL
#define	MADV_WILLNEED		POSIX_MADV_WILLNEED
#define	MADV_DONTNEED		POSIX_MADV_DONTNEED
#define	MADV_FREE		5	
#define	MADV_ZERO_WIRED_PAGES	6	
#define MADV_FREE_REUSABLE	7	
#define MADV_FREE_REUSE		8	
#define MADV_CAN_REUSE		9

#define	MINCORE_INCORE	 	 0x1	 
#define	MINCORE_REFERENCED	 0x2	 
#define	MINCORE_MODIFIED	 0x4	 
#define	MINCORE_REFERENCED_OTHER 0x8	 
#define	MINCORE_MODIFIED_OTHER	0x10	 
#endif	

#ifndef KERNEL

__BEGIN_DECLS

int	mlockall(int);
int	munlockall(void);

int	mlock(const void *, size_t);
#ifndef _MMAP
#define	_MMAP

void *	mmap(void *, size_t, int, int, int, off_t) __DARWIN_ALIAS(mmap);
#endif

int	mprotect(void *, size_t, int) __DARWIN_ALIAS(mprotect);

int	msync(void *, size_t, int) __DARWIN_ALIAS_C(msync);

int	munlock(const void *, size_t);

int	munmap(void *, size_t) __DARWIN_ALIAS(munmap);

int	shm_open(const char *, int, ...);
int	shm_unlink(const char *);

int	posix_madvise(void *, size_t, int);

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
int	madvise(void *, size_t, int);
int	mincore(const void *, size_t, char *);
int	minherit(void *, size_t, int);
#endif
__END_DECLS

#else	
#ifdef XNU_KERNEL_PRIVATE
void pshm_cache_init(void) __attribute__((section("__TEXT, initcode")));	
void pshm_lock_init(void);

struct mmap_args;
struct fileproc;
int pshm_mmap(struct proc *p, struct mmap_args *uap, user_addr_t *retval,
		struct fileproc *fp, off_t pageoff);

struct pshmnode;
struct stat;
int pshm_stat(struct pshmnode *pnode, void *ub, int isstat64);
struct fileproc;
int pshm_truncate(struct proc *p, struct fileproc *fp, int fd, off_t length, int32_t *retval);

#endif 
#endif 
#endif 
