

#ifndef _KXLD_DEMANGLE_H_
#define _KXLD_DEMANGLE_H_

#include <sys/types.h>

const char * kxld_demangle(const char *str, char **buffer, size_t *length)
    __attribute__((pure, nonnull, visibility("hidden")));

#endif 
