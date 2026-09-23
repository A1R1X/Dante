

#ifndef _SYS_UIO_INTERNAL_H_
#define	_SYS_UIO_INTERNAL_H_

#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
#include <sys/uio.h>
#include <sys/malloc.h>
#include <sys/param.h>

#define	UIO_USERISPACE			1

#define UIO_PHYS_USERSPACE		3
#define UIO_PHYS_SYSSPACE		4	

#define UIO_USERISPACE32		6
#define UIO_PHYS_USERSPACE32	7	

#define UIO_USERISPACE64		9	
#define UIO_PHYS_USERSPACE64	10

__BEGIN_DECLS
struct user_iovec;

#ifdef XNU_KERNEL_PRIVATE
__private_extern__ struct user_iovec * uio_iovsaddr( uio_t a_uio );
__private_extern__ void uio_calculateresid( uio_t a_uio );
__private_extern__ void uio_setcurriovlen( uio_t a_uio, user_size_t a_value );
__private_extern__ int uio_spacetype( uio_t a_uio );
__private_extern__ uio_t  uio_createwithbuffer( int a_iovcount, off_t a_offset, int a_spacetype, int a_iodirection, void *a_buf_p, size_t a_buffer_size );
__private_extern__ int copyin_user_iovec_array(user_addr_t uaddr, int spacetype, int count, struct user_iovec *dst);

__private_extern__ void uio_pushback( uio_t a_uio, user_size_t a_count );
#endif 

struct kern_iovec {
	u_int64_t	iov_base;	
	u_int64_t	iov_len;	
};

struct user_iovec {
	user_addr_t	iov_base;	
	user_size_t	iov_len;	
};

struct user32_iovec {
	uint32_t	iov_base;	
	uint32_t	iov_len;	
};

struct user64_iovec {
	uint64_t	iov_base;	
	uint64_t	iov_len;	
};

union iovecs {
	struct kern_iovec	*kiovp;
	struct user_iovec 	*uiovp;
};

struct uio {
	union iovecs 	uio_iovs;		
	int				uio_iovcnt;		
	off_t			uio_offset;
	enum uio_seg 	uio_segflg;
	enum uio_rw 	uio_rw;
	user_ssize_t	uio_resid_64;
	int				uio_size;		
	int				uio_max_iovs;	
	u_int32_t		uio_flags;		
};

#define UIO_FLAGS_INITED 		0x00000001
#define UIO_FLAGS_WE_ALLOCED 	0x00000002
#define UIO_FLAGS_IS_COMPRESSED_FILE 	0x00000004

__END_DECLS

#define UIO_SIZEOF( a_iovcount ) \
	( sizeof(struct uio) + (MAX(sizeof(struct user_iovec), sizeof(struct kern_iovec)) * (a_iovcount)) )
	
#define UIO_IS_USER_SPACE32( a_uio_t )  \
	( (a_uio_t)->uio_segflg == UIO_USERSPACE32 || (a_uio_t)->uio_segflg == UIO_PHYS_USERSPACE32 || \
	  (a_uio_t)->uio_segflg == UIO_USERISPACE32 )
#define UIO_IS_USER_SPACE64( a_uio_t )  \
	( (a_uio_t)->uio_segflg == UIO_USERSPACE64 || (a_uio_t)->uio_segflg == UIO_PHYS_USERSPACE64 || \
	  (a_uio_t)->uio_segflg == UIO_USERISPACE64 )
#define UIO_IS_USER_SPACE( a_uio_t )  \
	( UIO_IS_USER_SPACE32((a_uio_t)) || UIO_IS_USER_SPACE64((a_uio_t)) || \
	  (a_uio_t)->uio_segflg == UIO_USERSPACE || (a_uio_t)->uio_segflg == UIO_USERISPACE || \
	   (a_uio_t)->uio_segflg == UIO_PHYS_USERSPACE )
#define UIO_IS_SYS_SPACE( a_uio_t )  \
	( (a_uio_t)->uio_segflg == UIO_SYSSPACE || (a_uio_t)->uio_segflg == UIO_PHYS_SYSSPACE || \
	  (a_uio_t)->uio_segflg == UIO_SYSSPACE32 )

extern int ureadc(int c, struct uio *uio);

#endif 
#endif 
