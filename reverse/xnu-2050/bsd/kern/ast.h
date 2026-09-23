

#ifndef _KERN_AST_H_
#define _KERN_AST_H_

#include <kern/thread.h>

extern void astbsd_on(void);
extern void act_set_astbsd(thread_t);
extern void bsd_ast(thread_t);

#endif  
