

#ifndef _MACH_I386_THREAD_STATE_H_
#define _MACH_I386_THREAD_STATE_H_

#define I386_THREAD_STATE_MAX	(224)    

#if defined (__i386__) || defined(__x86_64__)
#define THREAD_STATE_MAX	I386_THREAD_STATE_MAX
#endif

#endif	
