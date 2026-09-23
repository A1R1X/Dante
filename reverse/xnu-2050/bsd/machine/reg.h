

#ifndef _BSD_MACHINE_REG_H_
#define _BSD_MACHINE_REG_H_

#if defined (__i386__) || defined(__x86_64__)
#include "i386/reg.h"
#else
#error architecture not supported
#endif

#endif 
