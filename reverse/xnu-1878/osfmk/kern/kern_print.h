

#ifndef	KERN_PRINT_H_
#define	KERN_PRINT_H_

#include <ddb/db_expr.h>

extern void db_show_all_slocks(void);

extern void db_show_one_zone(db_expr_t, boolean_t, db_expr_t, char *);

extern void db_show_all_zones(db_expr_t, boolean_t, db_expr_t, char *);

#endif	
