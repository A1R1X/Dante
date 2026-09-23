

#include <string.h>
#include <kern/assert.h> 
#include <mach/i386/vm_param.h>
#include <mach/i386/kern_return.h>
#include <vm/vm_kern.h>
#include <i386/pmap.h>
#include "vmx_shims.h"

void *
vmx_pcalloc(void)
{
	char 		   *pptr;
	kern_return_t	ret;
	ret = kmem_alloc_kobject(kernel_map, (vm_offset_t *)&pptr, PAGE_SIZE);
	if (ret != KERN_SUCCESS) return (NULL);
	bzero(pptr, PAGE_SIZE);
	return (pptr);
}

addr64_t
vmx_paddr(void *va)
{
	return (ptoa_64(pmap_find_phys(kernel_pmap, (addr64_t)(uintptr_t)va)));
}

void
vmx_pfree(void *va)
{
	kmem_free(kernel_map, (vm_offset_t)va, PAGE_SIZE);
}
