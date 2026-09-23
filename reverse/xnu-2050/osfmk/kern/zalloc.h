

#ifdef	KERNEL_PRIVATE

#ifndef	_KERN_ZALLOC_H_
#define _KERN_ZALLOC_H_

#include <mach/machine/vm_types.h>
#include <kern/kern_types.h>
#include <sys/cdefs.h>

#ifdef	MACH_KERNEL_PRIVATE

#include <zone_debug.h>
#include <kern/lock.h>
#include <kern/locks.h>
#include <kern/queue.h>
#include <kern/thread_call.h>

#if	CONFIG_GZALLOC
typedef struct gzalloc_data {
	uint32_t	gzfc_index;
	vm_offset_t 	*gzfc;
} gzalloc_data_t;
#endif

struct zone {
	int		count;		
	vm_offset_t	free_elements;
	decl_lck_mtx_data(,lock)	
	lck_mtx_ext_t   lock_ext;	
	lck_attr_t      lock_attr;	
	lck_grp_t       lock_grp;	
	lck_grp_attr_t  lock_grp_attr;	
	vm_size_t	cur_size;	
	vm_size_t	max_size;	
	vm_size_t	elem_size;	
	vm_size_t	alloc_size;	
	uint64_t	sum_count;	
	unsigned int
	 exhaustible :1,	
		collectable :1,	
		expandable :1,	
	 allows_foreign :1,
		doing_alloc :1,	
		waiting :1,	
		async_pending :1,	
#if CONFIG_ZLEAKS
	 zleak_on :1,	
#endif	
		caller_acct: 1,   
		doing_gc :1,	
	 noencrypt :1,
		no_callout:1,
		async_prio_refill:1,
		gzalloc_exempt:1,
		alignment_required:1;
	int		index;		
	struct zone *	next_zone;	
	thread_call_data_t call_async_alloc;	
	const char	*zone_name;	
#if	ZONE_DEBUG
	queue_head_t	active_zones;	
#endif	

#if CONFIG_ZLEAKS
	uint32_t num_allocs;		
	uint32_t num_frees;		
	uint32_t zleak_capture;		
#endif 
	uint32_t free_check_count;	
	vm_size_t	prio_refill_watermark;
	thread_t	zone_replenish_thread;
#if	CONFIG_GZALLOC
	gzalloc_data_t	gz;
#endif 
};

typedef struct zinfo_usage_store_t {
	
	uint64_t	alloc __attribute__((aligned(8)));		
	uint64_t	free __attribute__((aligned(8)));		
} zinfo_usage_store_t;
typedef zinfo_usage_store_t *zinfo_usage_t;

extern void		zone_gc(boolean_t);
extern void		consider_zone_gc(boolean_t);

extern void		zone_steal_memory(void);

extern void		zone_bootstrap(void) __attribute__((section("__TEXT, initcode")));

extern void		zone_init(
					vm_size_t	map_size) __attribute__((section("__TEXT, initcode")));

extern void		zinfo_task_init(task_t task);
extern void		zinfo_task_free(task_t task);

extern void		stack_fake_zone_init(int zone_index);
extern void		stack_fake_zone_info(
					int			*count, 
					vm_size_t	*cur_size, 
					vm_size_t	*max_size,
					vm_size_t	*elem_size,
					vm_size_t	*alloc_size, 
					uint64_t	*sum_size,
					int			*collectable, 
					int			*exhaustable,
					int		*caller_acct);

#if		ZONE_DEBUG

extern void		zone_debug_enable(
				zone_t		z);

extern void		zone_debug_disable(
				zone_t		z);

#define zone_debug_enabled(z) z->active_zones.next
#define	ROUNDUP(x,y)		((((x)+(y)-1)/(y))*(y))
#define ZONE_DEBUG_OFFSET	ROUNDUP(sizeof(queue_chain_t),16)
#endif	

#endif	

__BEGIN_DECLS

#ifdef	XNU_KERNEL_PRIVATE

extern void *	zalloc(
					zone_t		zone);

extern void		zfree(
					zone_t		zone,
					void 		*elem);

extern zone_t	zinit(
					vm_size_t	size,		
					vm_size_t	maxmem,		
					vm_size_t	alloc,		
					const char	*name);		

extern void *	zalloc_noblock(
					zone_t		zone);

extern void *	zalloc_canblock(
					zone_t		zone,
					boolean_t	canblock);

extern void *	zget(
					zone_t		zone);

extern void		zcram(
					zone_t		zone,
					vm_offset_t	newmem,
					vm_size_t	size);

extern int		zfill(
					zone_t		zone,
					int			nelem);

extern void		zone_change(
					zone_t			zone,
					unsigned int	item,
					boolean_t		value);
extern void		zone_prio_refill_configure(zone_t, vm_size_t);

#define Z_EXHAUST	1	
#define Z_COLLECT	2	
#define Z_EXPAND	3	
#define	Z_FOREIGN	4	
#define Z_CALLERACCT	5	
#define Z_NOENCRYPT	6	
#define Z_NOCALLOUT 	7	

#define Z_ALIGNMENT_REQUIRED 8
#define Z_GZALLOC_EXEMPT 9	

extern void		zprealloc(
					zone_t		zone,
					vm_size_t	size);

extern integer_t	zone_free_count(
						zone_t		zone);

#define MAX_ZTRACE_DEPTH	15

struct ztrace {
	vm_size_t		zt_size;			
	uint32_t		zt_depth;			
	void*			zt_stack[MAX_ZTRACE_DEPTH];	
	uint32_t		zt_collisions;			
	uint32_t		zt_hit_count;			
};

#if CONFIG_ZLEAKS

extern kern_return_t zleak_activate(void);
extern vm_size_t zleak_max_zonemap_size;
extern vm_size_t zleak_global_tracking_threshold;
extern vm_size_t zleak_per_zone_tracking_threshold;

extern int get_zleak_state(void);

#endif	

extern uint32_t fastbacktrace(uintptr_t* bt, uint32_t max_frames) __attribute__((noinline));
extern uintptr_t hash_mix(uintptr_t);
extern uint32_t hashbacktrace(uintptr_t *, uint32_t, uint32_t);
extern uint32_t hashaddr(uintptr_t, uint32_t);

#define lock_zone(zone)					\
MACRO_BEGIN						\
	lck_mtx_lock_spin(&(zone)->lock);		\
MACRO_END

#define unlock_zone(zone)				\
MACRO_BEGIN						\
	lck_mtx_unlock(&(zone)->lock);			\
MACRO_END

#if	CONFIG_GZALLOC
void gzalloc_init(vm_size_t);
void gzalloc_zone_init(zone_t);
void gzalloc_configure(void);
void gzalloc_reconfigure(zone_t);
boolean_t gzalloc_enabled(void);

vm_offset_t gzalloc_alloc(zone_t, boolean_t);
boolean_t gzalloc_free(zone_t, void *);
#endif 

#endif	

__END_DECLS

#endif	

#endif	
