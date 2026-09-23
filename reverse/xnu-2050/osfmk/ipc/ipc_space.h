

#ifndef	_IPC_IPC_SPACE_H_
#define _IPC_IPC_SPACE_H_

#include <mach/mach_types.h>
#include <mach/boolean.h>
#include <mach/kern_return.h>
#include <mach/vm_types.h>

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE
#if MACH_KERNEL_PRIVATE
#include <kern/macro_help.h>
#include <kern/kern_types.h>
#include <kern/lock.h>
#include <kern/task.h>
#include <kern/zalloc.h>
#include <ipc/ipc_entry.h>
#include <ipc/ipc_types.h>

#include <libkern/OSAtomic.h>

typedef natural_t ipc_space_refs_t;
#define IS_REFS_MAX	0x0fffffff
#define IS_INACTIVE	0x40000000	
#define IS_GROWING	0x20000000	

struct ipc_space {
	lck_spin_t	is_lock_data;
	ipc_space_refs_t is_bits;	
	ipc_entry_num_t is_table_size;	
	ipc_entry_t is_table;		
	task_t is_task;                 
	struct ipc_table_size *is_table_next; 
	ipc_entry_num_t is_low_mod;	
	ipc_entry_num_t is_high_mod;	
};

#define	IS_NULL			((ipc_space_t) 0)

#define is_active(is) 		(((is)->is_bits & IS_INACTIVE) != IS_INACTIVE)

static inline void 
is_mark_inactive(ipc_space_t is)
{
	assert(is_active(is));
	OSBitOrAtomic(IS_INACTIVE, &is->is_bits);
}

#define is_growing(is)		(((is)->is_bits & IS_GROWING) == IS_GROWING)

static inline void
is_start_growing(ipc_space_t is)
{
	assert(!is_growing(is));
	OSBitOrAtomic(IS_GROWING, &is->is_bits);
}

static inline void
is_done_growing(ipc_space_t is)	
{
	assert(is_growing(is));
	OSBitAndAtomic(~IS_GROWING, &is->is_bits);
}

extern zone_t ipc_space_zone;

#define is_alloc()		((ipc_space_t) zalloc(ipc_space_zone))
#define	is_free(is)		zfree(ipc_space_zone, (is))

extern ipc_space_t ipc_space_kernel;
extern ipc_space_t ipc_space_reply;
#if	DIPC
extern ipc_space_t ipc_space_remote;
#endif	
#if	DIPC
extern ipc_space_t default_pager_space;
#endif	

extern lck_grp_t 	ipc_lck_grp;
extern lck_attr_t 	ipc_lck_attr;

#define	is_lock_init(is)	lck_spin_init(&(is)->is_lock_data, &ipc_lck_grp, &ipc_lck_attr)
#define	is_lock_destroy(is)	lck_spin_destroy(&(is)->is_lock_data, &ipc_lck_grp)

#define	is_read_lock(is)	lck_spin_lock(&(is)->is_lock_data)
#define is_read_unlock(is)	lck_spin_unlock(&(is)->is_lock_data)
#define is_read_sleep(is)	lck_spin_sleep(&(is)->is_lock_data,	\
							LCK_SLEEP_DEFAULT,					\
							(event_t)(is),						\
							THREAD_UNINT)

#define	is_write_lock(is)	lck_spin_lock(&(is)->is_lock_data)
#define	is_write_lock_try(is)	lck_spin_try_lock(&(is)->is_lock_data)
#define is_write_unlock(is)	lck_spin_unlock(&(is)->is_lock_data)
#define is_write_sleep(is)	lck_spin_sleep(&(is)->is_lock_data,	\
							LCK_SLEEP_DEFAULT,					\
							(event_t)(is),						\
							THREAD_UNINT)

#define is_refs(is)		((is)->is_bits & IS_REFS_MAX)

static inline void
is_reference(ipc_space_t is)
{
	assert(is_refs(is) > 0 && is_refs(is) < IS_REFS_MAX);
	OSIncrementAtomic(&(is->is_bits));
}

static inline void
is_release(ipc_space_t is) {
	assert(is_refs(is) > 0);

        
	if ( 1 == (OSDecrementAtomic(&(is->is_bits)) & IS_REFS_MAX)) {
		is_lock_destroy(is);
		is_free(is);
	}
}
	
#define	current_space_fast()	(current_task_fast()->itk_space)
#define current_space()		(current_space_fast())

extern kern_return_t ipc_space_create_special(
	ipc_space_t	*spacep);

extern kern_return_t ipc_space_create(
	ipc_table_size_t	initial,
	ipc_space_t		*spacep);

extern void ipc_space_terminate(
	ipc_space_t	space);

extern void ipc_space_clean(
	ipc_space_t	space);

#endif 
#endif 

#ifdef  __APPLE_API_UNSTABLE
#ifndef MACH_KERNEL_PRIVATE

extern ipc_space_t		current_space(void);

#endif 
#endif 

extern void ipc_space_reference(
	ipc_space_t	space);

extern void ipc_space_release(
	ipc_space_t	space);

#endif	
