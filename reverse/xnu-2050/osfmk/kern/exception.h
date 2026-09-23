

#ifndef _KERN_EXCEPTION_H_
#define _KERN_EXCEPTION_H_

#include <mach/mach_types.h>
#include <mach/thread_status.h>
#include <mach/exception_types.h>
#include <kern/kern_types.h>

struct exception_action {
	struct ipc_port		*port;		
	thread_state_flavor_t	flavor;		
	exception_behavior_t	behavior;	
	boolean_t		privileged;	
};

extern void exception_triage(
	exception_type_t	exception,
	mach_exception_data_t	code,
	mach_msg_type_number_t	codeCnt);

extern kern_return_t sys_perf_notify(thread_t thread, int pid);

extern kern_return_t task_exception_notify(exception_type_t exception,
	mach_exception_data_type_t code, mach_exception_data_type_t subcode);

#endif	
