

#ifndef _LIBKERN_OSKEXTLIBPRIVATE_H
#define _LIBKERN_OSKEXTLIBPRIVATE_H

#include <sys/cdefs.h>
#include <uuid/uuid.h>

__BEGIN_DECLS
#ifdef KERNEL
#include <libkern/OSTypes.h>
#include <mach/kmod.h>
#include <mach/vm_types.h>
#else
#include <CoreFoundation/CoreFoundation.h>
#include <System/mach/kmod.h>
#endif 
__END_DECLS

#include <libkern/OSReturn.h>

__BEGIN_DECLS

#if PRAGMA_MARK
#pragma mark -

#pragma mark Misc Constants

#endif

typedef uint8_t OSKextExcludeLevel;
#define kOSKextExcludeNone  (0)
#define kOSKextExcludeKext  (1)
#define kOSKextExcludeAll   (2)

#if PRAGMA_MARK
#pragma mark -

#pragma mark Kext/OSBundle Property List Keys

#endif

#define kOSBundleHelperKey      "OSBundleHelper"

#define kOSBundleDeveloperOnlyKey		"OSBundleDeveloperOnly"

#define kAppleSecurityExtensionKey	"AppleSecurityExtension"

#define kAppleKernelExternalComponentKey	"AppleKernelExternalComponent"

#define kOSKernelCPUTypeKey             "OSKernelCPUType"
#define kOSKernelCPUSubtypeKey          "OSKernelCPUSubtype"
#define kOSStartupMkextCRC              "OSStartupMkextCRC"             
#define kOSPrelinkKextCountKey          "OSPrelinkKextCount"            
#define kOSPrelinkPersonalityCountKey   "OSPrelinkPersonalityCount"     

#if PRAGMA_MARK
#pragma mark -

#pragma mark Load Info Keys

#endif

#define kOSBundleMachOHeadersKey                "OSBundleMachOHeaders"
#define kOSBundleCPUTypeKey                     "OSBundleCPUType"
#define kOSBundleCPUSubtypeKey                  "OSBundleCPUSubtype"
#define kOSBundlePathKey                        "OSBundlePath"
#define kOSBundleExecutablePathKey              "OSBundleExecutablePath"
#define kOSBundleUUIDKey                        "OSBundleUUID"
#define kOSBundleStartedKey                     "OSBundleStarted"
#define kOSBundlePrelinkedKey                   "OSBundlePrelinked"
#define kOSBundleLoadTagKey                     "OSBundleLoadTag"
#define kOSBundleLoadAddressKey                 "OSBundleLoadAddress"
#define kOSBundleLoadSizeKey                    "OSBundleLoadSize"
#define kOSBundleWiredSizeKey                   "OSBundleWiredSize"
#define kOSBundleDependenciesKey                "OSBundleDependencies"
#define kOSBundleRetainCountKey                 "OSBundleRetainCount"

#define kOSBundleClassesKey                     "OSBundleClasses"

#define kOSMetaClassNameKey                     "OSMetaClassName"
#define kOSMetaClassSuperclassNameKey           "OSMetaClassSuperclassName"
#define kOSMetaClassTrackingCountKey            "OSMetaClassTrackingCount"

#if PRAGMA_MARK
#pragma mark -

#pragma mark Kext Log Specification

#endif

typedef uint32_t OSKextLogSpec;

#if PRAGMA_MARK

#pragma mark Masks

#endif

#define kOSKextLogLevelMask              ((OSKextLogSpec) 0x00000007)

#define kOSKextLogKextOrGlobalMask       ((OSKextLogSpec) 0x00000008)

#define kOSKextLogFlagsMask              ((OSKextLogSpec) 0x0ffffff0)

#define kOSKextLogVerboseFlagsMask       ((OSKextLogSpec) 0x00000ff0)

#define kOSKextLogConfigMask             ((OSKextLogSpec) 0xf0000000)

#if PRAGMA_MARK

#pragma mark 0xF - Log Level

#endif

#define kOSKextLogExplicitLevel          ((OSKextLogSpec)        0x0)

#define kOSKextLogErrorLevel            ((OSKextLogSpec)        0x1)

#define kOSKextLogWarningLevel          ((OSKextLogSpec)        0x2)

#define kOSKextLogBasicLevel           ((OSKextLogSpec)        0x3)

#define kOSKextLogProgressLevel          ((OSKextLogSpec)        0x4)

#define kOSKextLogStepLevel             ((OSKextLogSpec)        0x5)

#define kOSKextLogDetailLevel           ((OSKextLogSpec)        0x6)

#define kOSKextLogDebugLevel             ((OSKextLogSpec)        0x7)

#if PRAGMA_MARK

