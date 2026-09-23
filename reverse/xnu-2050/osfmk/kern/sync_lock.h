

#ifndef _KERN_SYNC_LOCK_H_
#define _KERN_SYNC_LOCK_H_

#include <mach/mach_types.h>

#ifdef	MACH_KERNEL_PRIVATE

#include <kern/wait_queue.h>
#include <kern/macro_help.h>
#include <kern/queue.h>
#include <kern/locks.h>

typedef struct ulock {
	queue_chain_t	thread_link;	
	queue_chain_t	held_link;	
	queue_chain_t	handoff_link;	
	struct lock_set *lock_set;	
	thread_t	holder;		

	struct wait_queue wait_queue;	

	decl_lck_mtx_data(,lock)	

	unsigned int			
	 blocked:1,	
		unstable:1,	
	 ho_wait:1,	
	 accept_wait:1,	
			:0;		
} Ulock;

typedef struct ulock *ulock_t;

typedef struct lock_set {
	queue_chain_t	task_link;   
	task_t		owner;	     
	ipc_port_t	port;	     
	decl_lck_mtx_data(,lock)     
	uint32_t	ref_count;   

	boolean_t	active;	     
	int		n_ulocks;    

	struct ulock	ulock_list[1];	
} Lock_Set;

#define ULOCK_NULL	((ulock_t) 0)

#define ULOCK_FREE	0
#define ULOCK_HELD	1

extern lck_grp_t	lock_set_grp;
extern lck_attr_t	lock_set_attr;

#define lock_set_lock_init(ls)	lck_mtx_init(&(ls)->lock, &lock_set_grp, &lock_set_attr)
#define lock_set_lock(ls)		lck_mtx_lock(&(ls)->lock)
#define lock_set_unlock(ls)		lck_mtx_unlock(&(ls)->lock)

#define ulock_lock_init(ul)		lck_mtx_init(&(ul)->lock, &lock_set_grp, &lock_set_attr)
#define ulock_lock(ul)			lck_mtx_lock(&(ul)->lock)
#define ulock_unlock(ul)		lck_mtx_unlock(&(ul)->lock)

extern void lock_set_init(void) __attribute__((section("__TEXT, initcode")));

extern	kern_return_t	ulock_release_internal(
					ulock_t		ulock,
					thread_t	thread);

extern	kern_return_t	lock_make_unstable(
					ulock_t 	ulock, 
					thread_t 	thread);

extern	void	ulock_release_all(
					thread_t	thread);

extern	void		lock_set_reference	(lock_set_t lock_set);
extern	void		lock_set_dereference	(lock_set_t lock_set);

#endif	

#endif 
