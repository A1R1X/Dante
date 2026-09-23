

#include <mach/vm_param.h>
#include <chud/chud_xnu.h>
#include <machine/machine_routines.h>

extern unsigned int IODefaultCacheBits(addr64_t pa);
extern unsigned int vm_page_free_count;
extern unsigned int vm_page_inactive_count;

__private_extern__ uint64_t 
chudxnu_avail_memory_size(void)
{
    return max_mem;
}

__private_extern__ uint64_t 
chudxnu_phys_memory_size(void)
{
    return mem_actual;
}

__private_extern__
uint64_t chudxnu_free_memory_size(void)
{
    return (uint64_t)vm_page_free_count * (uint64_t)page_size;
}

__private_extern__
uint64_t chudxnu_inactive_memory_size(void)
{
	return (uint64_t)vm_page_inactive_count * (uint64_t)page_size;
}

