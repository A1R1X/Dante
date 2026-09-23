

#ifndef _BSD_MACHINE_DIS_TABLES_H_
#define _BSD_MACHINE_DIS_TABLES_H_

#if defined (__i386__) || defined(__x86_64__)
#include "i386/dis_tables.h"
#else
#error architecture not supported
#endif

#endif 
