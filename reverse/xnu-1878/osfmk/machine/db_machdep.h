

#ifndef _MACHINE_DB_MACHDEP_H
#define _MACHINE_DB_MACHDEP_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/db_machdep.h"
#else
#error architecture not supported
#endif

#endif 
