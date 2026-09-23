

#ifndef _KERN_TIMER_QUEUE_H_
#define _KERN_TIMER_QUEUE_H_

#include <mach/mach_types.h>

#ifdef MACH_KERNEL_PRIVATE

#include <kern/queue.h>

extern mpqueue_head_t *timer_queue_assign(
				uint64_t		deadline);

extern uint64_t		timer_call_slop(
						uint64_t		deadline);

extern void		timer_queue_cancel(
				mpqueue_head_t		*queue,
				uint64_t		deadline,
				uint64_t		new_deadline);

extern uint64_t		timer_queue_expire(
				mpqueue_head_t		*queue,
				uint64_t		deadline);

extern void		timer_queue_shutdown(
				mpqueue_head_t		*queue);

extern int		timer_queue_migrate(
				mpqueue_head_t		*from,
				mpqueue_head_t		*to);

#endif	

#endif	
