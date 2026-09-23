

#ifdef	KERNEL_PRIVATE

#ifndef _MACHINE_CPU_NUMBER_H
#define _MACHINE_CPU_NUMBER_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/cpu_number.h"
#else
#error architecture not supported
#endif

#endif 

#endif	
