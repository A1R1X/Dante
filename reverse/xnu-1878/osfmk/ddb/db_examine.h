

#ifndef	_DDB_DB_EXAMINE_H_
#define	_DDB_DB_EXAMINE_H_

#include <machine/db_machdep.h>
#include <kern/task.h>

void db_examine_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_examine_forward(db_expr_t, boolean_t, db_expr_t, char *);

void db_examine_backward(db_expr_t, boolean_t, db_expr_t, char *);

void db_examine(
	db_addr_t	addr,
	char *		fmt,	
	int		count,	
	task_t		task);

void db_print_cmd(void);

void db_print_loc(
	db_addr_t       loc,
	task_t          task);

void
db_print_inst(
	db_addr_t       loc,
	task_t          task);

void db_print_loc_and_inst(
	db_addr_t	loc,
	task_t		task);

void db_search_cmd(void);

void db_search(
	db_addr_t	addr,
	int		size,
	db_expr_t	value,
	db_expr_t	mask,
	unsigned int	count,
	task_t		task);

#endif	
