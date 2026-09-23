

#ifndef _SYS_BUF_H_
#define	_SYS_BUF_H_

#include <sys/cdefs.h>
#include <sys/kernel_types.h>
#include <sys/ucred.h>
#include <mach/memory_object_types.h>

#define	B_WRITE		0x00000000	
#define	B_READ		0x00000001	
#define	B_ASYNC		0x00000002	
#define	B_NOCACHE	0x00000004	
#define	B_DELWRI	0x00000008	
#define	B_LOCKED	0x00000010	
#define	B_PHYS		0x00000020	
#define B_CLUSTER	0x00000040	
#define	B_PAGEIO	0x00000080	
#define	B_META		0x00000100	
#define	B_RAW		0x00000200	
#define	B_FUA		0x00000400	
#define B_PASSIVE	0x00000800	
#define	B_IOSTREAMING	0x00001000	
#define B_THROTTLED_IO	0x00002000	
#define B_ENCRYPTED_IO	0x00004000	
#define B_STATICCONTENT 0x00008000	

__BEGIN_DECLS

void	buf_markaged(buf_t);

void	buf_markinvalid(buf_t);

void	buf_markdelayed(buf_t);

void	buf_markclean(buf_t);

void	buf_markeintr(buf_t);

void	buf_markfua(buf_t);

int	buf_fua(buf_t);

int	buf_valid(buf_t);

int	buf_fromcache(buf_t);

void *	buf_upl(buf_t);

uint32_t buf_uploffset(buf_t);

kauth_cred_t buf_rcred(buf_t);

kauth_cred_t buf_wcred(buf_t);

proc_t	buf_proc(buf_t);

uint32_t buf_dirtyoff(buf_t);

uint32_t buf_dirtyend(buf_t);

void	buf_setdirtyoff(buf_t, uint32_t);

void	buf_setdirtyend(buf_t, uint32_t);

errno_t	buf_error(buf_t);

void	buf_seterror(buf_t, errno_t);

void	buf_setflags(buf_t, int32_t);

void	buf_clearflags(buf_t, int32_t);

int32_t	buf_flags(buf_t);

void	buf_reset(buf_t, int32_t);

errno_t	buf_map(buf_t, caddr_t *);

errno_t	buf_unmap(buf_t);

void 	buf_setdrvdata(buf_t, void *);

void *	buf_drvdata(buf_t);

void 	buf_setfsprivate(buf_t, void *);

void *	buf_fsprivate(buf_t);

daddr64_t buf_blkno(buf_t);

daddr64_t buf_lblkno(buf_t);

void	buf_setblkno(buf_t, daddr64_t);

void	buf_setlblkno(buf_t, daddr64_t);

uint32_t buf_count(buf_t);

uint32_t buf_size(buf_t);

uint32_t buf_resid(buf_t);

void	buf_setcount(buf_t, uint32_t);

void	buf_setsize(buf_t, uint32_t);

void	buf_setresid(buf_t, uint32_t);

void	buf_setdataptr(buf_t, uintptr_t);

uintptr_t buf_dataptr(buf_t);

vnode_t	buf_vnode(buf_t);

void	buf_setvnode(buf_t, vnode_t);

dev_t	buf_device(buf_t);

errno_t	buf_setdevice(buf_t, vnode_t);

errno_t	buf_strategy(vnode_t, void *);

#define	BUF_WAIT	0x01

errno_t	buf_invalblkno(vnode_t, daddr64_t, int);

void * buf_callback(buf_t);

errno_t	buf_setcallback(buf_t, void (*)(buf_t, void *), void *);

errno_t	buf_setupl(buf_t, upl_t, uint32_t);

buf_t	buf_clone(buf_t, int, int, void (*)(buf_t, void *), void *);

buf_t	buf_create_shadow(buf_t bp, boolean_t force_copy, uintptr_t external_storage, void (*iodone)(buf_t, void *), void *arg);

int	buf_shadow(buf_t bp);

buf_t 	buf_alloc(vnode_t);

void	buf_free(buf_t);

#define	BUF_WRITE_DATA	0x0001		
#define	BUF_SKIP_META	0x0002		
#define BUF_INVALIDATE_LOCKED	0x0004	

int	buf_invalidateblks(vnode_t, int, int, int);

#define BUF_SKIP_NONLOCKED	0x01
#define BUF_SKIP_LOCKED		0x02
#define BUF_SCAN_CLEAN		0x04	
#define BUF_SCAN_DIRTY		0x08	
#define BUF_NOTIFY_BUSY		0x10	

#define	BUF_RETURNED		0
#define BUF_RETURNED_DONE	1
#define BUF_CLAIMED		2
#define	BUF_CLAIMED_DONE	3

void	buf_flushdirtyblks(vnode_t, int, int, const char *);

void	buf_iterate(vnode_t, int (*)(buf_t, void *), int, void *);

void	buf_clear(buf_t);

errno_t	buf_bawrite(buf_t);

errno_t	buf_bdwrite(buf_t);

errno_t	buf_bwrite(buf_t);

void	buf_biodone(buf_t);

errno_t	buf_biowait(buf_t);

void	buf_brelse(buf_t);

errno_t	buf_bread(vnode_t, daddr64_t, int, kauth_cred_t, buf_t *);

errno_t	buf_breadn(vnode_t, daddr64_t, int, daddr64_t *, int *, int, kauth_cred_t, buf_t *);

errno_t	buf_meta_bread(vnode_t, daddr64_t, int, kauth_cred_t, buf_t *);

errno_t	buf_meta_breadn(vnode_t, daddr64_t, int, daddr64_t *, int *, int, kauth_cred_t, buf_t *);

u_int	minphys(buf_t bp);

int	physio(void (*)(buf_t), buf_t, dev_t, int ,  u_int (*)(buf_t), struct uio *, int );

#define	BLK_READ	0x01	
#define	BLK_WRITE	0x02	
#define	BLK_META	0x10	

#define BLK_ONLYVALID	0x80000000
                                  

buf_t	buf_getblk(vnode_t, daddr64_t, int, int, int, int);

buf_t	buf_geteblk(int);

void	buf_clear_redundancy_flags(buf_t, uint32_t);

uint32_t	buf_redundancy_flags(buf_t);

void	buf_set_redundancy_flags(buf_t, uint32_t);

bufattr_t buf_attr(buf_t);

 void buf_markstatic(buf_t);

int	buf_static(buf_t);

#ifdef KERNEL_PRIVATE
void	buf_setfilter(buf_t, void (*)(buf_t, void *), void *, void (**)(buf_t, void *), void **);

bufattr_t bufattr_alloc(void);

void bufattr_free(bufattr_t bap);

void *bufattr_cpaddr(bufattr_t);

uint64_t bufattr_cpoff(bufattr_t);

void bufattr_setcpaddr(bufattr_t, void *);

void bufattr_setcpoff(bufattr_t, uint64_t);

int bufattr_rawencrypted(bufattr_t bap);

int bufattr_throttled(bufattr_t bap);

int bufattr_nocache(bufattr_t bap);

int bufattr_meta(bufattr_t bap);

int bufattr_delayidlesleep(bufattr_t bap);

#endif 

__END_DECLS

#define	SET(t, f)	(t) |= (f)
#define	CLR(t, f)	(t) &= ~(f)
#define	ISSET(t, f)	((t) & (f))

#endif 
