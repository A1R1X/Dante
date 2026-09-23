

#ifndef _MACHINE_PMAP_H
#define _MACHINE_PMAP_H

#if defined (__x86_64__) || defined (__i386__)
#include "i386/pmap.h"
#else
#error architecture not supported
#endif

#endif 
