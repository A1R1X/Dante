

#ifdef	XNU_KERNEL_PRIVATE

#ifndef	_KERN_STARTUP_H_
#define	_KERN_STARTUP_H_

#include <sys/cdefs.h>
__BEGIN_DECLS

extern void kernel_early_bootstrap(void) __attribute__((section("__TEXT, initcode")));
extern void kernel_bootstrap(void) __attribute__((section("__TEXT, initcode")));

extern void	machine_init(void);

extern void	slave_main(void *machine_param);

extern void	slave_machine_init(void *machine_param);

extern void	device_service_create(void);

#ifdef	MACH_BSD

extern void	bsd_init(void);

#endif	

__END_DECLS

#endif	

#endif	
