

#ifndef _BSD_MACHINE_ENDIAN_H_
#define _BSD_MACHINE_ENDIAN_H_

#if defined (__i386__) || defined(__x86_64__)
#include "i386/endian.h"
#else
#error architecture not supported
#endif

#endif 
