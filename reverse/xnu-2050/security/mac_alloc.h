

#ifndef _SECURITY_MAC_ALLOC_H_
#define	_SECURITY_MAC_ALLOC_H_

#include <mach/machine/vm_types.h>
#include <kern/kern_types.h>
#include <sys/appleapiopts.h>

#ifdef __APPLE_API_EVOLVING

void *	mac_kalloc	(vm_size_t size, int how);
void	mac_kfree	(void *data, vm_size_t size);

void *	mac_mbuf_alloc	(int len, int wait);
void	mac_mbuf_free	(void *data);

int	mac_wire	(void *start, void *end);
int	mac_unwire	(void *start, void *end);

zone_t	mac_zinit	(vm_size_t size, vm_size_t maxmem,
			 vm_size_t alloc, const char *name);
void	mac_zone_change	(zone_t zone, unsigned int item, boolean_t value);
void *	mac_zalloc	(zone_t zone, int how);
void	mac_zfree	(zone_t zone, void *elem);

#define Z_EXHAUST       1       
#define Z_COLLECT       2       
#define Z_EXPAND        3       
#define Z_FOREIGN       4       
#define Z_CALLERACCT	5	

#endif  
#endif	
