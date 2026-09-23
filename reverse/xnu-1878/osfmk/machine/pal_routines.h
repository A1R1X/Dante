

#ifndef _MACHINE_PAL_ROUTINES_H
#define _MACHINE_PAL_ROUTINES_H

#if defined (__i386__) || defined(__x86_64__)
#include "i386/pal_routines.h"
#else
#error architecture not supported
#endif

#endif 
