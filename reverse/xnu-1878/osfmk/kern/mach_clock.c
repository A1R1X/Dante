

#include <gprof.h>

#include <mach/boolean.h>
#include <mach/machine.h>
#include <mach/time_value.h>
#include <mach/vm_param.h>
#include <mach/vm_prot.h>
#include <kern/clock.h>
#include <kern/cpu_number.h>
#include <kern/host.h>
#include <kern/lock.h>
#include <kern/mach_param.h>
#include <kern/misc_protos.h>
#include <kern/processor.h>
#include <kern/sched.h>
#include <kern/sched_prim.h>
#include <kern/thread.h>

#include <profiling/profile-mk.h>

#if GPROF
static void prof_tick(boolean_t usermode, natural_t pc);
#endif

#if STAT_TIME || GPROF

void
hertz_tick(
#if GPROF
	__unused natural_t	ticks,
#else
	natural_t		ticks,
#endif
	boolean_t		usermode,
#if GPROF
	natural_t		pc)
#else
	__unused natural_t		pc)
#endif
{
	processor_t		processor = current_processor();
	thread_t		thread = current_thread();
	timer_t			state;

	if (usermode) {
		TIMER_BUMP(&thread->user_timer, ticks);

		state = &PROCESSOR_DATA(processor, user_state);
	}
	else {
		
		if ((thread->state & TH_IDLE) == 0) {
			TIMER_BUMP(&thread->system_timer, ticks);
		}
        
		if (processor->state == PROCESSOR_IDLE)
			state = &PROCESSOR_DATA(processor, idle_state);
		else
			state = &PROCESSOR_DATA(processor, system_state);
	}

	TIMER_BUMP(state, ticks);

#if GPROF
	prof_tick(usermode, pc);
#endif	
}

#endif	

#if GPROF

static void
prof_tick(
	boolean_t	usermode,
	natural_t	pc)
{
	struct profile_vars	*pv;
	prof_uptrint_t		s;

	pv = PROFILE_VARS(cpu_number());

	if (usermode) {
		if (pv->active)
			PROF_CNT_INC(pv->stats.user_ticks);
	}
	else {
		if (pv->active) {
			if (current_processor()->state == CPU_STATE_IDLE)
				PROF_CNT_INC(pv->stats.idle_ticks);
			else
				PROF_CNT_INC(pv->stats.kernel_ticks);

			if ((prof_uptrint_t)pc < _profile_vars.profil_info.lowpc)
				PROF_CNT_INC(pv->stats.too_low);
			else {
				s = (prof_uptrint_t)pc - _profile_vars.profil_info.lowpc;
				if (s < pv->profil_info.text_len) {
					LHISTCOUNTER *ptr = (LHISTCOUNTER *) pv->profil_buf;
					LPROF_CNT_INC(ptr[s / HISTFRACTION]);
				}
				else
					PROF_CNT_INC(pv->stats.too_high);
			}
		}
	}
}

#endif	
