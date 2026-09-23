

 
#ifndef _SYS_WAIT_H_
#define	_SYS_WAIT_H_

#include <sys/cdefs.h>
#include <sys/_types.h>

typedef enum {
	P_ALL,
	P_PID,
	P_PGID
} idtype_t;

#ifndef _PID_T
typedef __darwin_pid_t	pid_t;
#define _PID_T
#endif

#ifndef _ID_T
typedef __darwin_id_t	id_t;
#define _ID_T
#endif

#include <sys/signal.h>		
#include <sys/resource.h>	

#define WNOHANG		0x00000001  
#define WUNTRACED	0x00000002  

#if defined(_POSIX_C_SOURCE) && !defined(_DARWIN_C_SOURCE)
#define	_W_INT(i)	(i)
#else
#define	_W_INT(w)	(*(int *)&(w))	
#define	WCOREFLAG	0200
#endif 

#define	_WSTATUS(x)	(_W_INT(x) & 0177)
#define	_WSTOPPED	0177		

#if __DARWIN_UNIX03
#define WEXITSTATUS(x)	((_W_INT(x) >> 8) & 0x000000ff)
#else 
#define WEXITSTATUS(x)	(_W_INT(x) >> 8)
#endif 

#define WSTOPSIG(x)	(_W_INT(x) >> 8)
#define WIFCONTINUED(x) (_WSTATUS(x) == _WSTOPPED && WSTOPSIG(x) == 0x13)
#define WIFSTOPPED(x)	(_WSTATUS(x) == _WSTOPPED && WSTOPSIG(x) != 0x13)
#define WIFEXITED(x)	(_WSTATUS(x) == 0)
#define WIFSIGNALED(x)	(_WSTATUS(x) != _WSTOPPED && _WSTATUS(x) != 0)
#define WTERMSIG(x)	(_WSTATUS(x))
#if (!defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE))
#define WCOREDUMP(x)	(_W_INT(x) & WCOREFLAG)

#define	W_EXITCODE(ret, sig)	((ret) << 8 | (sig))
#define	W_STOPCODE(sig)		((sig) << 8 | _WSTOPPED)
#endif 

#define	WEXITED		0x00000004  
#if __DARWIN_UNIX03

#define	WSTOPPED	0x00000008  
#endif
#define	WCONTINUED	0x00000010  
#define	WNOWAIT		0x00000020  

#if (!defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE))

#define	WAIT_ANY	(-1)	
#define	WAIT_MYPGRP	0	

#include <machine/endian.h>

union wait {
	int	w_status;		
	

	struct {
#if __DARWIN_BYTE_ORDER == __DARWIN_LITTLE_ENDIAN 
		unsigned int	w_Termsig:7,	
				w_Coredump:1,	
				w_Retcode:8,	
				w_Filler:16;	
#endif
#if __DARWIN_BYTE_ORDER == __DARWIN_BIG_ENDIAN 
		unsigned int	w_Filler:16,	
				w_Retcode:8,	
				w_Coredump:1,	
				w_Termsig:7;	
#endif
	} w_T;
	

	struct {
#if __DARWIN_BYTE_ORDER == __DARWIN_LITTLE_ENDIAN 
		unsigned int	w_Stopval:8,	
				w_Stopsig:8,	
				w_Filler:16;	
#endif
#if __DARWIN_BYTE_ORDER == __DARWIN_BIG_ENDIAN 
		unsigned int	w_Filler:16,	
				w_Stopsig:8,	
				w_Stopval:8;	
#endif
	} w_S;
};
#define	w_termsig	w_T.w_Termsig
#define w_coredump	w_T.w_Coredump
#define w_retcode	w_T.w_Retcode
#define w_stopval	w_S.w_Stopval
#define w_stopsig	w_S.w_Stopsig

#endif 

#if !(__DARWIN_UNIX03 - 0)

#define	WSTOPPED	_WSTOPPED
#endif 

#ifndef KERNEL
__BEGIN_DECLS
pid_t	wait(int *) __DARWIN_ALIAS_C(wait);
pid_t	waitpid(pid_t, int *, int) __DARWIN_ALIAS_C(waitpid);
#ifndef _ANSI_SOURCE
int	waitid(idtype_t, id_t, siginfo_t *, int) __DARWIN_ALIAS_C(waitid);
#endif 
#if  (!defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE))
pid_t	wait3(int *, int, struct rusage *);
pid_t	wait4(pid_t, int *, int, struct rusage *);
#endif 
__END_DECLS
#endif
#endif 
