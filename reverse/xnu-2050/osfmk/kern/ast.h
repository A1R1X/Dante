

#ifndef _KERN_AST_H_
#define _KERN_AST_H_

#include <platforms.h>

#include <kern/assert.h>
#include <kern/macro_help.h>
#include <kern/lock.h>
#include <kern/spl.h>
#include <machine/ast.h>

typedef uint32_t		ast_t;

#define AST_PREEMPT		0x01
#define AST_QUANTUM		0x02
#define AST_URGENT		0x04
#define AST_HANDOFF		0x08
#define AST_YIELD		0x10
#define AST_APC			0x20	
#define AST_LEDGER		0x40

#define AST_BSD			0x80
#define AST_KPERF		0x100   
#define	AST_MACF		0x200	

#define AST_NONE		0x00
#define AST_ALL			(~AST_NONE)

#define AST_SCHEDULING	(AST_PREEMPTION | AST_YIELD | AST_HANDOFF)
#define AST_PREEMPTION	(AST_PREEMPT | AST_QUANTUM | AST_URGENT)

#ifdef  MACHINE_AST

#else   

#define aston(mycpu)
#define astoff(mycpu)

#endif  

#define AST_CHUD_URGENT     0x800
#define AST_CHUD            0x400

#define AST_CHUD_ALL        (AST_CHUD_URGENT|AST_CHUD)

extern void		ast_init(void);

extern void		ast_taken(
					ast_t		mask,
					boolean_t	enable);

extern void    	ast_check(
					processor_t		processor);

extern ast_t 	*ast_pending(void);

#ifndef MACHINE_AST_PER_THREAD
#define MACHINE_AST_PER_THREAD  0
#endif

#define AST_PER_THREAD	(AST_APC | AST_BSD | AST_MACF | MACHINE_AST_PER_THREAD | AST_LEDGER)

#define ast_on_fast(reasons)					\
MACRO_BEGIN										\
	ast_t	*myast = ast_pending();				\
												\
	if ((*myast |= (reasons)) != AST_NONE)		\
		{ aston(myast); }						\
MACRO_END

#define ast_off_fast(reasons)					\
MACRO_BEGIN										\
	ast_t	*myast = ast_pending();				\
												\
	if ((*myast &= ~(reasons)) == AST_NONE)		\
		{ astoff(myast); }						\
MACRO_END

#define ast_propagate(reasons)		ast_on(reasons)

#define ast_context(act)													\
MACRO_BEGIN																	\
	ast_t	*myast = ast_pending();											\
																			\
	if ((*myast = ((*myast &~ AST_PER_THREAD) | (act)->ast)) != AST_NONE)	\
		{ aston(myast);	}													\
	else																	\
		{ astoff(myast); }													\
MACRO_END

#define ast_on(reason)			     ast_on_fast(reason)
#define ast_off(reason)			     ast_off_fast(reason)

#define thread_ast_set(act, reason)		\
						(hw_atomic_or_noret(&(act)->ast, (reason)))
#define thread_ast_clear(act, reason)	\
						(hw_atomic_and_noret(&(act)->ast, ~(reason)))
#define thread_ast_clear_all(act)		\
						(hw_atomic_and_noret(&(act)->ast, AST_NONE))

#ifdef MACH_BSD

extern void astbsd_on(void);
extern void act_set_astbsd(thread_t);
extern void bsd_ast(thread_t);

#endif 

#endif  
