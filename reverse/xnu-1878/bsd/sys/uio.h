

#ifndef _SYS_UIO_H_
#define	_SYS_UIO_H_

#include <sys/cdefs.h>
#include <sys/_types.h>

#ifndef _SIZE_T
#define _SIZE_T
typedef __darwin_size_t		size_t;
#endif

#ifndef	_SSIZE_T
#define	_SSIZE_T
typedef	__darwin_ssize_t	ssize_t;
#endif

#ifndef _STRUCT_IOVEC
#define	_STRUCT_IOVEC
struct iovec {
	void *   iov_base;	
	size_t	 iov_len;	
};
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

enum uio_rw { UIO_READ, UIO_WRITE };
#endif

#ifdef KERNEL

#include <sys/kernel_types.h>

enum uio_seg {
	UIO_USERSPACE 		= 0,	
	UIO_SYSSPACE 		= 2,	
	UIO_USERSPACE32 	= 5,	
	UIO_USERSPACE64 	= 8,	
	UIO_SYSSPACE32 		= 11	
};

#define UIO_SEG_IS_USER_SPACE( a_uio_seg )  \
	( (a_uio_seg) == UIO_USERSPACE64 || (a_uio_seg) == UIO_USERSPACE32 || \
	  (a_uio_seg) == UIO_USERSPACE )

__BEGIN_DECLS

uio_t uio_create( int a_iovcount,		
				  off_t a_offset,		
				  int a_spacetype,		
				  int a_iodirection );	

void uio_reset( uio_t a_uio,
				off_t a_offset,			
				int a_spacetype,		
				int a_iodirection );	

uio_t uio_duplicate( uio_t a_uio );

void uio_free( uio_t a_uio );

int uio_addiov( uio_t a_uio, user_addr_t a_baseaddr, user_size_t a_length );

int uio_getiov( uio_t a_uio, 
                 int a_index, 
                 user_addr_t * a_baseaddr_p, 
                 user_size_t * a_length_p );

void uio_update( uio_t a_uio, user_size_t a_count );

user_ssize_t uio_resid( uio_t a_uio );

void uio_setresid( uio_t a_uio, user_ssize_t a_value );

int uio_iovcnt( uio_t a_uio );

off_t uio_offset( uio_t a_uio );

void uio_setoffset( uio_t a_uio, off_t a_offset );

int uio_rw( uio_t a_uio );

void uio_setrw( uio_t a_uio, int a_value );

int uio_isuserspace( uio_t a_uio );

user_addr_t uio_curriovbase( uio_t a_uio );

user_size_t uio_curriovlen( uio_t a_uio );

#define UIO_MAXIOV	1024		
#define UIO_SMALLIOV	8		

extern int uiomove(const char * cp, int n, struct uio *uio);
extern int uiomove64(const __uint64_t cp, int n, struct uio *uio);
__END_DECLS

#endif 

#ifndef	KERNEL

__BEGIN_DECLS
ssize_t	readv(int, const struct iovec *, int) __DARWIN_ALIAS_C(readv);
ssize_t	writev(int, const struct iovec *, int) __DARWIN_ALIAS_C(writev);
__END_DECLS
#endif 

#endif 
