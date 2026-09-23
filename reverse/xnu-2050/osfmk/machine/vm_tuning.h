

#ifndef _MACHINE_VM_TUNING_H
#define _MACHINE_VM_TUNING_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/vm_tuning.h"
#else
#error architecture not supported
#endif

#endif 
