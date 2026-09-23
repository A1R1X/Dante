

#if KERNEL

#if !CONFIG_KXLD

#include <libkern/kxld.h>
#include <libkern/kxld_types.h>

#include <kern/debug.h>

kern_return_t
kxld_create_context(KXLDContext **_context __unused,
    KXLDAllocateCallback allocate_callback __unused,
    KXLDLoggingCallback logging_callback __unused,
    KXLDFlags flags __unused, cpu_type_t cputype __unused,
    cpu_subtype_t cpusubtype __unused)
{
    return KERN_SUCCESS;
}

void
kxld_destroy_context(KXLDContext *context __unused)
{
    
}

kern_return_t
kxld_link_file(
    KXLDContext       * context                 __unused,
    u_char            * file                    __unused,
    u_long              size                    __unused,
    const char        * name                    __unused,
    void              * callback_data           __unused,
    KXLDDependency    * dependencies            __unused,
    u_int               ndependencies           __unused,
    u_char           ** linked_object_out       __unused,
    kxld_addr_t       * kmod_info_kern          __unused)
{
    panic("%s (%s) called in kernel without kxld support", __PRETTY_FUNCTION__, name);
    return KERN_SUCCESS;
}

boolean_t 
kxld_validate_copyright_string(const char *str __unused)
{
    return TRUE;
}

#endif

#endif 
