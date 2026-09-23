

#include <cputypes.h>
#include <platforms.h>

#include <kern/ast.h>
#include <kern/counters.h>
#include <kern/cpu_number.h>
#include <kern/misc_protos.h>
#include <kern/queue.h>
#include <kern/sched_prim.h>
#include <kern/thread.h>
#include <kern/processor.h>
#include <kern/spl.h>
#include <kern/wait_queue.h>
#include <kern/ledger.h>
#include <mach/policy.h>
#include <machine/trap.h> 
#include <machine/pal_routines.h>
#include <security/mac_mach_internal.h> 

volatile perfASTCallback perfASTHook;

void
ast_init(void)
{
}

extern void chudxnu_thread_ast(thread_t); 

void
ast_taken(
	ast_t		reasons,
	boolean_t	enable
)
{
	boolean_t		preempt_trap = (reasons == AST_PREEMPTION);
	ast_t			*myast = ast_pending();
	thread_t		thread = current_thread();
	perfASTCallback	perf_hook = perfASTHook;

	

	if (perf_hook) {
		if (*myast & AST_CHUD_ALL) {
			(*perf_hook)(reasons, myast);
			
			if (*myast == AST_NONE)
				return;
		}
	}
	else
		*myast &= ~AST_CHUD_ALL;

	reasons &= *myast;
	*myast &= ~reasons;

	

	if (!(thread->state & TH_IDLE)) {
		

		if (	(reasons & AST_URGENT)				&&
				wait_queue_assert_possible(thread)		) {
			if (reasons & AST_PREEMPT) {
				counter(c_ast_taken_block++);
				thread_block_reason(THREAD_CONTINUE_NULL, NULL,
										AST_PREEMPT | AST_URGENT);
			}

			reasons &= ~AST_PREEMPTION;
		}

		

		if (!preempt_trap) {
			ml_set_interrupts_enabled(enable);

#ifdef	MACH_BSD
			

			if (reasons & AST_BSD) {
				thread_ast_clear(thread, AST_BSD);
				bsd_ast(thread);
			}
#endif
#if CONFIG_MACF
			

			if (reasons & AST_MACF) {
				thread_ast_clear(thread, AST_MACF);
				mac_thread_userret(thread);
			}
#endif
			

			if (reasons & AST_APC)
				act_execute_returnhandlers();

			if (reasons & AST_LEDGER) {
				thread_ast_clear(thread, AST_LEDGER);
				ledger_ast(thread);
			}

			

			if (reasons & AST_KPERF)
			{
				thread_ast_clear(thread, AST_KPERF);
				chudxnu_thread_ast(thread);
			}

			ml_set_interrupts_enabled(FALSE);

			

			if (reasons & AST_PREEMPT)
				reasons = csw_check(current_processor());

			if (	(reasons & AST_PREEMPT)				&&
					wait_queue_assert_possible(thread)		) {		
				counter(c_ast_taken_block++);
				thread_block_reason((thread_continue_t)thread_exception_return, NULL, AST_PREEMPT);
			}
		}
	}

	ml_set_interrupts_enabled(enable);
}

void
ast_check(
	processor_t		processor)
{
	thread_t			thread = processor->active_thread;

	processor->current_pri = thread->sched_pri;
	processor->current_thmode = thread->sched_mode;
	if (	processor->state == PROCESSOR_RUNNING		||
			processor->state == PROCESSOR_SHUTDOWN		) {
		ast_t			preempt;

		

		pal_ast_check(thread);

		ast_propagate(thread->ast);

		

		if ((preempt = csw_check(processor)) != AST_NONE)
			ast_on(preempt);
	}
}
