

#ifndef	_DDB_DB_COMMAND_H_
#define	_DDB_DB_COMMAND_H_

#include <machine/db_machdep.h>
#include <db_machine_commands.h>

typedef void	(*db_func)(db_expr_t, boolean_t, db_expr_t, char *);

struct db_command {
	const char *name;	
	db_func	fcn;		
	int	flag;		
#define	CS_OWN		0x1	    
#define	CS_MORE		0x2	    

#define	CS_SET_DOT	0x100	    
	struct db_command *more;   
};

extern db_addr_t	db_dot;		
extern db_addr_t	db_last_addr;	
extern db_addr_t	db_prev;	

extern db_addr_t	db_next;	

void db_command_loop(void);

void db_machine_commands_install(struct db_command *ptr);

boolean_t db_exec_cmd_nest(
	const char	*cmd,
	int		size);

void db_error(const char *s);

boolean_t db_option(
	const char	*modif,
	int		option);

#endif	
