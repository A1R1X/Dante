

#ifndef	_I386_TRAP_H_
#define	_I386_TRAP_H_

#define	T_DIVIDE_ERROR		0
#define	T_DEBUG			1
#define	T_NMI			2		
#define	T_INT3			3		
#define	T_OVERFLOW		4		
#define	T_OUT_OF_BOUNDS		5		
#define	T_INVALID_OPCODE	6		
#define	T_NO_FPU		7		
#define	T_DOUBLE_FAULT		8		
#define	T_FPU_FAULT		9
#define T_INVALID_TSS		10
#define	T_SEGMENT_NOT_PRESENT	11
#define	T_STACK_FAULT		12
#define	T_GENERAL_PROTECTION	13
#define	T_PAGE_FAULT		14

#define	T_FLOATING_POINT_ERROR	16
#define	T_WATCHPOINT		17
#define T_MACHINE_CHECK		18
#define T_SSE_FLOAT_ERROR       19

#define T_DTRACE_RET            127

#define	T_SYSENTER		0x84
#define	T_SYSCALL		0x85

#define T_PREEMPT		255

#define TRAP_NAMES "divide error", "debug trap", "NMI", "breakpoint", \
		   "overflow", "bounds check", "invalid opcode", \
		   "no coprocessor", "double fault", "coprocessor overrun", \
		   "invalid TSS", "segment not present", "stack bounds", \
		   "general protection", "page fault", "(reserved)", \
		   "coprocessor error", "watchpoint", "machine check", "SSE floating point"

#define	T_PF_PROT		0x1		
#define	T_PF_WRITE		0x2		
#define	T_PF_USER		0x4		

#ifdef PAE
#define	T_PF_RSVD		0x8		
#define T_PF_EXECUTE		0x10		
#endif

#if !defined(ASSEMBLER) && defined(MACH_KERNEL)

#include <i386/thread.h>

extern void		i386_exception(
				int			exc,
				mach_exception_code_t	code,
				mach_exception_subcode_t subcode);

extern void		sync_iss_to_iks(x86_saved_state_t *regs);

extern void		sync_iss_to_iks_unconditionally(
				x86_saved_state_t	*regs);

extern void		kernel_trap(x86_saved_state_t *regs, uintptr_t *lo_spp);

extern void		user_trap(x86_saved_state_t *regs);

extern void		interrupt(x86_saved_state_t *regs);

#ifdef __i386__
extern void		panic_double_fault32(int code);
extern void		panic_machine_check32(int	code);
#endif
extern void		panic_double_fault64(x86_saved_state_t *regs);
extern void		panic_machine_check64(x86_saved_state_t *regs);

extern void		i386_astintr(int preemption);

typedef kern_return_t (*perfCallback)(
				int			trapno,
				void			*regs,
				uintptr_t		*lo_spp,
				      int);

typedef kern_return_t (*perfASTCallback)(ast_t reasons, ast_t *myast);

extern volatile perfCallback perfTrapHook;
extern volatile perfASTCallback perfASTHook;
extern volatile perfCallback perfIntHook;

extern void		panic_i386_backtrace(void *, int, const char *, boolean_t, x86_saved_state_t *);
#if MACH_KDP
extern boolean_t	kdp_i386_trap(
				unsigned int,
#ifdef __i386__
				x86_saved_state32_t *,
#else
				x86_saved_state64_t *,
#endif
				kern_return_t,
				vm_offset_t);
#endif 
#endif	

#endif	
