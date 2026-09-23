

#ifndef	_KERN_EXTMOD_STATISTICS_H_
#define _KERN_EXTMODE_STATISTICS_H_

#include <kern/task.h>
#include <mach/vm_types.h>

extern void extmod_statistics_incr_task_for_pid(task_t target);
extern void extmod_statistics_incr_thread_set_state(thread_t target);
extern void extmod_statistics_incr_thread_create(task_t target);

#endif	
