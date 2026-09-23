

#ifndef	_SYS_KAS_INFO_H_
#define	_SYS_KAS_INFO_H_

#include <sys/cdefs.h>
#include <Availability.h>

__BEGIN_DECLS

#define	KAS_INFO_KERNEL_TEXT_SLIDE_SELECTOR	(0)	
#define	KAS_INFO_MAX_SELECTOR		(1)

#ifndef KERNEL

int kas_info(int selector, void *value, size_t *size) __OSX_AVAILABLE_STARTING(__MAC_10_8, __IPHONE_NA);

#endif 

__END_DECLS

#endif	
