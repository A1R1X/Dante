

#ifndef	_KERN_SYSCALL_SUBR_H_
#define _KERN_SYSCALL_SUBR_H_

#include <mach/mach_traps.h>

extern void		thread_depress_abstime(
					uint64_t		interval);

extern void		thread_depress_ms(
					mach_msg_timeout_t	interval);

extern kern_return_t	thread_depress_abort_internal(
							thread_t				thread);

extern void		thread_depress_expire(
					void			*thread,
					void			*p1);

extern void		thread_poll_yield(
					thread_t		self);

#endif	
