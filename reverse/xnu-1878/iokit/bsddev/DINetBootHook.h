

#ifndef __DINETBOOKHOOK_H__
#define __DINETBOOKHOOK_H__

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE 

#ifdef __cplusplus
extern "C" {
#endif

#include <sys/types.h>

int di_root_image(const char *path, char devname[], dev_t *dev_p);

#ifdef __cplusplus
};
#endif

#endif 

#endif 
