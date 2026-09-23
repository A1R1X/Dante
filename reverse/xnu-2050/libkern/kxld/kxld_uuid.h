

#ifndef _KXLD_UUID_H_
#define _KXLD_UUID_H_

#include <sys/types.h>
#if KERNEL
    #include <libkern/kxld_types.h>
#else
    #include "kxld_types.h"
#endif

struct uuid_command;
typedef struct kxld_uuid KXLDuuid;

struct kxld_uuid {
    u_char uuid[16];
    boolean_t has_uuid;
};

void kxld_uuid_init_from_macho(KXLDuuid *uuid, struct uuid_command *src)
    __attribute__((nonnull, visibility("hidden")));

void kxld_uuid_clear(KXLDuuid *uuid)
    __attribute__((nonnull, visibility("hidden")));

u_long kxld_uuid_get_macho_header_size(void)
    __attribute__((pure, visibility("hidden")));

kern_return_t
kxld_uuid_export_macho(const KXLDuuid *uuid, u_char *buf, 
    u_long *header_offset, u_long header_size)
    __attribute__((pure, nonnull, visibility("hidden")));

#endif 

