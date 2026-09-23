

#ifndef	_MACHINE_SETJMP_H_
#define	_MACHINE_SETJMP_H_

#if defined (__i386__) || defined(__x86_64__)
#include "i386/setjmp.h"
#else
#error architecture not supported
#endif

#endif	
