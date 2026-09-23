

#ifndef _MACHINE_CPU_DATA_H
#define _MACHINE_CPU_DATA_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/cpu_data.h"
#else
#error architecture not supported
#endif

#endif 
