

#ifndef	_DDB_DB_AOUT_H_
#define	_DDB_DB_AOUT_H_

#include <machine/db_machdep.h>		
#include <ddb/db_sym.h>			

boolean_t aout_db_sym_init(char *, char *, const char *, char *);

db_sym_t aout_db_lookup(
	db_symtab_t	*stab,
	char *		symstr);

int aout_db_lookup_incomplete(
	db_symtab_t	*stab,
	char *		symstr,
	char **		name,
	int		*len,
	int		*toadd);

int aout_db_print_completion(
	db_symtab_t	*stab,
	char *		symstr);

db_sym_t aout_db_search_symbol(
	db_symtab_t	*symtab,
	db_addr_t	off,
	db_strategy_t	strategy,
	db_expr_t	*diffp);		

void aout_db_symbol_values(
	db_sym_t	sym,
	char		**namep,
	db_expr_t	*valuep);

db_sym_t aout_db_search_by_addr(
	db_symtab_t	*stab,
	db_addr_t	addr,
	char		**file,
	char		**func,
	int 	 	*line,
	db_expr_t	*diff,
	int 		*args);

boolean_t aout_db_line_at_pc(
	db_symtab_t	*stab,
	db_sym_t	sym,
	char		**file,
	int		*line,
	db_expr_t	pc);

int aout_db_qualified_print_completion(
	db_symtab_t	*stab,
	char		*sym);

void aout_db_init(void);

#endif	
