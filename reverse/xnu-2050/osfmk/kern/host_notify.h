

#ifndef	_KERN_HOST_NOTIFY_H_
#define	_KERN_HOST_NOTIFY_H_

#ifdef MACH_KERNEL_PRIVATE
#include <mach/mach_types.h>

void	host_notify_port_destroy(
			ipc_port_t			port);

void	host_notify_calendar_change(void);

void	host_notify_init(void) __attribute__((section("__TEXT, initcode")));

#endif 

#endif 
