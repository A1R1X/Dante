

#ifndef	_I386_THREAD_H_
#define _I386_THREAD_H_

#include <mach/boolean.h>
#include <mach/i386/vm_types.h>
#include <mach/i386/fp_reg.h>
#include <mach/thread_status.h>

#include <kern/lock.h>

#include <i386/iopb.h>
#include <i386/seg.h>
#include <i386/tss.h>
#include <i386/eflags.h>

#include <i386/cpu_data.h>

#include <machine/pal_routines.h>

#ifdef __i386__
struct x86_kernel_state {
	uint32_t	k_ebx;	
	uint32_t	k_esp;
	uint32_t	k_ebp;
	uint32_t	k_edi;
	uint32_t	k_esi;
	uint32_t	k_eip;
	

	uint32_t	dummy[2];
};
#else
struct x86_kernel_state {
	uint64_t	k_rbx;	
	uint64_t	k_rsp;
	uint64_t	k_rbp;
	uint64_t	k_r12;
	uint64_t	k_r13;
	uint64_t	k_r14;
	uint64_t	k_r15;
	uint64_t	k_rip;
};
#endif

__private_extern__ unsigned int _MachineStateCount[];

struct machine_thread {
	void			*sf;
	x86_saved_state_t	*iss;
	void			*ifps;
	void			*ids;
	decl_simple_lock_data(,lock);		
	uint64_t		iss_pte0;
	uint64_t		iss_pte1;
	uint32_t		arg_store_valid;
#ifdef	MACH_BSD
	uint64_t		cthread_self;	
        struct real_descriptor	cthread_desc;
	unsigned long		uldt_selector;	
	struct real_descriptor	uldt_desc;	
#endif

	struct pal_pcb		pal_pcb;

	uint32_t		specFlags;
#define		OnProc		0x1
#define		CopyIOActive 	0x2 
  
#if NCOPY_WINDOWS > 0
        struct {
	        user_addr_t	user_base;
	} copy_window[NCOPY_WINDOWS];
        int			nxt_window;
        int			copyio_state;
#define		WINDOWS_DIRTY	0
#define		WINDOWS_CLEAN	1
#define		WINDOWS_CLOSED	2
#define		WINDOWS_OPENED	3
        uint64_t		physwindow_pte;
        int			physwindow_busy;
#endif
};
typedef struct machine_thread *pcb_t;

#define	THREAD_TO_PCB(Thr)	(&(Thr)->machine)

#define USER_STATE(Thr)		((Thr)->machine.iss)
#define USER_REGS32(Thr)	(saved_state32(USER_STATE(Thr)))
#define USER_REGS64(Thr)	(saved_state64(USER_STATE(Thr)))

#define	user_pc(Thr)		(is_saved_state32(USER_STATE(Thr)) ?	\
					USER_REGS32(Thr)->eip :		\
					USER_REGS64(Thr)->isf.rip )

extern void *get_user_regs(thread_t);

extern void *act_thread_csave(void);
extern void act_thread_catt(void *ctx);
extern void act_thread_cfree(void *ctx);

#define STACK_IKS(stack)	\
	((struct x86_kernel_state *)((stack) + kernel_stack_size) - 1)

static inline vm_offset_t
current_stack_depth(void)
{
	vm_offset_t	stack_ptr;

	assert(get_preemption_level() > 0 || !ml_get_interrupts_enabled());

#if defined(__x86_64__)
       __asm__ volatile("mov %%rsp, %0" : "=m" (stack_ptr));
#else
       __asm__ volatile("mov %%esp, %0" : "=m" (stack_ptr));
#endif
	return (current_cpu_datap()->cpu_kernel_stack
		+ sizeof(struct x86_kernel_state)
		- stack_ptr); 
}

#define	GET_RETURN_PC(addr)	(__builtin_return_address(0))

#endif	
