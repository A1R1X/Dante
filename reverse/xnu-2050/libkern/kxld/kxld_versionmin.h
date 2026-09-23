

#ifndef _KXLD_VERSIONMIN_H_
#define _KXLD_VERSIONMIN_H_

#include <sys/types.h>
#if KERNEL
    #include <libkern/kxld_types.h>
#else
    #include "kxld_types.h"
#endif

struct version_min_command;
typedef struct kxld_versionmin KXLDversionmin;

enum kxld_versionmin_platforms {
    kKxldVersionMinMacOSX,
    kKxldVersionMiniPhoneOS
};

struct kxld_versionmin {
    enum kxld_versionmin_platforms platform;
    uint32_t version;
    boolean_t has_versionmin;
};

void kxld_versionmin_init_from_macho(KXLDversionmin *versionmin, struct version_min_command *src)
    __attribute__((nonnull, visibility("hidden")));

void kxld_versionmin_clear(KXLDversionmin *versionmin)
    __attribute__((nonnull, visibility("hidden")));

u_long kxld_versionmin_get_macho_header_size(void)
    __attribute__((pure, visibility("hidden")));

kern_return_t
kxld_versionmin_export_macho(const KXLDversionmin *versionmin, u_char *buf, 
    u_long *header_offset, u_long header_size)
    __attribute__((pure, nonnull, visibility("hidden")));

#endif 

