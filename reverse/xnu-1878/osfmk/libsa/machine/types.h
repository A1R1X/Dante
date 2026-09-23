

#ifndef _MACH_MACHINE_TYPES_H
#define _MACH_MACHINE_TYPES_H

#if defined (__i386__) || defined (__x86_64__)
#include "libsa/i386/types.h"
#else
#error architecture not supported
#endif

#endif 
