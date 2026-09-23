

#if __i386__

#include <mach/mach_types.h>
#include <libkern/OSKextLib.h>

asm(".constructors_used = 0");
asm(".private_extern .constructors_used");

extern kmod_start_func_t *_realmain;
extern kmod_info_t KMOD_INFO_NAME;

extern kern_return_t OSRuntimeInitializeCPP(kmod_info_t *ki, void *data);
extern kern_return_t OSRuntimeFinalizeCPP(kmod_info_t *ki, void *data);

__private_extern__ kern_return_t _start(kmod_info_t *ki, void *data)
{
    kern_return_t result = OSRuntimeInitializeCPP(ki, data);

    if ((result == KERN_SUCCESS) && _realmain) {
        result = (*_realmain)(ki, data);

       

        if (result != KERN_SUCCESS) {
            (void)OSRuntimeFinalizeCPP(ki, data);
        }
    }

    return result;
}

__private_extern__ const char * OSKextGetCurrentIdentifier(void)
{
    return KMOD_INFO_NAME.name;
}

__private_extern__ const char * OSKextGetCurrentVersionString(void)
{
    return KMOD_INFO_NAME.version;
}

__private_extern__ OSKextLoadTag OSKextGetCurrentLoadTag(void)
{
    return (OSKextLoadTag)KMOD_INFO_NAME.id;
}
#endif
