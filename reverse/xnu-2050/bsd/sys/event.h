

#ifndef _SYS_EVENT_H_
#define _SYS_EVENT_H_

#include <machine/types.h>
#include <sys/cdefs.h>
#include <stdint.h>

#define EVFILT_READ		(-1)
#define EVFILT_WRITE		(-2)
#define EVFILT_AIO		(-3)	
#define EVFILT_VNODE		(-4)	
#define EVFILT_PROC		(-5)	
#define EVFILT_SIGNAL		(-6)	
#define EVFILT_TIMER		(-7)	
#define EVFILT_MACHPORT         (-8)	
#define EVFILT_FS		(-9)	
#define EVFILT_USER             (-10)   
					
#define EVFILT_VM		(-12)	

#ifdef PRIVATE
#define EVFILT_SOCK		(-13)	
#endif 

#define EVFILT_SYSCOUNT		13
#define EVFILT_THREADMARKER	EVFILT_SYSCOUNT 

#pragma pack(4)

struct kevent {
	uintptr_t	ident;		
	int16_t		filter;		
	uint16_t	flags;		
	uint32_t	fflags;		
	intptr_t	data;		
	void		*udata;		
};

#ifdef KERNEL_PRIVATE

struct user64_kevent {
	uint64_t	ident;		
	int16_t		filter;		
	uint16_t	flags;		
	uint32_t	fflags;		
	int64_t		data;		
	user_addr_t	udata;		
};

struct user32_kevent {
	uint32_t	ident;		
	int16_t		filter;		
	uint16_t	flags;		
	uint32_t	fflags;		
	int32_t		data;		
	user32_addr_t	udata;		
};

#endif

#pragma pack()

struct kevent64_s {
	uint64_t	ident;		
	int16_t		filter;		
	uint16_t	flags;		
	uint32_t	fflags;		
	int64_t		data;		
	uint64_t	udata;		
	uint64_t	ext[2];		
};

#define EV_SET(kevp, a, b, c, d, e, f) do {	\
	struct kevent *__kevp__ = (kevp);	\
	__kevp__->ident = (a);			\
	__kevp__->filter = (b);			\
	__kevp__->flags = (c);			\
	__kevp__->fflags = (d);			\
	__kevp__->data = (e);			\
	__kevp__->udata = (f);			\
} while(0)

#define EV_SET64(kevp, a, b, c, d, e, f, g, h) do {	\
	struct kevent64_s *__kevp__ = (kevp);		\
	__kevp__->ident = (a);				\
	__kevp__->filter = (b);				\
	__kevp__->flags = (c);				\
	__kevp__->fflags = (d);				\
	__kevp__->data = (e);				\
	__kevp__->udata = (f);				\
	__kevp__->ext[0] = (g);				\
	__kevp__->ext[1] = (h);				\
} while(0)

#define EV_ADD		0x0001		
#define EV_DELETE	0x0002		
#define EV_ENABLE	0x0004		
#define EV_DISABLE	0x0008		
#define EV_RECEIPT	0x0040		

#define EV_ONESHOT	0x0010		
#define EV_CLEAR	0x0020		
#define EV_DISPATCH     0x0080          

#define EV_SYSFLAGS	0xF000		
#define EV_FLAG0	0x1000		
#define EV_FLAG1	0x2000		

#define EV_EOF		0x8000		
#define EV_ERROR	0x4000		

#define EV_POLL	EV_FLAG0
#define EV_OOBAND	EV_FLAG1

#define NOTE_TRIGGER	0x01000000

#define NOTE_FFNOP      0x00000000              
#define NOTE_FFAND      0x40000000              
#define NOTE_FFOR       0x80000000              
#define NOTE_FFCOPY     0xc0000000              
#define NOTE_FFCTRLMASK 0xc0000000              
#define NOTE_FFLAGSMASK	0x00ffffff 

#define NOTE_LOWAT	0x00000001		

#define	NOTE_DELETE	0x00000001		
#define	NOTE_WRITE	0x00000002		
#define	NOTE_EXTEND	0x00000004		
#define	NOTE_ATTRIB	0x00000008		
#define	NOTE_LINK	0x00000010		
#define	NOTE_RENAME	0x00000020		
#define	NOTE_REVOKE	0x00000040		
#define NOTE_NONE	0x00000080		

#define	NOTE_EXIT	0x80000000		
#define	NOTE_FORK	0x40000000		
#define	NOTE_EXEC	0x20000000		
#define	NOTE_REAP	0x10000000		
#define	NOTE_SIGNAL	0x08000000		
#define	NOTE_EXITSTATUS	0x04000000		
#define	NOTE_RESOURCEEND 0x02000000		

#if CONFIG_EMBEDDED

#define	NOTE_APPACTIVE		0x00800000	
#define	NOTE_APPBACKGROUND	0x00400000	
#define	NOTE_APPNONUI		0x00200000	
#define	NOTE_APPINACTIVE	0x00100000	
#define NOTE_APPALLSTATES	0x00f00000
#endif 

