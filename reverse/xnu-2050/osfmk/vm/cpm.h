

#ifndef	_VM_CPM_H_
#define	_VM_CPM_H_

#include <mach_counters.h>

#include <mach/mach_types.h>
#include <vm/vm_page.h>

extern kern_return_t
cpm_allocate(vm_size_t size, vm_page_t *list, ppnum_t max_pnum, ppnum_t pnum_mask, boolean_t wire, int flags);

#endif	
