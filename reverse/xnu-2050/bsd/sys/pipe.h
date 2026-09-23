

#ifndef _SYS_PIPE_H_
#define _SYS_PIPE_H_

#ifdef	KERNEL
#include <libkern/locks.h>
#endif
#include <sys/queue.h>			
#include <sys/ev.h>
#include <sys/cdefs.h>

#ifndef PIPE_SIZE
#define PIPE_SIZE	16384
#endif

#define PIPE_KVAMAX	(1024 * 1024 * 16)

#ifndef BIG_PIPE_SIZE
#define BIG_PIPE_SIZE	(64*1024)
#endif

#ifndef SMALL_PIPE_SIZE
#define SMALL_PIPE_SIZE	PAGE_SIZE
#endif

#ifndef PIPE_MINDIRECT
#define PIPE_MINDIRECT	8192
#endif

#define PIPENPAGES	(BIG_PIPE_SIZE / PAGE_SIZE + 1)

struct pipebuf {
	u_int	cnt;		
	u_int	in;		
	u_int	out;		
	u_int	size;		
	caddr_t	buffer;		
};

#ifdef PIPE_DIRECT

struct pipemapping {
	vm_offset_t	kva;		
	vm_size_t	cnt;		
	vm_size_t	pos;		
	int		npages;		
	vm_page_t	ms[PIPENPAGES];	
};
#endif

#define PIPE_ASYNC	0x004	
#define PIPE_WANTR	0x008	
#define PIPE_WANTW	0x010	
#define PIPE_WANT	0x020	
#define PIPE_SEL	0x040	
#define PIPE_EOF	0x080	
#define PIPE_LOCKFL	0x100	
#define PIPE_LWANT	0x200	
#define PIPE_DIRECTW	0x400	
#define PIPE_DIRECTOK	0x800	
#define PIPE_KNOTE	0x1000   
#define PIPE_DRAIN	0x2000  

#define PIPE_WSELECT	0x4000  
#define PIPE_DEAD	0x8000  

#ifdef	KERNEL

struct label;

struct pipe {
	struct	pipebuf pipe_buffer;	
#ifdef PIPE_DIRECT
	struct	pipemapping pipe_map;	
#endif
	struct	selinfo pipe_sel;	
	pid_t	pipe_pgid;		
	struct	pipe *pipe_peer;	
	u_int	pipe_state;		
	int	pipe_busy;		
	TAILQ_HEAD(,eventqelt) pipe_evlist;
	lck_mtx_t *pipe_mtxp;		
	struct	timespec st_atimespec;	
	struct	timespec st_mtimespec;	
	struct	timespec st_ctimespec;	
	struct	label *pipe_label;	
};

#define PIPE_MTX(pipe)		((pipe)->pipe_mtxp)

#define PIPE_LOCK(pipe)		lck_mtx_lock(PIPE_MTX(pipe))
#define PIPE_UNLOCK(pipe)	lck_mtx_unlock(PIPE_MTX(pipe))
#define PIPE_LOCK_ASSERT(pipe, type)  lck_mtx_assert(PIPE_MTX(pipe), (type))

__BEGIN_DECLS
void pipeinit(void);
extern int pipe_stat(struct pipe *, void *, int);
__END_DECLS

#endif	

#endif 
