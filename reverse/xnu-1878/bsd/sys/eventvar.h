

#ifndef _SYS_EVENTVAR_H_
#define _SYS_EVENTVAR_H_

#include <sys/event.h>
#include <sys/select.h>
#include <kern/kern_types.h>

#define KQ_NEVENTS	16		
#define KQEXTENT	256		

struct kqueue {
	wait_queue_set_t kq_wqs;	
	decl_lck_spin_data( ,kq_lock)	
	int		kq_state;
	int		kq_count;	
	uint32_t        kq_nprocess;	
	struct kqtailq	kq_head;	
	struct selinfo	kq_sel;		
	struct proc	*kq_p;		
	int		kq_level;	

#define KQ_SEL		0x01
#define KQ_SLEEP	0x02
#define KQ_PROCWAIT	0x04
#define KQ_KEV32	0x08
#define KQ_KEV64	0x10
};

extern struct kqueue *kqueue_alloc(struct proc *);
extern void kqueue_dealloc(struct kqueue *);

typedef int (*kevent_callback_t)(struct kqueue *, struct kevent64_s *, void *);
typedef void (*kqueue_continue_t)(struct kqueue *, void *, int);

extern int kevent_register(struct kqueue *, struct kevent64_s *, struct proc *);
extern int kqueue_scan(struct kqueue *, kevent_callback_t, kqueue_continue_t,
		       void *, struct timeval *, struct proc *);

#endif 
