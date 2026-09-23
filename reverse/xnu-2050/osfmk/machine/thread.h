

#ifndef _MACHINE_THREAD_H
#define _MACHINE_THREAD_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/thread.h"
#else
#error architecture not supported
#endif

#endif 
