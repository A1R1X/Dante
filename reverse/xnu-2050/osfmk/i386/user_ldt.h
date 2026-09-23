

#ifndef	_I386_USER_LDT_H_
#define	_I386_USER_LDT_H_

#define	LDT_AUTO_ALLOC	0xffffffff

#ifdef KERNEL
#include <i386/seg.h>

struct user_ldt {
	unsigned int start;		
	unsigned int count;		
	struct real_descriptor	ldt[0];	
};
typedef struct user_ldt *	user_ldt_t;

extern user_ldt_t	user_ldt_copy(
			user_ldt_t	uldt);
extern void	user_ldt_free(
			user_ldt_t	uldt);
extern void	user_ldt_set(
			thread_t	thread);
#else 
#include <sys/cdefs.h>

union ldt_entry;

__BEGIN_DECLS
int i386_get_ldt(int, union ldt_entry *, int);
int i386_set_ldt(int, const union ldt_entry *, int);
__END_DECLS
#endif 

#endif	
