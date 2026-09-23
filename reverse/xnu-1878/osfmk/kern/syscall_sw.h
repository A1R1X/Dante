

#ifndef	_KERN_SYSCALL_SW_H_
#define	_KERN_SYSCALL_SW_H_

#include <mach_assert.h>

typedef	void	mach_munge_t(const void *, void *);

typedef struct {
	int			mach_trap_arg_count;
	int			(*mach_trap_function)(void);
#if 0 
	mach_munge_t		*mach_trap_arg_munge32; 
	mach_munge_t		*mach_trap_arg_munge64; 
#endif
#if	MACH_ASSERT
	const char*		mach_trap_name;
#endif 
} mach_trap_t;

#define MACH_TRAP_TABLE_COUNT   128

extern mach_trap_t		mach_trap_table[];
extern int			mach_trap_count;

#if defined(__i386__) || defined(__x86_64__)
#if	!MACH_ASSERT
#define	MACH_TRAP(name, arg_count, munge32, munge64)	\
		{ (arg_count), (int (*)(void)) (name)  }
#else
#define MACH_TRAP(name, arg_count, munge32, munge64)		\
		{ (arg_count), (int (*)(void)) (name), #name }
#endif 
#else  
#error Unsupported architecture
#endif 

#endif	
