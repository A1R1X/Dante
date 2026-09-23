

#ifndef	_DDB_DB_MACRO_H_
#define	_DDB_DB_MACRO_H_

#include <machine/db_machdep.h>
#include <ddb/db_variables.h>

void db_def_macro_cmd(void);

void db_del_macro_cmd(void);

void db_show_macro(void);

int db_exec_macro(char *name);

int db_arg_variable(
	struct db_variable	*vp,
	db_expr_t		*valuep,
	int			flag,
	db_var_aux_param_t	ap);

#endif	
