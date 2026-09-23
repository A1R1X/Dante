

#ifndef _SYS_BUF_INTERNAL_H_
#define	_SYS_BUF_INTERNAL_H_

#include <sys/appleapiopts.h>

#ifdef KERNEL
#include <sys/queue.h>
#include <sys/errno.h>
#include <sys/vm.h>
#include <sys/cdefs.h>
#include <sys/buf.h>
#include <sys/lock.h>

#define NOLIST ((struct buf *)0x87654321)

struct bufattr {
#if CONFIG_PROTECT
	struct cprotect *ba_cpentry;	
	uint64_t ba_cp_file_off;	
#endif
	uint64_t ba_flags;	
};

struct buf {
	LIST_ENTRY(buf) b_hash;		
	LIST_ENTRY(buf) b_vnbufs;	
	TAILQ_ENTRY(buf) b_freelist;	
	int	b_timestamp;		
	int	b_whichq;		
	volatile uint32_t	b_flags;	
	volatile uint32_t	b_lflags;	
	int	b_error;		
	int	b_bufsize;		
	int	b_bcount;		
	int	b_resid;		
	dev_t	b_dev;			
	uintptr_t	b_datap;	
	daddr64_t	b_lblkno;	
	daddr64_t	b_blkno;	
	void	(*b_iodone)(buf_t, void *);	
	vnode_t	b_vp;			
	kauth_cred_t b_rcred;		
	kauth_cred_t b_wcred;		
	void *	b_upl;			
	buf_t	b_real_bp;		
	TAILQ_ENTRY(buf)	b_act;	
	void *	b_drvdata;		
	void *  b_fsprivate;		
	void *	b_transaction;		
	int	b_dirtyoff;		
	int	b_dirtyend;		
	int	b_validoff;		
	int	b_validend;		

	

	uint32_t b_redundancy_flags;

	proc_t 	b_proc;			
#ifdef BUF_MAKE_PRIVATE
	buf_t   b_data_store;
#endif
	struct bufattr b_attr;
#ifdef JOE_DEBUG
        void *	b_owner;
        int     b_tag;
        void *  b_lastbrelse;
        void *	b_stackbrelse[6];
        void *	b_stackgetblk[6];
#endif
};

#define b_uploffset  b_bufsize
#define b_orig	     b_freelist.tqe_prev
#define b_shadow     b_freelist.tqe_next
#define	b_shadow_ref b_validoff
#ifdef BUF_MAKE_PRIVATE
#define b_data_ref   b_validend
#endif
#define b_trans_head b_freelist.tqe_prev
#define b_trans_next b_freelist.tqe_next
#define b_iostate    b_rcred
#define b_cliodone   b_wcred

#define	BL_BUSY		0x00000001	
#define	BL_WANTED	0x00000002	
#define BL_IOBUF	0x00000004	
#define BL_WANTDEALLOC	0x00000010	
#define BL_SHADOW	0x00000020
#define BL_EXTERNAL	0x00000040
#define BL_WAITSHADOW	0x00000080
#define BL_IOBUF_ALLOC	0x00000100
#define BL_WANTED_REF	0x00000200

#define BUF_STALE_THRESHHOLD 	30	
#define BUF_MAX_GC_BATCH_SIZE	64	

#define BUF_X_RDFLAGS (B_PHYS | B_RAW | B_LOCKED | B_ASYNC | B_READ | B_WRITE | B_PAGEIO |\
		       B_META | B_CLUSTER | B_DELWRI | B_FUA | B_PASSIVE | B_IOSTREAMING | B_THROTTLED_IO |\
		       B_ENCRYPTED_IO | B_STATICCONTENT)

#define BUF_X_WRFLAGS (B_PHYS | B_RAW | B_LOCKED | B_ASYNC | B_READ | B_WRITE | B_PAGEIO |\
		       B_NOCACHE | B_FUA | B_PASSIVE | B_IOSTREAMING)

#define	B_CACHE		0x00010000	
#define	B_DONE		0x00020000	
#define	B_INVAL		0x00040000	
#define	B_ERROR		0x00080000	
#define	B_EINTR		0x00100000	
#define	B_AGE		0x00200000	
#define B_FILTER	0x00400000	
#define	B_CALL		0x00800000	
#define B_EOT		0x01000000	
#define	B_WASDIRTY	0x02000000	
#define	B_HDRALLOC	0x04000000	
#define	B_ZALLOC	0x08000000	

#define	B_NORELSE	0x10000000	

#define B_TWANTED	0x20000000	
#define B_COMMIT_UPL    0x40000000	
#define B_TDONE		0x80000000	

#define B_CLRBUF	0x01	
#define B_SYNC		0x02	
#define B_NOBUFF	0x04	

#define BA_RAW_ENCRYPTED_IO     0x00000001
#define BA_THROTTLED_IO         0x00000002
#define BA_DELAYIDLESLEEP       0x00000004	
#define BA_NOCACHE		0x00000008
#define BA_META			0x00000010

extern int niobuf_headers;		
extern int nbuf_headers;		
extern int max_nbuf_headers;		
extern int nbuf_hashelements;		
extern struct buf *buf_headers;		

#define	BQUEUES		6		

#define	BQ_LOCKED	0		
#define	BQ_LRU		1		
#define	BQ_AGE		2		
#define	BQ_EMPTY	3		
#define BQ_META		4		
#define BQ_LAUNDRY	5		

__BEGIN_DECLS

buf_t	buf_create_shadow_priv(buf_t bp, boolean_t force_copy, uintptr_t external_storage, void (*iodone)(buf_t, void *), void *arg);

buf_t	alloc_io_buf(vnode_t, int);
void	free_io_buf(buf_t);

int	allocbuf(struct buf *, int);
void	bufinit(void) __attribute__((section("__TEXT, initcode")));

#define BAC_NOWAIT		0x01	
#define BAC_REMOVE		0x02	
#define BAC_SKIP_NONLOCKED	0x04	
#define BAC_SKIP_LOCKED		0x08	

void	buf_list_lock(void);
void	buf_list_unlock(void);

void	cluster_init(void) __attribute__((section("__TEXT, initcode")));
void	buf_drop(buf_t);
errno_t	buf_acquire(buf_t, int, int, int);

int	count_busy_buffers(void);
int	count_lock_queue(void);

int buf_flushdirtyblks_skipinfo (vnode_t, int, int, const char *);
void buf_wait_for_shadow_io (vnode_t, daddr64_t);

#ifdef BUF_MAKE_PRIVATE
errno_t	buf_make_private(buf_t bp);
#endif

#ifdef CONFIG_PROTECT
void buf_setcpaddr(buf_t, struct cprotect *);
void buf_setcpoff (buf_t, uint64_t);
#endif

__END_DECLS

struct bufstats {
	long	bufs_incore;		
	long	bufs_busyincore;	
	long	bufs_vmhits;		
	long	bufs_miss;			
	long	bufs_sleeps;		
	long	bufs_eblk;			
	long	bufs_iobufmax;		
	long	bufs_iobufinuse;	
	long	bufs_iobufsleeps;	
};

#endif 
#endif 
