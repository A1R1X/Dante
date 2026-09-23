

#ifndef _OSCPPDEBUG_H
#define _OSCPPDEBUG_H

#include <libkern/OSBase.h>

#define OSCPP_DEBUG

#ifdef OSCPP_DEBUG

__BEGIN_DECLS

extern int debug_malloc_size;
extern int debug_iomalloc_size;
extern int debug_container_malloc_size;

extern int debug_ivars_size;

void OSPrintMemory(void);

__END_DECLS

#endif

#endif    
