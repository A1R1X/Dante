

#ifdef	KERNEL_PRIVATE

#ifndef	_KERN_KALLOC_H_
#define _KERN_KALLOC_H_

#include <mach/machine/vm_types.h>
#include <sys/cdefs.h>

__BEGIN_DECLS

extern void *kalloc(vm_size_t	size);

extern void *kalloc_noblock(vm_size_t	size);

extern void *kget(vm_size_t	size);

extern void kfree(void		*data,
		  vm_size_t	size);

__END_DECLS

#ifdef	MACH_KERNEL_PRIVATE

#include <kern/lock.h>

#define KALLOC_MINSIZE		16

extern void		kalloc_init(void) __attribute__((section("__TEXT, initcode")));

extern void		krealloc(void		**addrp,
				 vm_size_t	old_size,
				 vm_size_t	new_size,
				 simple_lock_t	lock);

extern void		kalloc_fake_zone_init( int );

extern void		kalloc_fake_zone_info(
				int		*count,
				vm_size_t	*cur_size,
				vm_size_t	*max_size,
				vm_size_t	*elem_size,
				vm_size_t	*alloc_size,
				uint64_t	*sum_size,
				int		*collectable,
				int		*exhaustable,
				int		*caller_acct);

extern vm_size_t kalloc_max_prerounded;
extern vm_size_t kalloc_large_total;

#endif	

#endif	

#endif	
