

#if defined(__LP64__) || defined(__arm__)

#undef __DARWIN_NON_CANCELABLE
#define __DARWIN_NON_CANCELABLE 1

#include <fcntl.h>
#define __FCNTL	__fcntl_nocancel

#include "fcntl-base.c"

#endif
