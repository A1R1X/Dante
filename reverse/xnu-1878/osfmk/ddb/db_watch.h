

#ifndef	_DDB_DB_WATCH_H_
#define	_DDB_DB_WATCH_H_

#include <mach/machine/vm_types.h>
#include <kern/task.h>
#include <machine/db_machdep.h>

typedef struct db_watchpoint {
	task_t    task;			
	db_addr_t loaddr;		
	db_addr_t hiaddr;		
	struct db_watchpoint *link;	
} *db_watchpoint_t;

void db_deletewatch_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_watchpoint_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_listwatch_cmd(db_expr_t, boolean_t, db_expr_t, char *);

void db_clear_watchpoints(void);

void db_set_watchpoints(void);

boolean_t db_find_watchpoint(
	vm_map_t	map,
	db_addr_t	addr,
	db_regs_t	*regs);

#endif	
