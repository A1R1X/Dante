

#if defined(SYSCALL_PRE1050) && defined(__LP64__)

#undef __DARWIN_VERS_1050
#define __DARWIN_VERS_1050 0
#define VARIANT_PRE1050 

#include "../select-base.c"

#endif
