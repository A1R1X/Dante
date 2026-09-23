

#ifndef	_SYS_KERNEL_H_
#define _SYS_KERNEL_H_

#include <sys/appleapiopts.h>

#ifdef	KERNEL

#include <sys/param.h>

#ifdef BSD_KERNEL_PRIVATE

extern long hostid;
extern char hostname[MAXHOSTNAMELEN];
extern int hostnamelen;
extern char domainname[MAXHOSTNAMELEN];
extern int domainnamelen;

extern int stathz;		
extern int profhz;		
#endif 

#ifdef KERNEL_PRIVATE
extern int lbolt;		

extern struct timezone tz;			

extern int tick;		
extern int hz;			

#endif 

#endif	

#endif	