#pragma mark 0xF0 - General Activity, Load, Kernel IPC, Personalities

#endif

#define kOSKextLogGeneralFlag            ((OSKextLogSpec)       0x10)

#define kOSKextLogLoadFlag               ((OSKextLogSpec)       0x20)

#define kOSKextLogIPCFlag                ((OSKextLogSpec)       0x40)

#define kOSKextLogArchiveFlag           ((OSKextLogSpec)       0x80)

#if PRAGMA_MARK

#pragma mark 0xF00 - Reserved Verbose Area

#endif

#if PRAGMA_MARK

#pragma mark 0xF000 - Kext diagnostic activity

#endif

#define kOSKextLogValidationFlag         ((OSKextLogSpec)     0x1000)

#define kOSKextLogAuthenticationFlag     ((OSKextLogSpec)     0x2000)

#define kOSKextLogDependenciesFlag       ((OSKextLogSpec)     0x4000)

#if PRAGMA_MARK

#pragma mark 0xF0000 - Archives, caches, directory scan, file access

#endif

#define kOSKextLogDirectoryScanFlag      ((OSKextLogSpec)    0x10000)

#define kOSKextLogFileAccessFlag         ((OSKextLogSpec)    0x20000)

#define kOSKextLogKextBookkeepingFlag    ((OSKextLogSpec)    0x40000)

#if PRAGMA_MARK

#pragma mark 0xF00000 - Linking & Patching

#endif

#define kOSKextLogLinkFlag               ((OSKextLogSpec)   0x100000)

#define kOSKextLogPatchFlag              ((OSKextLogSpec)   0x200000)

#if PRAGMA_MARK

#pragma mark 0xF000000 - Reserved

#endif

#if PRAGMA_MARK

#pragma mark 0xF0000000 - Config Flags

#endif

#if PRAGMA_MARK

#pragma mark Predefined Specifications

#endif

#define kOSKextLogSilentFilter           ((OSKextLogSpec)        0x0)

#define kOSKextLogShowAllFilter          ((OSKextLogSpec) 0x0ffffff7)

#define kOSKextLogShowAllKextsFilter     ((OSKextLogSpec) \
                                           (kOSKextLogShowAllFilter | \
                                            kOSKextLogKextOrGlobalMask))

#if PRAGMA_MARK
#pragma mark -

#pragma mark Kext Version String Processing

#endif

 

typedef int64_t OSKextVersion;

#define kOSKextVersionMaxLength (20)

#define kOSKextVersionUndefined  (0)

OSKextVersion OSKextParseVersionString(const char * versionString);

Boolean OSKextVersionGetString(
    OSKextVersion   aVersion,
    char          * buffer,
    uint32_t        bufferSize);

#ifdef KERNEL

#if PRAGMA_MARK

#pragma mark -
#pragma mark Weak linking

#endif
#ifdef XNU_KERNEL_PRIVATE
void kext_weak_symbol_referenced(void);
#endif 

#if PRAGMA_MARK
#pragma mark -

#pragma mark Miscellaneous Kernel-Only Kext Functions

#endif

vm_map_t kext_get_vm_map(kmod_info_t * info);

#ifdef XNU_KERNEL_PRIVATE

#if CONFIG_DTRACE

void OSKextRegisterKextsWithDTrace(void);

#endif 

void kext_dump_panic_lists(int (*printf_func)(const char *fmt, ...));

#endif 

#ifdef XNU_KERNEL_PRIVATE

#if PRAGMA_MARK
#pragma mark -

#pragma mark Kext Loading C Functions

#endif

uint32_t OSKextGetLoadTagForBundleIdentifier(
    const char * kextIdentifier);

OSReturn OSKextUnloadKextWithLoadTag(uint32_t loadTag);

#endif 

#endif 

#if PRAGMA_MARK
#pragma mark -

#pragma mark Loaded Kext Summary

#endif

#define kOSKextLoadedKextSummaryVersion 2

typedef struct _loaded_kext_summary {
    char        name[KMOD_MAX_NAME];
    uuid_t      uuid;
    uint64_t    address;
    uint64_t    size;
    uint64_t    version;
    uint32_t    loadTag;
    uint32_t    flags;
    uint64_t    reference_list;
} OSKextLoadedKextSummary;

typedef struct _loaded_kext_summary_header {
    uint32_t version;
    uint32_t entry_size;
    uint32_t numSummaries;
    uint32_t reserved; 
    OSKextLoadedKextSummary summaries[0];
} OSKextLoadedKextSummaryHeader;

extern OSKextLoadedKextSummaryHeader * gLoadedKextSummaries;

void OSKextLoadedKextSummariesUpdated(void);

__END_DECLS

#endif 
