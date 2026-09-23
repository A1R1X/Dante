

#ifndef	_DDB_DB_RUN_H_
#define	_DDB_DB_RUN_H_

#include <mach/boolean.h>
#include <machine/db_machdep.h>
#include <kern/task.h>

boolean_t db_stop_at_pc(
	boolean_t	*is_breakpoint,
	task_t		task,
	task_t		space);

void db_restart_at_pc(
	boolean_t	watchpt,
	task_t	  	task);

void db_single_step(
	db_regs_t	*regs,
	task_t	  	task);

void db_single_step_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_trace_until_call_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_trace_until_matching_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_continue_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_continue_gdb(db_expr_t, boolean_t, db_expr_t, char *);

boolean_t db_in_single_step(void);

#endif	
