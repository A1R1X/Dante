

#ifndef	_KERN_TIMER_H_
#define _KERN_TIMER_H_

#include <stat_time.h>

#include <kern/kern_types.h>

struct timer {
#if	!STAT_TIME
	uint64_t	tstamp;
#endif	
#if	defined(__LP64__)
	uint64_t	all_bits;
#else
	uint32_t	low_bits;
	uint32_t	high_bits;
	uint32_t	high_bits_check;
#endif
};

typedef struct timer	timer_data_t, *timer_t;

#if	STAT_TIME

#include <kern/macro_help.h>

#define TIMER_BUMP(timer, ticks)								\
MACRO_BEGIN														\
	uint32_t	old_low, low;									\
																\
	old_low = (timer)->low_bits;								\
	low = old_low + (ticks);									\
	if (low < old_low)											\
		timer_update((timer), (timer)->high_bits + 1, low);		\
	else														\
		(timer)->low_bits = low;								\
MACRO_END

#define timer_start(timer, tstamp)
#define timer_stop(timer, tstamp)
#define timer_switch(timer, tstamp, new_timer)
#define thread_timer_event(tstamp, new_timer)

#else	

#define	TIMER_BUMP(timer, ticks)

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

#endif	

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
