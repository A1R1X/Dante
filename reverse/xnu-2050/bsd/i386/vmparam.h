

#ifndef	_BSD_I386_VMPARAM_H_
#define	_BSD_I386_VMPARAM_H_ 1

#include <sys/resource.h>

#define	USRSTACK	VM_USRSTACK32

#define	USRSTACK64	VM_USRSTACK64

#ifndef DFLDSIZ
#define	DFLDSIZ		(RLIM_INFINITY)		
#endif
#ifndef MAXDSIZ
#define	MAXDSIZ		(RLIM_INFINITY)		
#endif
#ifndef	DFLSSIZ
#define	DFLSSIZ		(8*1024*1024)		
#endif
#ifndef	MAXSSIZ
#define	MAXSSIZ		(64*1024*1024)		
#endif
#ifndef	DFLCSIZ
#define DFLCSIZ		(0)			
#endif
#ifndef	MAXCSIZ
#define MAXCSIZ		(RLIM_INFINITY)		
#endif	

#endif	
