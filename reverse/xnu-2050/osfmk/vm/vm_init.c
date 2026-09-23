

#include <mach/machine/vm_types.h>
#include <mach/vm_map.h>
#include <kern/zalloc.h>
#include <kern/kalloc.h>
#include <kern/kext_alloc.h>
#include <vm/vm_object.h>
#include <vm/vm_map.h>
#include <vm/vm_page.h>
#include <vm/vm_kern.h>
#include <vm/memory_object.h>
#include <vm/vm_fault.h>
#include <vm/vm_init.h>

#include <pexpert/pexpert.h>

#include <vm/vm_protos.h>

#define ZONE_MAP_MIN CONFIG_ZONE_MAP_MIN

#define ZONE_MAP_MAX (1024 * 1024 * 1536) 

const vm_offset_t vm_min_kernel_address = VM_MIN_KERNEL_AND_KEXT_ADDRESS;
const vm_offset_t vm_max_kernel_address = VM_MAX_KERNEL_ADDRESS;

boolean_t vm_kernel_ready = FALSE;
boolean_t kmem_ready = FALSE;
boolean_t zlog_ready = FALSE;

vm_offset_t kmapoff_kaddr;
unsigned int kmapoff_pgcnt;

void
vm_mem_bootstrap(void)
{
	vm_offset_t	start, end;
	vm_size_t zsizearg;
	mach_vm_size_t zsize;

	

#define vm_mem_bootstrap_kprintf(x) 

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling vm_page_bootstrap\n"));
	vm_page_bootstrap(&start, &end);

	

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling zone_bootstrap\n"));
	zone_bootstrap();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling vm_object_bootstrap\n"));
	vm_object_bootstrap();

	vm_kernel_ready = TRUE;

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling vm_map_init\n"));
	vm_map_init();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling kmem_init\n"));
	kmem_init(start, end);
	kmem_ready = TRUE;
	

	if (!PE_parse_boot_argn("kmapoff", &kmapoff_pgcnt,
	    sizeof (kmapoff_pgcnt)))
		kmapoff_pgcnt = early_random() & 0x1ff;	

	if (kmapoff_pgcnt > 0 &&
	    vm_allocate(kernel_map, &kmapoff_kaddr,
	    kmapoff_pgcnt * PAGE_SIZE_64, VM_FLAGS_ANYWHERE) != KERN_SUCCESS)
		panic("cannot vm_allocate %u kernel_map pages", kmapoff_pgcnt);

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling pmap_init\n"));
	pmap_init();
	
	zlog_ready = TRUE;

	if (PE_parse_boot_argn("zsize", &zsizearg, sizeof (zsizearg)))
		zsize = zsizearg * 1024ULL * 1024ULL;
	else {
		zsize = sane_size >> 2;				
	}

	if (zsize < ZONE_MAP_MIN)
		zsize = ZONE_MAP_MIN;	
#if defined(__LP64__)
	zsize += zsize >> 1;
#endif  
	if (zsize > sane_size >> 1)
		zsize = sane_size >> 1;	
#if !__LP64__
	if (zsize > ZONE_MAP_MAX)
		zsize = ZONE_MAP_MAX;	
#endif 

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling kext_alloc_init\n"));
	kext_alloc_init();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling zone_init\n"));
	assert((vm_size_t) zsize == zsize);
	zone_init((vm_size_t) zsize);	

	

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling vm_page_module_init\n"));
	vm_page_module_init();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling kalloc_init\n"));
	kalloc_init();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling vm_fault_init\n"));
	vm_fault_init();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling memory_manager_default_init\n"));
	memory_manager_default_init();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling memory_object_control_bootstrap\n"));
	memory_object_control_bootstrap();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: calling device_pager_bootstrap\n"));
	device_pager_bootstrap();

	vm_paging_map_init();

	vm_mem_bootstrap_kprintf(("vm_mem_bootstrap: done\n"));
}

void
vm_mem_init(void)
{
	vm_object_init();
}
