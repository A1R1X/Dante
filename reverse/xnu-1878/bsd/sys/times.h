

#ifndef	_SYS_TIMES_H_
#define	_SYS_TIMES_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>
#include <sys/_types.h>

#ifndef	_CLOCK_T
#define	_CLOCK_T
typedef	__darwin_clock_t	clock_t;
#endif

struct tms {
	clock_t	tms_utime;	
	clock_t	tms_stime;	
	clock_t	tms_cutime;	
	clock_t	tms_cstime;	
};

#ifndef KERNEL
__BEGIN_DECLS
clock_t	times(struct tms *);
__END_DECLS
#endif
#endif 
