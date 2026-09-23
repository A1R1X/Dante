

#ifndef	_IPC_IPC_SPACE_H_
#define _IPC_IPC_SPACE_H_

#include <mach/mach_types.h>
#include <mach/boolean.h>
#include <mach/kern_return.h>
#include <mach/vm_types.h>

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE
#if MACH_KERNEL_PRIVATE
#include <mach_kdb.h>
#include <kern/macro_help.h>
#include <kern/kern_types.h>
#include <kern/lock.h>
#include <kern/task.h>
#include <kern/zalloc.h>
#include <ipc/ipc_entry.h>
#include <ipc/ipc_splay.h>
#include <ipc/ipc_types.h>

typedef natural_t ipc_space_refs_t;

struct ipc_space {
	decl_lck_mtx_data(,is_ref_lock_data)
	ipc_space_refs_t is_references;

	decl_lck_mtx_data(,is_lock_data)
	boolean_t is_active;		
	boolean_t is_growing;		
	ipc_entry_t is_table;		
	ipc_entry_num_t is_table_size;	
	struct ipc_table_size *is_table_next; 
	struct ipc_splay_tree is_tree;	
	ipc_entry_num_t is_tree_total;	
	ipc_entry_num_t is_tree_small;	
	ipc_entry_num_t is_tree_hash;	
	boolean_t is_fast;              

	task_t is_task;                 
};

#define	IS_NULL			((ipc_space_t) 0)

extern zone_t ipc_space_zone;

#define is_alloc()		((ipc_space_t) zalloc(ipc_space_zone))
#define	is_free(is)		zfree(ipc_space_zone, (is))

extern ipc_space_t ipc_space_kernel;
extern ipc_space_t ipc_space_reply;
#if	DIPC
extern ipc_space_t ipc_space_remote;
#endif	
#if	DIPC || MACH_KDB
extern ipc_space_t default_pager_space;
#endif	

#define is_fast_space(is)	((is)->is_fast)

#define	is_ref_lock_init(is)	lck_mtx_init(&(is)->is_ref_lock_data, &ipc_lck_grp, &ipc_lck_attr)
#define	is_ref_lock_destroy(is)	lck_mtx_destroy(&(is)->is_ref_lock_data, &ipc_lck_grp)

#define	ipc_space_reference_macro(is)					\
MACRO_BEGIN								\
	lck_mtx_lock(&(is)->is_ref_lock_data);				\
	assert((is)->is_references > 0);				\
	(is)->is_references++;						\
	lck_mtx_unlock(&(is)->is_ref_lock_data);				\
MACRO_END

#define	ipc_space_release_macro(is)					\
MACRO_BEGIN								\
	ipc_space_refs_t _refs;						\
									\
	lck_mtx_lock(&(is)->is_ref_lock_data);				\
	assert((is)->is_references > 0);				\
	_refs = --(is)->is_references;					\
	lck_mtx_unlock(&(is)->is_ref_lock_data);				\
									\
	if (_refs == 0) {						\
		is_lock_destroy(is);					\
		is_ref_lock_destroy(is);				\
		is_free(is);						\
	}								\
MACRO_END

#define	is_lock_init(is)	lck_mtx_init(&(is)->is_lock_data, &ipc_lck_grp, &ipc_lck_attr)
#define	is_lock_destroy(is)	lck_mtx_destroy(&(is)->is_lock_data, &ipc_lck_grp)

#define	is_read_lock(is)	lck_mtx_lock(&(is)->is_lock_data)
#define is_read_unlock(is)	lck_mtx_unlock(&(is)->is_lock_data)
#define is_read_sleep(is)	lck_mtx_sleep(&(is)->is_lock_data,	\
							LCK_SLEEP_DEFAULT,					\
							(event_t)(is),						\
							THREAD_UNINT)

#define	is_write_lock(is)	lck_mtx_lock(&(is)->is_lock_data)
#define	is_write_lock_try(is)	lck_mtx_try_lock(&(is)->is_lock_data)
#define is_write_unlock(is)	lck_mtx_unlock(&(is)->is_lock_data)
#define is_write_sleep(is)	lck_mtx_sleep(&(is)->is_lock_data,	\
							LCK_SLEEP_DEFAULT,					\
							(event_t)(is),						\
							THREAD_UNINT)

#define	is_reference(is)	ipc_space_reference(is)
#define	is_release(is)		ipc_space_release(is)

#define	is_write_to_read_lock(is)

#define	current_space_fast()	(current_task_fast()->itk_space)
#define current_space()		(current_space_fast())

extern kern_return_t ipc_space_create_special(
	ipc_space_t	*spacep);

extern kern_return_t ipc_space_create(
	ipc_table_size_t	initial,
	ipc_space_t		*spacep);

extern void ipc_space_destroy(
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
