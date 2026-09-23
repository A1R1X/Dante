

#ifndef _KXLD_H
#define _KXLD_H

#include <sys/types.h>
#include <mach/boolean.h>       
#include <mach/kern_return.h>   
#include <mach/machine.h>       
#include <mach/vm_types.h>

#include "kxld_types.h"

kern_return_t kxld_create_context(
    KXLDContext **context, 
    KXLDAllocateCallback allocate_callback,
    KXLDLoggingCallback log_callback,
    KXLDFlags flags,
    cpu_type_t cputype,
    cpu_subtype_t cpusubtype)
    __attribute__((nonnull(1,2),visibility("default")));

void kxld_destroy_context(
    KXLDContext *context)
    __attribute__((nonnull,visibility("default")));

kern_return_t kxld_link_file(
    KXLDContext *context,
    u_char *file,
    u_long size,
    const char *name,
    void *callback_data,
    KXLDDependency *dependencies,
    u_int num_dependencies,
    u_char **linked_object,
    kxld_addr_t *kmod_info_kern)
    __attribute__((nonnull(1,2,4,6,8,9), visibility("default")));

boolean_t kxld_validate_copyright_string(const char *str)
    __attribute__((pure, nonnull, visibility("default")));

#endif 

