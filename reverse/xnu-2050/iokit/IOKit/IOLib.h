

#ifndef __IOKIT_IOLIB_H
#define __IOKIT_IOLIB_H

#ifndef KERNEL
#error IOLib.h is for kernel use only
#endif

#include <stdarg.h>
#include <sys/cdefs.h>

#include <sys/appleapiopts.h>

#include <IOKit/system.h>

#include <IOKit/IOReturn.h>
#include <IOKit/IOTypes.h>
#include <IOKit/IOLocks.h>

#include <libkern/OSAtomic.h>

__BEGIN_DECLS

#include <kern/thread_call.h>
#include <kern/clock.h>

#define min(a,b) ((a) < (b) ? (a) : (b))
#define max(a,b) ((a) > (b) ? (a) : (b))

typedef thread_t IOThread;
typedef void (*IOThreadFunc)(void *argument);

void * IOMalloc(vm_size_t size);

void   IOFree(void * address, vm_size_t size);

void * IOMallocAligned(vm_size_t size, vm_offset_t alignment);

void   IOFreeAligned(void * address, vm_size_t size);

void * IOMallocContiguous(vm_size_t size, vm_size_t alignment,
			   IOPhysicalAddress * physicalAddress) __attribute__((deprecated));

void   IOFreeContiguous(void * address, vm_size_t size) __attribute__((deprecated));

void * IOMallocPageable(vm_size_t size, vm_size_t alignment);

void IOFreePageable(void * address, vm_size_t size);

#define IONew(type,number)        (type*)IOMalloc(sizeof(type) * (number) )
#define IODelete(ptr,type,number) IOFree( (ptr) , sizeof(type) * (number) )

UInt8 IOMappedRead8(IOPhysicalAddress address);

UInt16 IOMappedRead16(IOPhysicalAddress address);

UInt32 IOMappedRead32(IOPhysicalAddress address);

UInt64 IOMappedRead64(IOPhysicalAddress address);

void IOMappedWrite8(IOPhysicalAddress address, UInt8 value);

void IOMappedWrite16(IOPhysicalAddress address, UInt16 value);

void IOMappedWrite32(IOPhysicalAddress address, UInt32 value);

void IOMappedWrite64(IOPhysicalAddress address, UInt64 value);

IOReturn IOSetProcessorCacheMode( task_t task, IOVirtualAddress address,
				  IOByteCount length, IOOptionBits cacheMode ) __attribute__((deprecated));

IOReturn IOFlushProcessorCache( task_t task, IOVirtualAddress address,
				  IOByteCount length );

#define IOThreadSelf() (current_thread())

IOThread IOCreateThread(IOThreadFunc function, void *argument) __attribute__((deprecated));

void IOExitThread(void) __attribute__((deprecated));

void IOSleep(unsigned milliseconds);

void IODelay(unsigned microseconds);

void IOPause(unsigned nanoseconds);

void IOLog(const char *format, ...)
__attribute__((format(printf, 1, 2)));

void IOLogv(const char *format, va_list ap);

#ifndef _FN_KPRINTF
#define	_FN_KPRINTF
void kprintf(const char *format, ...);
#endif
#ifndef _FN_KPRINTF_DECLARED
#define	_FN_KPRINTF_DECLARED
#endif

const char *IOFindNameForValue(int value, 
	const IONamedValue *namedValueArray);

IOReturn IOFindValueForName(const char *string, 
	const IONamedValue *regValueArray,
	int *value);				

 
void Debugger(const char * reason);
#if __LP64__
#define IOPanic(reason) panic("%s", reason)
#else
void IOPanic(const char *reason) __attribute__((deprecated));
#endif

#ifdef __cplusplus
class OSDictionary;
#endif

#ifdef __cplusplus
OSDictionary *
#else
struct OSDictionary *
#endif
IOBSDNameMatching( const char * name );

#ifdef __cplusplus
OSDictionary *
#else
struct OSDictionary *
#endif
IOOFPathMatching( const char * path, char * buf, int maxLen ) __attribute__((deprecated));

IOAlignment IOSizeToAlignment(unsigned int size);
unsigned int IOAlignmentToSize(IOAlignment align);

static inline IOFixed IOFixedMultiply(IOFixed a, IOFixed b)
{
    return (IOFixed)((((SInt64) a) * ((SInt64) b)) >> 16);
}

static inline IOFixed IOFixedDivide(IOFixed a, IOFixed b)
{
    return (IOFixed)((((SInt64) a) << 16) / ((SInt64) b));
}

#define IORound(value,multiple) \
        ((((value) + (multiple) - 1) / (multiple)) * (multiple))

#define IOTrunc(value,multiple) \
        (((value) / (multiple)) * (multiple));

#if defined(__APPLE_API_OBSOLETE)

void IOGetTime( mach_timespec_t * clock_time) __attribute__((deprecated));

#if !defined(__LP64__)

#undef eieio
#define eieio() \
    OSSynchronizeIO()

extern mach_timespec_t IOZeroTvalspec;

#endif 

#endif 

__END_DECLS

#endif 
