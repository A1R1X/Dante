

#ifndef _KDP_X86_COMMON_H_
#define _KDP_X86_COMMON_H_

#include <libsa/types.h>
#include <mach/machine/vm_types.h>
#include <i386/pmap.h>

typedef int (*pmap_traverse_callback)(vm_map_offset_t start,
									  vm_map_offset_t end,
									  void *context);

extern int pmap_traverse_present_mappings(pmap_t pmap,
										  vm_map_offset_t start,
										  vm_map_offset_t end,
										  pmap_traverse_callback callback,
										  void *context);

extern int kern_dump(void);
extern size_t kern_collectth_state_size(void);
extern void kern_collectth_state(thread_t thread, void *buffer, size_t size);

#endif 
