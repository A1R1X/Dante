

#ifndef	_DDB_DB_TRAP_H_
#define	_DDB_DB_TRAP_H_

#include <mach/boolean.h>

void db_task_trap(
	int		type,
	int		code,
	boolean_t	user_space);

void db_trap(
	int	type,
	int	code);

void thread_kdb_return(void);

#endif	
