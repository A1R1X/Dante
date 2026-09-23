

#ifndef _MACH_MACHINE_ASM_H
#define _MACH_MACHINE_ASM_H

#if defined (__i386__) || defined(__x86_64__)
#include "mach/i386/asm.h"
#else
#error architecture not supported
#endif

#endif 
