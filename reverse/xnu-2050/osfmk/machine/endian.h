

#ifndef _MACHINE_ENDIAN_H
#define _MACHINE_ENDIAN_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/endian.h"
#else
#error architecture not supported
#endif

#endif 
