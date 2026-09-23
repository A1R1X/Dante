

#ifndef _MACHINE_PAL_HIBERNATE_H
#define _MACHINE_PAL_HIBERNATE_H

#if defined (__i386__) || defined(__x86_64__)
#include "i386/pal_hibernate.h"
#else
#error architecture not supported
#endif

#endif 
