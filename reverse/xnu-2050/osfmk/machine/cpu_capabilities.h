

#ifdef	PRIVATE

#ifndef _MACHINE_CPU_CAPABILITIES_H
#define _MACHINE_CPU_CAPABILITIES_H

#ifdef KERNEL_PRIVATE
#if defined (__i386__) || defined (__x86_64__)
#include "i386/cpu_capabilities.h"
#else
#error architecture not supported
#endif

#else 
#if defined (__i386__) || defined(__x86_64__)
#include <System/i386/cpu_capabilities.h>
#else
#error architecture not supported
#endif
#endif 

#endif 
#endif 
