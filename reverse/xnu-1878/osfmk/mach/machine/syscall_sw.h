

#ifdef	PRIVATE

#ifndef _MACH_MACHINE_SYSCALL_SW_H_
#define _MACH_MACHINE_SYSCALL_SW_H_

#if defined (__i386__) || defined(__x86_64__)
#include "mach/i386/syscall_sw.h"
#else
#error architecture not supported
#endif

#endif	

#endif	
