

#if defined(__LP64__) || defined(__arm__)

#include <fcntl.h>
#define __FCNTL	__fcntl

#include "fcntl-base.c"

#endif
