

#ifdef	PRIVATE

#ifndef	_MACH_I386_SYSCALL_SW_H_
#define _MACH_I386_SYSCALL_SW_H_

#include <architecture/i386/asm_help.h>

#define UNIX_INT     0x80
#define MACH_INT     0x81
#define MACHDEP_INT  0x82
#define DIAG_INT     0x83

#if defined(__i386__)

#ifndef KERNEL

#define UNIX_SYSCALL_TRAP	\
	int $(UNIX_INT)
#define MACHDEP_SYSCALL_TRAP	\
	int $(MACHDEP_INT)

#define kernel_trap(trap_name,trap_number,number_args) \
LEAF(_##trap_name,0) ;\
	movl	$##trap_number, %eax	;\
	call	__sysenter_trap		;\
END(_##trap_name)

#endif 

#endif 

#if defined(__x86_64__)

#ifndef KERNEL

#define UNIX_SYSCALL_TRAP	\
	syscall
#define MACHDEP_SYSCALL_TRAP	\
	syscall

#define kernel_trap(trap_name,trap_number,number_args) \
LEAF(_##trap_name,0) ;\
	movq	%rcx, %r10	;\
	movl	$ SYSCALL_CONSTRUCT_MACH(-##trap_number), %eax	;\
	syscall		;\
END(_##trap_name)

#endif 

#endif 

#define SYSCALL_CLASS_SHIFT	24
#define SYSCALL_CLASS_MASK	(0xFF << SYSCALL_CLASS_SHIFT)
#define SYSCALL_NUMBER_MASK	(~SYSCALL_CLASS_MASK)

#define	I386_SYSCALL_CLASS_MASK		SYSCALL_CLASS_MASK
#define	I386_SYSCALL_ARG_BYTES_SHIFT	(16)
#define	I386_SYSCALL_ARG_DWORDS_SHIFT	(I386_SYSCALL_ARG_BYTES_SHIFT + 2)
#define	I386_SYSCALL_ARG_BYTES_NUM	(64) 
#define	I386_SYSCALL_ARG_DWORDS_MASK	((I386_SYSCALL_ARG_BYTES_NUM >> 2) -1)
#define	I386_SYSCALL_ARG_BYTES_MASK	(((I386_SYSCALL_ARG_BYTES_NUM -1)&~0x3) << I386_SYSCALL_ARG_BYTES_SHIFT)
#define	I386_SYSCALL_NUMBER_MASK	(0xFFFF)

#define SYSCALL_CLASS_NONE	0	
#define SYSCALL_CLASS_MACH	1		
#define SYSCALL_CLASS_UNIX	2	
#define SYSCALL_CLASS_MDEP	3	
#define SYSCALL_CLASS_DIAG	4	
#define SYSCALL_CLASS_IPC	5	

#define SYSCALL_CONSTRUCT_MACH(syscall_number) \
			((SYSCALL_CLASS_MACH << SYSCALL_CLASS_SHIFT) | \
			 (SYSCALL_NUMBER_MASK & (syscall_number)))
#define SYSCALL_CONSTRUCT_UNIX(syscall_number) \
			((SYSCALL_CLASS_UNIX << SYSCALL_CLASS_SHIFT) | \
			 (SYSCALL_NUMBER_MASK & (syscall_number)))
#define SYSCALL_CONSTRUCT_MDEP(syscall_number) \
			((SYSCALL_CLASS_MDEP << SYSCALL_CLASS_SHIFT) | \
			 (SYSCALL_NUMBER_MASK & (syscall_number)))
#define SYSCALL_CONSTRUCT_DIAG(syscall_number) \
			((SYSCALL_CLASS_DIAG << SYSCALL_CLASS_SHIFT) | \
			 (SYSCALL_NUMBER_MASK & (syscall_number)))

#endif	

#endif	
