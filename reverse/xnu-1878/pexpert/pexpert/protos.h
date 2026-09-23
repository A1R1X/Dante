

#ifndef _PEXPERT_PROTOS_H_
#define _PEXPERT_PROTOS_H_

#ifdef PEXPERT_KERNEL_PRIVATE

#include <mach/mach_types.h>
#include <mach/vm_types.h>
#include <mach/boolean.h>
#include <stdarg.h>
#include <string.h>
#include <kern/assert.h>

#include <pexpert/machine/protos.h>

extern void printf(const char *fmt, ...);

extern void interrupt_enable(void);
extern void interrupt_disable(void);
#define bcopy_nc bcopy

extern void    
_doprnt(
        register const char     *fmt,
        va_list                 *argp,
        void                    (*putc)(char),
        int                     radix);

#include <machine/io_map_entries.h>

void Debugger(const char *message);

#include <kern/cpu_number.h>
#include <kern/cpu_data.h>

#define kgdb_printf printf

#include <mach/machine/vm_types.h>
#include <device/device_types.h>
#include <kern/kalloc.h>

extern int StartIOKit( void * p1, void * p2, void * p3, void * p4);

extern unsigned char appleClut8[ 256 * 3 ];

#endif 

#endif 
