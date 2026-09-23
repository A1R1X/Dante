

#ifndef _SYS_SUBRPRF_H_
#define _SYS_SUBRPRF_H_

#include <sys/appleapiopts.h>

#ifdef	KERNEL_PRIVATE

#ifdef __APPLE_API_PRIVATE

#define TOCONS		0x00000001	
#define TOTTY		0x00000002	
#define TOLOG		0x00000004	
#define TOSTR		0x00000008	
#define TOLOGLOCKED	0x00000010	

extern int prf(const char *fmt, va_list ap, int flags, struct tty *ttyp);

#endif 
#endif	

#endif 

