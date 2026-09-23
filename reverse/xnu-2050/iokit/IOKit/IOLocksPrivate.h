

#ifndef __IOKIT_IOLOCKS_PRIVATE_H
#define __IOKIT_IOLOCKS_PRIVATE_H

#ifndef KERNEL
#error IOLocksPrivate.h is for kernel use only
#endif

#include <sys/appleapiopts.h>

#include <IOKit/system.h>

#include <IOKit/IOReturn.h>
#include <IOKit/IOTypes.h>
#include <IOKit/IOLocks.h>

#ifdef __cplusplus
extern "C" {
#endif

IORecursiveLock *
IORecursiveLockAllocWithLockGroup ( lck_grp_t * lockGroup );

#ifdef __cplusplus
} 
#endif

#endif 

