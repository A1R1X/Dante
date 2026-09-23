

#ifndef _MACHINE_TIMER_H
#define _MACHINE_TIMER_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/timer.h"
#else
#error architecture not supported
#endif

#endif 
