

#ifndef	_DDB_DB_COND_H_
#define	_DDB_DB_COND_H_

#include <mach/boolean.h>
#include <ddb/db_break.h>

void db_cond_free(db_thread_breakpoint_t bkpt);

boolean_t db_cond_check(db_thread_breakpoint_t bkpt);

void db_cond_print(db_thread_breakpoint_t bkpt);

void db_cond_cmd(void);

#endif	
