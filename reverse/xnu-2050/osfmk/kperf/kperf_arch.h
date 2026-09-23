

#ifndef _KPERF_ARCH_H
#define _KPERF_ARCH_H

#if defined(__x86_64__)
#include "kperf/x86_64/kperf_arch.h"
#else
#error architecture not supported
#endif

extern int kperf_mp_broadcast( void (*func)(void*), void *arg );

#endif 
