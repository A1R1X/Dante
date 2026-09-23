

#include <mach/mach_types.h>

#include <kern/sched.h>
#include <kern/assert.h>
#include <kern/processor.h>
#include <kern/thread.h>
	
uint32_t	avenrun[3] = {0, 0, 0};
uint32_t	mach_factor[3] = {0, 0, 0};

#if defined(CONFIG_SCHED_TRADITIONAL)

#define base(n)		((n) << SCHED_TICK_SHIFT)
#define frac(n)		(((base(n) - 1) * LOAD_SCALE) /	base(n))

static uint32_t		fract[3] = {
	frac(5),		
	frac(30),		
	frac(60),		
};

#undef base
#undef frac

#endif 

static unsigned int		sched_nrun;

typedef void	(*sched_avg_comp_t)(
					void			*param);

static struct sched_average {
	sched_avg_comp_t	comp;
	void				*param;
	int					period; 
	uint64_t			deadline;			
} sched_average[] = {
	{ compute_averunnable, &sched_nrun, 5, 0 },
	{ compute_stack_target, NULL, 5, 1 },
	{ compute_memory_pressure, NULL, 1, 0 },
	{ compute_zone_gc_throttle, NULL, 60, 0 },
	{ compute_pageout_gc_throttle, NULL, 1, 0 },
	{ compute_pmap_gc_throttle, NULL, 60, 0 },
	{ NULL, NULL, 0, 0 }
};

typedef struct sched_average	*sched_average_t;

void
compute_averages(void)
{
	int					ncpus, nthreads, nshared;
	uint32_t			factor_now, average_now, load_now = 0;
	sched_average_t		avg;
	uint64_t			abstime;
	
	

	ncpus = processor_avail_count;
	nthreads = sched_run_count - 1;
	nshared = sched_share_count;

	

	average_now = nthreads * LOAD_SCALE;

	if (nthreads > ncpus)
		factor_now = (ncpus * LOAD_SCALE) / (nthreads + 1);
	else
		factor_now = (ncpus - nthreads) * LOAD_SCALE;

	sched_mach_factor =	((sched_mach_factor << 2) + factor_now) / 5;
	sched_load_average = ((sched_load_average << 2) + average_now) / 5;

	

	if (nshared > nthreads)
		nshared = nthreads;

	if (nshared > ncpus) {
		if (ncpus > 1)
			load_now = nshared / ncpus;
		else
			load_now = nshared;

		if (load_now > NRQS - 1)
			load_now = NRQS - 1;
	}

	

	sched_nrun = nthreads;
	
#if defined(CONFIG_SCHED_TRADITIONAL)

	

	sched_pri_shift = sched_fixed_shift - sched_load_shifts[load_now];

	

	{
		register int		i;

		for (i = 0; i < 3; i++) {
			mach_factor[i] = ((mach_factor[i] * fract[i]) +
						(factor_now * (LOAD_SCALE - fract[i]))) / LOAD_SCALE;

			avenrun[i] = ((avenrun[i] * fract[i]) +
						(average_now * (LOAD_SCALE - fract[i]))) / LOAD_SCALE;
		}
	}
#endif 

	

	abstime = mach_absolute_time();
	for (avg = sched_average; avg->comp != NULL; ++avg) {
		if (abstime >= avg->deadline) {
			(*avg->comp)(avg->param);
			avg->deadline = abstime + avg->period * sched_one_second_interval;
		}
	}
}
