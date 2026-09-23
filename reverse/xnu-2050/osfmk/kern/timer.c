

#include <machine_timer_routines.h>

#include <mach/kern_return.h>
#include <mach/port.h>
#include <kern/queue.h>
#include <kern/processor.h>
#include <kern/thread.h>
#include <kern/sched_prim.h>
#include <kern/timer.h>

#if CONFIG_EMBEDDED
int precise_user_kernel_time = 0;
#else
int precise_user_kernel_time = 1;
#endif

void
timer_init(
	timer_t		timer)
{
	timer->tstamp = 0;
#if	defined(__LP64__)
	timer->all_bits = 0;
#else
	timer->low_bits = 0;
	timer->high_bits = 0;
	timer->high_bits_check = 0;
#endif	
}

uint64_t
timer_delta(
	timer_t		timer,
	uint64_t	*save)
{
	uint64_t	new, old = *save;

	*save = new = timer_grab(timer);

	return (new - old);
}

void
timer_advance(
	timer_t		timer,
	uint64_t	delta)
{
#if	defined(__LP64__)
	timer->all_bits += delta;
#else
	uint64_t	low;

	low = delta + timer->low_bits;
	if (low >> 32)
		timer_update(timer, (uint32_t)(timer->high_bits + (low >> 32)), (uint32_t)low);
	else
		timer->low_bits = (uint32_t)low;
#endif 	
}

void
timer_start(
	timer_t		timer,
	uint64_t	tstamp)
{
	timer->tstamp = tstamp;
}

void
timer_stop(
	timer_t		timer,
	uint64_t	tstamp)
{
	timer_advance(timer, tstamp - timer->tstamp);
}

void
timer_switch(
	timer_t			timer,
	uint64_t		tstamp,
	timer_t			new_timer)
{
	timer_advance(timer, tstamp - timer->tstamp);
	new_timer->tstamp = tstamp;
}

#if	MACHINE_TIMER_ROUTINES

#else	

void
thread_timer_event(
	uint64_t		tstamp,
	timer_t			new_timer)
{
	processor_t		processor = current_processor();
	timer_t			timer;

	

	timer = PROCESSOR_DATA(processor, thread_timer);
	timer_advance(timer, tstamp - timer->tstamp);

	

	PROCESSOR_DATA(processor, thread_timer) = new_timer;
	new_timer->tstamp = tstamp;
}

#endif	
