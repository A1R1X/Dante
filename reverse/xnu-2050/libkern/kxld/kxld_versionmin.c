

#include <string.h>
#include <mach-o/loader.h>
#include <sys/types.h>

#define DEBUG_ASSERT_COMPONENT_NAME_STRING "kxld"
#include <AssertMacros.h>

#include "kxld_util.h"
#include "kxld_versionmin.h"

void
kxld_versionmin_init_from_macho(KXLDversionmin *versionmin, struct version_min_command *src)
{
    check(versionmin);
    check(src);
    check((src->cmd == LC_VERSION_MIN_MACOSX) || (src->cmd == LC_VERSION_MIN_IPHONEOS));

    switch (src->cmd) {
        case LC_VERSION_MIN_MACOSX:
            versionmin->platform = kKxldVersionMinMacOSX;
            break;
        case LC_VERSION_MIN_IPHONEOS:
            versionmin->platform = kKxldVersionMiniPhoneOS;
            break;
    }

    versionmin->version = src->version;
    versionmin->has_versionmin = TRUE;
}

void
kxld_versionmin_clear(KXLDversionmin *versionmin)
{
    bzero(versionmin, sizeof(*versionmin));
}

u_long
kxld_versionmin_get_macho_header_size(void)
{
    return sizeof(struct version_min_command);
}

kern_return_t
kxld_versionmin_export_macho(const KXLDversionmin *versionmin, u_char *buf, 
    u_long *header_offset, u_long header_size)
{
    kern_return_t rval = KERN_FAILURE;
    struct version_min_command *versionminhdr = NULL;

    check(versionmin);
    check(buf);
    check(header_offset);

    require_action(sizeof(*versionminhdr) <= header_size - *header_offset, finish,
        rval=KERN_FAILURE);
    versionminhdr = (struct version_min_command *) ((void *) (buf + *header_offset));
    bzero(versionminhdr, sizeof(*versionminhdr));
    *header_offset += sizeof(*versionminhdr);

    switch (versionmin->platform) {
        case kKxldVersionMinMacOSX:
            versionminhdr->cmd = LC_VERSION_MIN_MACOSX;
            break;
        case kKxldVersionMiniPhoneOS:
            versionminhdr->cmd = LC_VERSION_MIN_IPHONEOS;
            break;
    }
    versionminhdr->cmdsize = (uint32_t) sizeof(*versionminhdr);
    versionminhdr->version = versionmin->version;
    versionminhdr->sdk = 0;

    rval = KERN_SUCCESS;

finish:
    return rval;
}

