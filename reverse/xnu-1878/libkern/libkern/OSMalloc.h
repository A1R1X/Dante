

#ifndef	LIBKERN_OSMALLOC_h
#define LIBKERN_OSMALLOC_h

#include <sys/cdefs.h>

__BEGIN_DECLS

#include <stdint.h>
#ifdef  MACH_KERNEL_PRIVATE     
#include <kern/queue.h>  
#endif

 
#ifdef  MACH_KERNEL_PRIVATE

#define OSMT_MAX_NAME  (64)

typedef struct _OSMallocTag_ {
    queue_chain_t   OSMT_link;
    uint32_t        OSMT_refcnt;
    uint32_t        OSMT_state;
    uint32_t        OSMT_attr;
    char            OSMT_name[OSMT_MAX_NAME];
} * OSMallocTag;

#define OSMT_VALID_MASK   0xFFFF0000
#define OSMT_VALID        0xDEAB0000
#define OSMT_RELEASED     0x00000001

#define OSMT_ATTR_PAGEABLE  0x01

#else

typedef struct __OSMallocTag__ * OSMallocTag;

typedef struct __OSMallocTag__ * OSMallocTag_t;
#endif

#define OSMT_DEFAULT   0x00

#define OSMT_PAGEABLE  0x01

extern OSMallocTag OSMalloc_Tagalloc(
    const char * name,
    uint32_t    flags);

extern void OSMalloc_Tagfree(OSMallocTag tag);

extern void * OSMalloc(
    uint32_t    size,
    OSMallocTag tag);

extern void * OSMalloc_nowait(
    uint32_t    size,
    OSMallocTag tag);

extern void * OSMalloc_noblock(
    uint32_t    size,
    OSMallocTag tag);

extern void OSFree(
    void      * addr,
    uint32_t    size,
    OSMallocTag tag); 

__END_DECLS

#endif	
