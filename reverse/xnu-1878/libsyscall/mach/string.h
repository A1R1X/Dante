

#ifndef _STRING_H_
#define _STRING_H_

#include <stdarg.h>
#include <_types.h>

#ifndef SIZE_T
#define SIZE_T
typedef __darwin_size_t size_t;
#endif

#ifndef NULL
#define NULL __DARWIN_NULL
#endif

#ifndef _UINTPTR_T
#define _UINTPTR_T
typedef unsigned long   uintptr_t;
#endif 

int _mach_snprintf(char *buffer, int length, const char *fmt, ...);
int _mach_vsnprintf(char *buffer, int length, const char *fmt, va_list ap);

void *memcpy(void *dst0, const void *src0, size_t length);
int memcmp(const void *s1, const void *s2, size_t n);

#endif 
