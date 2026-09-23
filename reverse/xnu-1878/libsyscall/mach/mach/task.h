

#if defined(__i386__)
#include <mach/i386/task.h>
#elif defined(__x86_64__)
#include <mach/x86_64/task.h>
#else
#error unknown architecture
#endif 
