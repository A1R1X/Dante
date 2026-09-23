

#ifndef _SYS_TPRINTF_H_
#define	_SYS_TPRINTF_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#ifdef __APPLE_API_UNSTABLE

typedef struct session *tpr_t;

__BEGIN_DECLS
tpr_t	tprintf_open(struct proc *);
void	tprintf_close(tpr_t);
void	tprintf(tpr_t, const char *fmt, ...);
__END_DECLS

#endif 

#endif 
