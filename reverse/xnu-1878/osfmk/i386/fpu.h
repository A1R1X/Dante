

#ifndef	_I386_FPU_H_
#define	_I386_FPU_H_

#include <kern/thread.h>
#include <kern/kern_types.h>
#include <mach/i386/kern_return.h>
#include <mach/i386/thread_status.h>
#include <i386/proc_reg.h>
#include <i386/thread.h>

typedef	enum {
		FXSAVE32 = 1,
		FXSAVE64 = 2,
		XSAVE32  = 3,
		XSAVE64  = 4,
		FP_UNUSED = 5
	} fp_save_layout_t;

extern int		fp_kind;

extern void		init_fpu(void);
extern void		fpu_module_init(void);
extern void		fpu_free(
				void	* fps);
extern kern_return_t	fpu_set_fxstate(
				thread_t	thr_act,
				thread_state_t	state,
				thread_flavor_t f);
extern kern_return_t	fpu_get_fxstate(
				thread_t	thr_act,
				thread_state_t	state,
				thread_flavor_t f);
extern void		fpu_dup_fxstate(
				thread_t	parent,
				thread_t	child);
extern void		fpnoextflt(void);
extern void		fpextovrflt(void);
extern void		fpexterrflt(void);
extern void		fpSSEexterrflt(void);
extern void		fpflush(thread_t);
extern void		fp_setvalid(boolean_t);
#ifdef __i386__
extern void		fxsave64(struct x86_fx_thread_state *);
extern void		fxrstor64(struct x86_fx_thread_state *);
#endif

extern void clear_fpu(void);
extern void fpu_save_context(thread_t thread);

#endif	
