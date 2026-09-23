

#ifdef	XNU_KERNEL_PRIVATE

#ifndef	_KERN_AFFINITY_H_
#define	_KERN_AFFINITY_H_

#ifdef	MACH_KERNEL_PRIVATE

#include <kern/queue.h>
#include <kern/processor.h>
#include <kern/lock.h>

struct affinity_set {
	struct affinity_space *aset_space;	
	queue_chain_t	aset_affinities;	
	queue_head_t	aset_threads;		
	uint32_t	aset_thread_count;	
	uint32_t	aset_tag;		
	uint32_t	aset_num;		
	processor_set_t	aset_pset;		
};

extern boolean_t	thread_affinity_is_supported(void);
extern void		thread_affinity_dup(thread_t parent, thread_t child);
extern void		thread_affinity_terminate(thread_t thread);
extern void		task_affinity_create(
					task_t,
					task_t);
extern void		task_affinity_deallocate(
					task_t);
extern kern_return_t	task_affinity_info(
					task_t,
					task_info_t,
					mach_msg_type_number_t  *);

#endif	

extern kern_return_t	thread_affinity_set(thread_t thread, uint32_t tag);
extern uint32_t		thread_affinity_get(thread_t thread);
extern void		thread_affinity_exec(thread_t thread);

#endif	

#endif	
