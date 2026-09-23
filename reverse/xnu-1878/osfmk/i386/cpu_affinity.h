

#ifdef KERNEL_PRIVATE
#ifndef _I386_CPU_AFFINITY_H_
#define _I386_CPU_AFFINITY_H_

#include <i386/cpu_topology.h>

typedef struct x86_affinity_set
{
    struct x86_affinity_set	*next;	
    struct x86_cpu_cache	*cache;		
    processor_set_t		pset;	
    uint32_t			num;	
} x86_affinity_set_t;

extern x86_affinity_set_t *x86_affinities;	

extern int		ml_get_max_affinity_sets(void);
extern processor_set_t	ml_affinity_to_pset(uint32_t affinity_num);

#endif 
#endif 