#define	NOTE_PDATAMASK	0x000fffff		
#define	NOTE_PCTRLMASK	(~NOTE_PDATAMASK)

#define NOTE_EXIT_REPARENTED	0x00080000	

#define NOTE_VM_PRESSURE			0x80000000              
#define NOTE_VM_PRESSURE_TERMINATE		0x40000000              
#define NOTE_VM_PRESSURE_SUDDEN_TERMINATE	0x20000000		
#define NOTE_VM_ERROR				0x10000000              

#define NOTE_SECONDS	0x00000001		
#define NOTE_USECONDS	0x00000002		
#define NOTE_NSECONDS	0x00000004		
#define NOTE_ABSOLUTE	0x00000008		
						
#ifdef PRIVATE

#define	NOTE_CONNRESET		0x00000001 
#define	NOTE_READCLOSED		0x00000002 
#define	NOTE_WRITECLOSED	0x00000004 
#define	NOTE_TIMEOUT		0x00000008 
#define	NOTE_NOSRCADDR		0x00000010 
#define	NOTE_IFDENIED		0x00000020 
#define	NOTE_SUSPEND		0x00000040 
#define	NOTE_RESUME		0x00000080 
#define NOTE_KEEPALIVE		0x00000100 

#endif 

#define	NOTE_TRACK	0x00000001		
#define	NOTE_TRACKERR	0x00000002		
#define	NOTE_CHILD	0x00000004		

#ifndef KERNEL

#include <sys/queue.h> 
struct knote;
SLIST_HEAD(klist, knote);
#endif

#ifdef KERNEL

#ifdef KERNEL_PRIVATE
#include <sys/queue.h> 

#ifdef MALLOC_DECLARE
MALLOC_DECLARE(M_KQUEUE);
#endif

TAILQ_HEAD(kqtailq, knote);	

struct knote {
	int		kn_inuse;	
	struct kqtailq	*kn_tq;		
	TAILQ_ENTRY(knote)	kn_tqe;		
	struct kqueue	*kn_kq;	
	SLIST_ENTRY(knote)	kn_link;	
	SLIST_ENTRY(knote)	kn_selnext;	
	union {
		struct		fileproc *p_fp;	
		struct		proc *p_proc;	
		struct          ipc_pset *p_pset;       
	} kn_ptr;
	struct			filterops *kn_fop;
	int			kn_status;	
	int			kn_sfflags;	
	struct 			kevent64_s kn_kevent;
	void			*kn_hook;
	int			kn_hookid;
	int64_t			kn_sdata;	

#define KN_ACTIVE	0x01			
#define KN_QUEUED	0x02			
#define KN_DISABLED	0x04			
#define KN_DROPPING	0x08			
#define KN_USEWAIT	0x10			
#define KN_ATTACHING	0x20			
#define KN_STAYQUEUED	0x40			

#define kn_id		kn_kevent.ident
#define kn_filter	kn_kevent.filter
#define kn_flags	kn_kevent.flags
#define kn_fflags	kn_kevent.fflags
#define kn_data		kn_kevent.data
#define kn_udata	kn_kevent.udata
#define kn_ext		kn_kevent.ext
#define kn_fp		kn_ptr.p_fp
};

#define EVENT_REGISTER  1
#define EVENT_PROCESS   2

struct filterops {
	int	f_isfd;		
	int	(*f_attach)(struct knote *kn);
	void	(*f_detach)(struct knote *kn);
	int	(*f_event)(struct knote *kn, long hint);
	
	void    (*f_touch)(struct knote *kn, struct kevent64_s *kev, long type);
	
	unsigned (*f_peek)(struct knote *kn);
};

struct proc;
struct wait_queue;

SLIST_HEAD(klist, knote);
extern void	knote_init(void) __attribute__((section("__TEXT, initcode")));
extern void	klist_init(struct klist *list);

#define KNOTE(list, hint)	knote(list, hint)
#define KNOTE_ATTACH(list, kn)	knote_attach(list, kn)
#define KNOTE_DETACH(list, kn)	knote_detach(list, kn)

extern void	knote(struct klist *list, long hint);
extern int	knote_attach(struct klist *list, struct knote *kn);
extern int	knote_detach(struct klist *list, struct knote *kn);
extern int	knote_link_wait_queue(struct knote *kn, struct wait_queue *wq, wait_queue_link_t wql);	
extern int	knote_unlink_wait_queue(struct knote *kn, struct wait_queue *wq, wait_queue_link_t *wqlp);
extern void	knote_fdclose(struct proc *p, int fd);
extern void	knote_markstayqueued(struct knote *kn);

#endif 

#else 	

struct timespec;

__BEGIN_DECLS
int     kqueue(void);
int     kevent(int kq, const struct kevent *changelist, int nchanges,
		    struct kevent *eventlist, int nevents,
		    const struct timespec *timeout);
int     kevent64(int kq, const struct kevent64_s *changelist, 
		    int nchanges, struct kevent64_s *eventlist, 
		    int nevents, unsigned int flags, 
		    const struct timespec *timeout);
__END_DECLS

#endif 

#endif 
