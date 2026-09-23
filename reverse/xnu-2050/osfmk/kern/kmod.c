

#include <mach/mach_types.h>
#include <mach/vm_types.h>
#include <mach/kern_return.h>
#include <mach/host_priv_server.h>
#include <mach/vm_map.h>

#include <kern/kern_types.h>
#include <kern/thread.h>

#include <vm/vm_kern.h>

#include <libkern/kernel_mach_header.h>

extern void proc_selfname(char * buf, int size);

#define NOT_SUPPORTED_USER64()    \
    do { \
        char procname[64] = "unknown";  \
        proc_selfname(procname, sizeof(procname));  \
        printf("%s is not supported for 64-bit clients (called from %s)\n",  \
            __FUNCTION__, procname);  \
    } while (0)

#define NOT_SUPPORTED_KERNEL()    \
    do { \
        char procname[64] = "unknown";  \
        proc_selfname(procname, sizeof(procname));  \
        printf("%s is not supported on this kernel architecture (called from %s)\n",  \
            __FUNCTION__, procname);  \
    } while (0)

#if __i386__

extern kern_return_t kext_get_kmod_info(
    kmod_info_array_t      * kmod_list,
    mach_msg_type_number_t * kmodCount);
#define KMOD_MIG_UNUSED
#else
#define KMOD_MIG_UNUSED __unused
#endif 

kern_return_t
kmod_create(
    host_priv_t   host_priv __unused,
    vm_address_t  addr __unused,
    kmod_t      * id __unused)
{
    NOT_SUPPORTED_KERNEL();
    return KERN_NOT_SUPPORTED;
}

kern_return_t
kmod_destroy(
    host_priv_t host_priv __unused,
     kmod_t     id __unused)
{
    NOT_SUPPORTED_KERNEL();
    return KERN_NOT_SUPPORTED;
}

kern_return_t
kmod_control(
    host_priv_t              host_priv __unused,
    kmod_t                   id __unused,
    kmod_control_flavor_t    flavor __unused,
    kmod_args_t            * data __unused,
    mach_msg_type_number_t * dataCount __unused)
{
    NOT_SUPPORTED_KERNEL();
    return KERN_NOT_SUPPORTED;
};

kern_return_t
kmod_get_info(
    host_t host __unused,
    kmod_info_array_t * kmod_list KMOD_MIG_UNUSED,
    mach_msg_type_number_t * kmodCount KMOD_MIG_UNUSED);
kern_return_t
kmod_get_info(
    host_t host __unused,
    kmod_info_array_t * kmod_list KMOD_MIG_UNUSED,
    mach_msg_type_number_t * kmodCount KMOD_MIG_UNUSED)
{
#if __i386__
    if (current_task() != kernel_task && task_has_64BitAddr(current_task())) {
        NOT_SUPPORTED_USER64();
        return KERN_NOT_SUPPORTED;
    }
    return kext_get_kmod_info(kmod_list, kmodCount);
#else
    NOT_SUPPORTED_KERNEL();
    return KERN_NOT_SUPPORTED;
#endif 
}
