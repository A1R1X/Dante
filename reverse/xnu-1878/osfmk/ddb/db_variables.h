

#ifndef	_DDB_DB_VARIABLES_H_
#define	_DDB_DB_VARIABLES_H_

#include <kern/thread.h>
#include <machine/db_machdep.h>		

#define DB_VAR_LEVEL	3	

struct db_var_aux_param {
	char		*modif;			
	short		level;			
	short		hidden_level;		
	short		suffix[DB_VAR_LEVEL];	
	thread_t	thr_act;		
};

typedef struct db_var_aux_param	*db_var_aux_param_t;
	

struct db_variable {
	const char *name;	
	db_expr_t *valuep;	
				
	int	(*fcn)(struct db_variable *,db_expr_t *,int,db_var_aux_param_t);
	short	min_level;	
	short	max_level;	
	short	low;		
	short	high;		
	boolean_t hidden_level;	
	short	hidden_low;	
	short	hidden_high;	
	int	*hidden_levelp;	
	boolean_t precious;	
#define DB_VAR_GET	0
#define DB_VAR_SET	1
#define DB_VAR_SHOW	2
};

typedef struct db_variable	*db_variable_t;

#define	DB_VAR_NULL	(db_variable_t)0

#define	FCN_NULL	((int (*)(struct db_variable *,			\
				  db_expr_t *,				\
				  int,					\
				  db_var_aux_param_t)) 0)

#define DB_VAR_LEVEL	3	
#define DB_MACRO_LEVEL	5	
#define DB_MACRO_NARGS	10	

#define db_read_variable(vp, valuep)	\
	db_read_write_variable(vp, valuep, DB_VAR_GET, 0)
#define db_write_variable(vp, valuep)	\
	db_read_write_variable(vp, valuep, DB_VAR_SET, 0)

extern struct db_variable	db_vars[];	
extern struct db_variable	*db_evars;
extern struct db_variable	db_regs[];	
extern struct db_variable	*db_eregs;

#if defined(ALTERNATE_REGISTER_DEFS)

extern struct db_variable	db_altregs[];	
extern struct db_variable	*db_ealtregs;

#endif 

int db_get_variable(db_expr_t *valuep);

void db_read_write_variable(
	struct db_variable	*vp,
	db_expr_t		*valuep,
	int 			rw_flag,
	db_var_aux_param_t	ap);

void db_set_cmd(void);

void db_show_one_variable(void);

void db_show_variable(db_expr_t, boolean_t, db_expr_t, char *);

db_variable_t db_find_reg_name(char	*s);

#endif	
