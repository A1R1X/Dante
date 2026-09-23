

#ifndef _SYS_UCONTEXT_H_
#define _SYS_UCONTEXT_H_

#include <sys/cdefs.h>
#include <sys/_types.h>

#define __need_mcontext_t
#define __need_stack_t
#define __need_ucontext_t
#include <sys/_structs.h>

#ifndef _SIGSET_T
#define _SIGSET_T
typedef __darwin_sigset_t	sigset_t;
#endif

#ifdef KERNEL
#include <machine/types.h>	

typedef struct user_ucontext64 {
	int				uc_onstack;
	sigset_t			uc_sigmask;	
	struct user64_sigaltstack 	uc_stack;	
	user_addr_t			uc_link;	
	user_size_t			uc_mcsize;	
	user_addr_t			uc_mcontext64;	
} user_ucontext64_t;

typedef struct user_ucontext32 {
	int				uc_onstack;
	sigset_t			uc_sigmask;	
	struct user32_sigaltstack 	uc_stack;	
	user32_addr_t			uc_link;	
	user32_size_t			uc_mcsize;	
	user32_addr_t			uc_mcontext;	
} user_ucontext32_t;

#endif	

#endif 
