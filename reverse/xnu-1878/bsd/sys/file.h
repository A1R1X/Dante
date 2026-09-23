

#ifndef _SYS_FILE_H_
#define	_SYS_FILE_H_

#include <sys/appleapiopts.h>
#include <sys/types.h>
#include <sys/fcntl.h>
#include <sys/unistd.h>
#include <sys/queue.h>
#include <sys/cdefs.h>

#ifdef KERNEL
#include <sys/queue.h>
#include <sys/kernel_types.h>
#include <sys/uio.h>
#endif

#ifndef _KAUTH_CRED_T
#define	_KAUTH_CRED_T
struct ucred;
typedef struct ucred *kauth_cred_t;
struct posix_cred;
typedef struct posix_cred *posix_cred_t;
#endif	

#pragma pack(4)

struct extern_file {
	LIST_ENTRY(extern_file) f_list; 
	short	f_flag;		
	short	f_type;		
	short	f_count;	
	short	f_msgcount;	
	kauth_cred_t f_cred;	
	void * f_ops;
	off_t	f_offset;
	caddr_t	f_data;		
};

#pragma pack()

__BEGIN_DECLS
#ifdef KERNEL
int file_socket(int, socket_t *);
int file_vnode(int, vnode_t *);
int file_vnode_withvid(int, vnode_t *, uint32_t *);
int file_flags(int, int *);
int file_drop(int);
#endif 

#ifdef KERNEL_PRIVATE
int fd_rdwr(int fd, enum uio_rw, uint64_t base, int64_t len, enum uio_seg,
	    off_t offset, int io_flg, int64_t *aresid);
#endif	
__END_DECLS
#endif 
