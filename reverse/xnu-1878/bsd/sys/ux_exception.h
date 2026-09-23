

#ifndef	_SYS_UX_EXCEPTION_H_
#define _SYS_UX_EXCEPTION_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_UNSTABLE

#define EXC_UNIX_BAD_SYSCALL	0x10000		

#define EXC_UNIX_BAD_PIPE	0x10001		

#define EXC_UNIX_ABORT		0x10002		

#endif 

#ifdef	KERNEL
#ifdef __APPLE_API_PRIVATE

#include <mach/port.h>

#if defined(__x86_64__)
extern mach_port_t			ux_exception_port;
#else
extern mach_port_name_t			ux_exception_port;
#endif 

boolean_t	machine_exception(int exception, mach_exception_code_t code, 
			mach_exception_subcode_t subcode,
			int *unix_signal, mach_exception_code_t *unix_code);
void	ux_handler_init(void);

#endif 
#endif 

#endif	
