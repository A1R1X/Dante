

#ifndef	_SYS_SIGNALVAR_H_		
#define	_SYS_SIGNALVAR_H_

#include <sys/appleapiopts.h>

#ifdef BSD_KERNEL_PRIVATE

struct	sigacts {
	user_addr_t	ps_sigact[NSIG];	
	user_addr_t 	ps_trampact[NSIG];	
	sigset_t ps_catchmask[NSIG];	
	sigset_t ps_sigonstack;		
	sigset_t ps_sigintr;		
	sigset_t ps_sigreset;		
	sigset_t ps_signodefer;		
	sigset_t ps_siginfo;		
	sigset_t ps_oldmask;		
	int	ps_flags;		
	struct kern_sigaltstack ps_sigstk;	
	int	ps_sig;			
	int	ps_code;		
	int	ps_addr;		
	sigset_t ps_usertramp;		
	sigset_t ps_64regset;		
};

#define	SAS_OLDMASK	0x01		
#define	SAS_ALTSTACK	0x02		

#define	KERN_SIG_CATCH	(void (*)(int))2
#define	KERN_SIG_HOLD	(void (*)(int))3
#define	KERN_SIG_WAIT	(void (*)(int))4

#define SIGACTION(p, sig)	(p->p_sigacts->ps_sigact[(sig)])

#define SHOULDissignal(p,uthreadp) \
	 (((uthreadp)->uu_siglist)	\
	  & ~((((uthreadp)->uu_sigmask) \
	       | (((p)->p_lflag & P_LTRACED) ? 0 : (p)->p_sigignore)) \
	      & ~sigcantmask))

#define	CHECK_SIGNALS(p, thread, uthreadp)	\
	(!thread_should_halt(thread)	\
	 && (SHOULDissignal(p,uthreadp)))

#define	SA_KILL		0x01		
#define	SA_CORE		0x02		
#define	SA_STOP		0x04		
#define	SA_TTYSTOP	0x08		
#define	SA_IGNORE	0x10		
#define	SA_CONT		0x20		
#define	SA_CANTMASK	0x40		

#ifdef	SIGPROP
int sigprop[NSIG + 1] = {
	0,			
	SA_KILL,		
	SA_KILL,		
	SA_KILL|SA_CORE,	
	SA_KILL|SA_CORE,	
	SA_KILL|SA_CORE,	
	SA_KILL|SA_CORE,	
	SA_KILL|SA_CORE,	
	SA_KILL|SA_CORE,	
	SA_KILL,		
	SA_KILL|SA_CORE,	
	SA_KILL|SA_CORE,	
	SA_KILL|SA_CORE,	
	SA_KILL,		
	SA_KILL,		
	SA_KILL,		
	SA_IGNORE,		
	SA_STOP,		
	SA_STOP|SA_TTYSTOP,	
	SA_IGNORE|SA_CONT,	
	SA_IGNORE,		
	SA_STOP|SA_TTYSTOP,	
	SA_STOP|SA_TTYSTOP,	
	SA_IGNORE,		
	SA_KILL,		
	SA_KILL,		
	SA_KILL,		
	SA_KILL,		
	SA_IGNORE,		
	SA_IGNORE,		
	SA_KILL,		
	SA_KILL,		
};

#define	contsigmask	(sigmask(SIGCONT))
#define	stopsigmask	(sigmask(SIGSTOP) | sigmask(SIGTSTP) | \
			    sigmask(SIGTTIN) | sigmask(SIGTTOU))

#endif 

#define	sigcantmask	(sigmask(SIGKILL) | sigmask(SIGSTOP))

int	coredump(struct proc *p);
void	execsigs(struct proc *p, thread_t thread);
void	gsignal(int pgid, int sig);
int	issignal_locked(struct proc *p);
int	CURSIG(struct proc *p);
int clear_procsiglist(struct proc *p, int bit, int in_signalstart);
int set_procsigmask(struct proc *p, int bit);
void	postsig_locked(int sig);
void	siginit(struct proc *p) __attribute__((section("__TEXT, initcode")));
void	trapsignal(struct proc *p, int sig, unsigned code);
void	pt_setrunnable(struct proc *p);
int	hassigprop(int sig, int prop);

void	sendsig(struct proc *,  user_addr_t  action, int sig,
	int returnmask, uint32_t code);

void	psignal(struct proc *p, int sig);
void	psignal_locked(struct proc *, int);
void	pgsignal(struct pgrp *pgrp, int sig, int checkctty);
void	tty_pgsignal(struct tty * tp, int sig, int checkctty);
void	threadsignal(thread_t sig_actthread, int signum, 
		mach_exception_code_t code);
int	thread_issignal(proc_t p, thread_t th, sigset_t mask);
void	psignal_vfork(struct proc *p, task_t new_task, thread_t thread,
		int signum);
void	psignal_vtalarm(struct proc *);
void	psignal_xcpu(struct proc *);
void	psignal_sigprof(struct proc *);
void	signal_setast(thread_t sig_actthread);
void	pgsigio(pid_t pgid, int signalnum);

void sig_lock_to_exit(struct proc *p);
int sig_try_locked(struct proc *p);

#endif	

#endif	
