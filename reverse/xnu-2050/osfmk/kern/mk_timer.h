

#ifndef	_KERN_MK_TIMER_H_
#define	_KERN_MK_TIMER_H_

#ifdef MACH_KERNEL_PRIVATE
#include <mach/mach_types.h>

#include <kern/thread_call.h>

struct mk_timer {
	decl_simple_lock_data(,lock);
	thread_call_data_t 		call_entry;
	uint32_t			is_dead:1,
						is_armed:1;
	int					active;
	ipc_port_t			port;
};

typedef struct mk_timer		*mk_timer_t, mk_timer_data_t;

void		mk_timer_port_destroy(
				ipc_port_t				port);

void		mk_timer_init(void) __attribute__((section("__TEXT, initcode")));

#endif 

#endif 
