

#ifndef _MACHINE_TASK_H
#define _MACHINE_TASK_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/task.h"
#else
#error architecture not supported
#endif

#endif 
