

#ifndef _KXLD_TYPES_H
#define _KXLD_TYPES_H

#include <stdarg.h>
#include <stdint.h>
#include <mach/boolean.h>       
#include <mach/kern_return.h>

#if (!KERNEL || !__LP64__)
    #define KXLD_USER_OR_ILP32 1
#endif

#if (!KERNEL || __LP64__)
    #define KXLD_USER_OR_LP64 1
#endif

#if (!KERNEL || __ppc__)
    #define KXLD_USER_OR_PPC 1
#endif

#if (!KERNEL || __i386__)
    #define KXLD_USER_OR_I386 1
#endif

#if (!KERNEL || __x86_64__)
    #define KXLD_USER_OR_X86_64 1
#endif

#if (!KERNEL || __arm__)
    #define KXLD_USER_OR_ARM 1
#endif

#if (!KERNEL || __i386__ || __ppc__)
    #define KXLD_USER_OR_COMMON 1
#endif

#if (!KERNEL || !(__i386__ || __ppc__))
    #define KXLD_USER_OR_STRICT_PATCHING 1
#endif

#if (!KERNEL || __i386__ || __ppc__ || __arm__)
    #define KXLD_USER_OR_OBJECT 1
#endif

#if (!KERNEL || __i386__ || __x86_64__ || __arm__)
    #define KXLD_USER_OR_BUNDLE 1
#endif

#define KXLD_USER_OR_GOT 0

typedef struct kxld_context KXLDContext;

#if KERNEL && !__LP64__
typedef uint32_t kxld_addr_t;
typedef uint32_t kxld_size_t;
#else
typedef uint64_t kxld_addr_t;
typedef uint64_t kxld_size_t;
#endif 

enum kxld_flags {
    kKxldFlagDefault = 0x0,
};
typedef enum kxld_flags KXLDFlags;

enum kxld_allocate_flags {
    kKxldAllocateDefault = 0x0,
    kKxldAllocateWritable = 0x1,        
};
typedef enum kxld_allocate_flags KXLDAllocateFlags;

typedef kxld_addr_t (*KXLDAllocateCallback)(size_t size, 
    KXLDAllocateFlags *flags, void *user_data);

typedef enum kxld_log_subsystem {
    kKxldLogLinking = 0x0,
    kKxldLogPatching = 0x01
} KXLDLogSubsystem;

typedef enum kxld_log_level {
    kKxldLogExplicit = 0x0,
    kKxldLogErr = 0x1,
    kKxldLogWarn = 0x2,
    kKxldLogBasic = 0x3,
    kKxldLogDetail = 0x4,
    kKxldLogDebug = 0x5
} KXLDLogLevel;

typedef struct kxld_dependency {
    u_char      * kext;
    u_long        kext_size;
    char        * kext_name;
    u_char      * interface;
    u_long        interface_size;
    char        * interface_name;
    boolean_t     is_direct_dependency;
} KXLDDependency;

typedef void (*KXLDLoggingCallback) (KXLDLogSubsystem sys, KXLDLogLevel level, 
    const char *format, va_list ap, void *user_data);

#endif 

