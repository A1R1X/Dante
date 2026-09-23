

#ifndef	_KERN_TIMER_H_
#define _KERN_TIMER_H_

#include <kern/kern_types.h>

extern int precise_user_kernel_time;

#define use_precise_user_kernel_time(thread) ( precise_user_kernel_time ) 

struct timer {
	uint64_t	tstamp;
#if	defined(__LP64__)
	uint64_t	all_bits;
#else
	uint32_t	low_bits;
	uint32_t	high_bits;
	uint32_t	high_bits_check;
#endif
};

typedef struct timer	timer_data_t, *timer_t;

extern void		timer_start(
					timer_t		timer,
					uint64_t	tstamp);

extern void		timer_stop(
					timer_t		timer,
					uint64_t	tstamp);

extern void		timer_switch(
					timer_t		timer,
					uint64_t	tstamp,
					timer_t		new_timer);

extern void		thread_timer_event(
					uint64_t	tstamp,
					timer_t		new_timer);

extern void		timer_init(
					timer_t		timer);

extern uint64_t	timer_delta(
					timer_t		timer,
					uint64_t	*save);

extern void		timer_advance(
					timer_t		timer,
					uint64_t	delta);

#if	defined(__LP64__)
static inline uint64_t timer_grab(
					timer_t		timer)
{
	return timer->all_bits;
}
#else
extern uint64_t	timer_grab(
					timer_t		timer);

extern void		timer_update(
					timer_t		timer,
					uint32_t	new_high,
					uint32_t	new_low);
#endif	

#endif	
