

#ifndef _KXLD_SRCVERSION_H_
#define _KXLD_SRCVERSION_H_

#include <sys/types.h>
#if KERNEL
#include <libkern/kxld_types.h>
#else
#include "kxld_types.h"
#endif

struct source_version_command;
typedef struct kxld_srcversion KXLDsrcversion;

struct kxld_srcversion {
    uint64_t    version;
    boolean_t   has_srcversion;
};

void kxld_srcversion_init_from_macho(KXLDsrcversion *srcversion, struct source_version_command *src)
__attribute__((nonnull, visibility("hidden")));

void kxld_srcversion_clear(KXLDsrcversion *srcversion)
__attribute__((nonnull, visibility("hidden")));

u_long kxld_srcversion_get_macho_header_size(void)
__attribute__((pure, visibility("hidden")));

kern_return_t
kxld_srcversion_export_macho(const KXLDsrcversion *srcversion, u_char *buf, 
                       u_long *header_offset, u_long header_size)
__attribute__((pure, nonnull, visibility("hidden")));

#endif 
