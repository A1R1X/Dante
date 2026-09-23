

#include <mach/mach_types.h>
#include <sys/types.h> 

#include <kperf/context.h>
#include <kperf/filter.h>

#define NPIDS (4)
int pid_list[NPIDS];

int
kperf_filter_should_sample(struct kperf_context *context)
{
	int i, restricted = 0;

	
	for( i = 0; i < NPIDS; i++ )
	{
		if( context->cur_pid == pid_list[i] )
			return 1;

		if( pid_list[i] != -1 )
			restricted = 1;
	}

	
	if( restricted )
		return 0;

	
	return 1;
}

int
kperf_filter_on_pid(void)
{
	int i;

	for( i = 0; i < NPIDS; i++ )
		if( pid_list[i] != -1 )
			return 1;

	return 0;
}

void
kperf_filter_pid_list( int *outcount, int **outv )
{
	int i, found = 0;

	for( i = 0; i < NPIDS; i++ )
		if( pid_list[i] != -1 )
			found = 1;

	if( !found )
	{
		*outcount = 0;
		*outv = NULL;
		return;
	}

	
	*outcount = NPIDS;
	*outv = pid_list;
}

void
kperf_filter_free_pid_list( int *incount, int **inv )
{
	
	(void) incount;
	(void) inv;
}

void
kperf_filter_init(void)
{
	int i;
	for( i = 0; i < NPIDS; i++ )
		pid_list[i] = -1;
}
