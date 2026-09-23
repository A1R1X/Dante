

#ifdef	KERNEL_PRIVATE

#ifndef _MACHINE_IO_MAP_ENTRIES_H_
#define _MACHINE_IO_MAP_ENTRIES_H_

#if defined (__i386__) || defined (__x86_64__)
#include "i386/io_map_entries.h"
#else
#error architecture not supported
#endif

#endif 

#endif	
