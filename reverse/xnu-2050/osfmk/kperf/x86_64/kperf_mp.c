

#include <mach/mach_types.h>
#include <i386/mp.h>

#include <kperf/kperf_arch.h>

int
kperf_mp_broadcast( void (*func)(void*), void *arg )
{
	mp_cpus_call( CPUMASK_ALL, ASYNC, func, arg );

	return 0;
}
