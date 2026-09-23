

#ifndef _KEXT_ALLOC_H_
#define _KEXT_ALLOC_H_

#include <mach/kern_return.h>
#include <mach/vm_types.h>

__BEGIN_DECLS

void kext_alloc_init(void);

kern_return_t kext_alloc(vm_offset_t *addr, vm_size_t size, boolean_t fixed);

void kext_free(vm_offset_t addr, vm_size_t size);

__END_DECLS

#endif 

