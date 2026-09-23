

#ifdef MACH_KERNEL
#include <mig_debug.h>
#endif

#include <mach/message.h>
#include <mach/mig_log.h>

int mig_tracing, mig_errors, mig_full_tracing;

 

void
MigEventTracer(
	mig_who_t		who,
	mig_which_event_t	what,
	mach_msg_id_t		msgh_id,
	unsigned int		size,
	unsigned int		kpd,
	unsigned int		retcode,
	unsigned int		ports,
	unsigned int		oolports,
	unsigned int		ool,
	char			*file,
	unsigned int		line)
{
    printf("%d|%d|%d", who, what, msgh_id); 
    if (mig_full_tracing)
	printf(" -- sz%d|kpd%d|ret(0x%x)|p%d|o%d|op%d|%s, %d", 
	    size, kpd, retcode, ports, oolports, ool, file, line); 
    printf("\n");
}

void
MigEventErrors(
	mig_who_t		who,
	mig_which_error_t	what,
	void			*par,
	char			*file,
	unsigned int		line)
{
    if (what == MACH_MSG_ERROR_UNKNOWN_ID)
	printf("%d|%d|%d -- %s %d\n", who, what, *(int *)par, file, line); 
    else
	printf("%d|%d|%s -- %s %d\n", who, what, (char *)par, file, line); 
}
