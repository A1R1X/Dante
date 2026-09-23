

#ifndef _SYS_LOCKF_H_
#define	_SYS_LOCKF_H_

#include <sys/queue.h>
#include <sys/cdefs.h>

struct vnop_advlock_args;
struct vnode;

#ifdef MALLOC_DECLARE
MALLOC_DECLARE(M_LOCKF);
#endif

TAILQ_HEAD(locklist, lockf);

#pragma pack(4)

struct lockf {
	short	lf_flags;	    
	short	lf_type;	 
	off_t	lf_start;	    
	off_t	lf_end;		    
	caddr_t	lf_id;		    
	struct	lockf **lf_head;    
	struct vnode *lf_vnode;	    
	struct	lockf *lf_next;	    
	struct	locklist lf_blkhd;  
	TAILQ_ENTRY(lockf) lf_block;
};

#pragma pack()

#define MAXDEPTH 50

__BEGIN_DECLS

#ifdef KERNEL_PRIVATE
int	lf_advlock(struct vnop_advlock_args *);
int	lf_assert(struct vnop_advlock_args *, void **);
void	lf_commit(void *, int);
void	lf_abort_advlocks(vnode_t);

#ifdef LOCKF_DEBUG
void	lf_print(char *, struct lockf *);
void	lf_printlist(char *, struct lockf *);
#endif
#endif 

__END_DECLS

#endif 
