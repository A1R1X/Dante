

#ifdef	KERNEL_PRIVATE

#ifndef _MACHINE_CPU_AFFINITY_H
#define _MACHINE_CPU_AFFINITY_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/cpu_affinity.h"
#else
#error architecture not supported
#endif

#endif 

#endif	
