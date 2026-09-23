

 

#ifndef _SYS_AIO_H_
#define	_SYS_AIO_H_

#include <sys/signal.h>
#include <sys/_types.h>
#include <sys/cdefs.h>

#define __need_struct_timespec
#ifdef KERNEL
#define __need_struct_user64_timespec
#define __need_struct_user32_timespec
#endif 
#include <sys/_structs.h>

#ifndef _OFF_T
typedef __darwin_off_t	off_t;
#define _OFF_T
#endif

#ifndef	_SSIZE_T
#define	_SSIZE_T
typedef	__darwin_ssize_t	ssize_t;
#endif

#ifndef O_SYNC		
#define	O_SYNC			0x0080		
#endif

#ifndef O_DSYNC		
#define	O_DSYNC			0x400000	
#endif

struct aiocb {
	int		aio_fildes;		
	off_t		aio_offset;		
	volatile void	*aio_buf;		
	size_t		aio_nbytes;		
	int		aio_reqprio;		
	struct sigevent	aio_sigevent;		
	int		aio_lio_opcode;		
};

#ifdef KERNEL

struct user_aiocb {
	int		aio_fildes;		
	off_t		aio_offset; 
	user_addr_t	aio_buf;		
	user_size_t	aio_nbytes;		
	int		aio_reqprio;	
	struct user_sigevent aio_sigevent;	
	int		aio_lio_opcode;		
};

struct user64_aiocb {
	int		aio_fildes;		
	user64_off_t		aio_offset; 
	user64_addr_t	aio_buf;		
	user64_size_t	aio_nbytes;		
	int		aio_reqprio;	
	struct user64_sigevent aio_sigevent;	
	int		aio_lio_opcode;		
};

struct user32_aiocb {
	int		aio_fildes;		
	user32_off_t		aio_offset;		
	user32_addr_t	aio_buf;		
	user32_size_t	aio_nbytes;		
	int		aio_reqprio;		
	struct user32_sigevent	aio_sigevent;		
	int		aio_lio_opcode;		
};

#endif 

#define	AIO_ALLDONE			0x1

#define	AIO_CANCELED		0x2

#define	AIO_NOTCANCELED		0x4

#define	LIO_NOP			0x0 	
#define	LIO_READ		0x1		
#define	LIO_WRITE		0x2		

#define	LIO_NOWAIT		0x1

#define	LIO_WAIT		0x2

#define	AIO_LISTIO_MAX		16

#ifndef KERNEL

__BEGIN_DECLS

int		aio_cancel( int fd, 
					struct aiocb * aiocbp );
					

int		aio_error( const struct aiocb * aiocbp );

int		aio_fsync( int op, 
				   struct aiocb * aiocbp );
				   

int		aio_read( struct aiocb * aiocbp );

ssize_t	aio_return( struct aiocb * aiocbp );

int		aio_suspend( const struct aiocb *const aiocblist[], 
					 int nent,
	 				 const struct timespec * timeoutp ) __DARWIN_ALIAS_C(aio_suspend);
	 				 

int		aio_write( struct aiocb * aiocbp );

int		lio_listio( int mode, 
					struct aiocb *const aiocblist[],
	 				int nent, 
	 				struct sigevent *sigp );
__END_DECLS

#endif 
#endif 
