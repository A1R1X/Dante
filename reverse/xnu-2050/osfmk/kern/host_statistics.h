

#ifndef	_KERN_HOST_STATISTICS_H_
#define _KERN_HOST_STATISTICS_H_

#include <libkern/OSAtomic.h>
#include <mach/vm_statistics.h>
#include <kern/processor.h>

#define VM_STAT_INCR(event)									\
MACRO_BEGIN											\
	OSAddAtomic64(1, (SInt64 *) (&(PROCESSOR_DATA(current_processor(), vm_stat).event)));	\
MACRO_END

#endif	
