

#ifndef _I386_UCONTEXT_H_
#define _I386_UCONTEXT_H_

#include <sys/appleapiopts.h>
#include <mach/thread_status.h>

#if !__DARWIN_UNIX03
struct mcontext
#else 
struct __darwin_mcontext
#endif 
{
	i386_exception_state_t	es;
	i386_thread_state_t 	ss;	
	i386_float_state_t	fs;
};

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define I386_MCONTEXT_SIZE	(i386_THREAD_STATE_COUNT + i386_FLOAT_STATE_COUNT + I386_EXCEPTION_STATE_COUNT) * sizeof(int)
#endif 

#ifndef _MCONTEXT_T
#define _MCONTEXT_T
#if defined(__LP64__)
typedef __darwin_mcontext64_t	mcontext_t;
#else
typedef __darwin_mcontext32_t	mcontext_t;
#endif
#endif

#endif 
