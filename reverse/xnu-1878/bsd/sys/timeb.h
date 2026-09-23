

#ifndef _SYS_TIMEB_H_
#define _SYS_TIMEB_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>
#include <sys/_types.h>

#ifndef	_TIME_T
#define	_TIME_T
typedef	__darwin_time_t	time_t;
#endif

struct timeb {
	time_t		time;		
	unsigned short	millitm;	
	short		timezone;	
	short		dstflag;	
};

#ifndef KERNEL
__BEGIN_DECLS

int	ftime(struct timeb *);
__END_DECLS
#endif 

#endif 
