

#ifndef _MACHINE_LOCKS_H_
#define _MACHINE_LOCKS_H_

#if defined (__i386__) || defined (__x86_64__)
#include "i386/locks.h"
#else
#error architecture not supported
#endif

#endif 
