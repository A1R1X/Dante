

#ifndef _SYS_PROC_H_
#define	_SYS_PROC_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>
#include <sys/select.h>			
#include <sys/queue.h>
#include <sys/lock.h>
#include <sys/param.h>
#include <sys/event.h>
#ifdef KERNEL
#include <sys/kernel_types.h>
#endif
#include <mach/boolean.h>

#if defined(XNU_KERNEL_PRIVATE) || !defined(KERNEL) 

struct session;
struct pgrp;
struct proc;

struct extern_proc {
	union {
		struct {
			struct	proc *__p_forw;	
			struct	proc *__p_back;
		} p_st1;
		struct timeval __p_starttime; 	
	} p_un;
#define p_forw p_un.p_st1.__p_forw
#define p_back p_un.p_st1.__p_back
#define p_starttime p_un.__p_starttime
	struct	vmspace *p_vmspace;	
	struct	sigacts *p_sigacts;	
	int	p_flag;			
	char	p_stat;			
	pid_t	p_pid;			
	pid_t	p_oppid;	 
	int	p_dupfd;	 
	
	caddr_t user_stack;	
	void	*exit_thread;	
	int		p_debugger;		
	boolean_t	sigwait;	
	
	u_int	p_estcpu;	 
	int	p_cpticks;	 
	fixpt_t	p_pctcpu;	 
	void	*p_wchan;	 
	char	*p_wmesg;	 
	u_int	p_swtime;	 
	u_int	p_slptime;	 
	struct	itimerval p_realtimer;	
	struct	timeval p_rtime;	
	u_quad_t p_uticks;		
	u_quad_t p_sticks;		
	u_quad_t p_iticks;		
	int	p_traceflag;		
	struct	vnode *p_tracep;	
	int	p_siglist;		
	struct	vnode *p_textvp;	
	int	p_holdcnt;		
	sigset_t p_sigmask;	
	sigset_t p_sigignore;	
	sigset_t p_sigcatch;	
	u_char	p_priority;	
	u_char	p_usrpri;	
	char	p_nice;		
	char	p_comm[MAXCOMLEN+1];
	struct 	pgrp *p_pgrp;	
	struct	user *p_addr;	
	u_short	p_xstat;	
	u_short	p_acflag;	
	struct	rusage *p_ru;	
};

#define	SIDL	1		
#define	SRUN	2		
#define	SSLEEP	3		
#define	SSTOP	4		
#define	SZOMB	5		

#define	P_ADVLOCK	0x00000001	
#define	P_CONTROLT	0x00000002	
#define	P_LP64		0x00000004	
#define	P_NOCLDSTOP	0x00000008	

#define	P_PPWAIT	0x00000010	
#define	P_PROFIL	0x00000020	
#define	P_SELECT	0x00000040	
#define	P_CONTINUED	0x00000080	

#define	P_SUGID		0x00000100	
#define	P_SYSTEM	0x00000200	
#define	P_TIMEOUT	0x00000400	
#define	P_TRACED	0x00000800	

#define	P_DISABLE_ASLR	0x00001000	
#define	P_WEXIT		0x00002000	
#define	P_EXEC		0x00004000	

#define	P_OWEUPC	0x00008000	

#define	P_AFFINITY	0x00010000	
#define	P_TRANSLATED	0x00020000	
#define	P_CLASSIC	P_TRANSLATED	

#define	P_DELAYIDLESLEEP 0x00040000	
#define	P_CHECKOPENEVT 	0x00080000	

#define	P_DEPENDENCY_CAPABLE	0x00100000	
#define	P_REBOOT	0x00200000	
#define	P_TBE		0x00400000	
#define	P_RESV7		0x00800000	

#define	P_THCWD		0x01000000	
#define	P_RESV9		0x02000000	
#define	P_RESV10 	0x04000000	
#define	P_RESV11	0x08000000	

#define	P_NOSHLIB	0x10000000	
					
#define	P_FORCEQUOTA	0x20000000	
#define	P_NOCLDWAIT	0x40000000	
#define	P_NOREMOTEHANG	0x80000000	

#define	P_INMEM		0		
#define	P_NOSWAP	0		
#define	P_PHYSIO	0		
#define	P_FSTRACE	0		
#define	P_SSTEP		0		

#define P_DIRTY_TRACK                           0x00000001      
#define P_DIRTY_ALLOW_IDLE_EXIT                 0x00000002      
#define P_DIRTY                                 0x00000004      
#define P_DIRTY_SHUTDOWN                        0x00000008      
#define P_DIRTY_TERMINATED                      0x00000010      
#define P_DIRTY_BUSY                            0x00000020      

#define P_DIRTY_CAN_IDLE_EXIT                   (P_DIRTY_TRACK | P_DIRTY_ALLOW_IDLE_EXIT)
#define P_DIRTY_IS_DIRTY                        (P_DIRTY | P_DIRTY_SHUTDOWN)

#endif 

#ifdef KERNEL
__BEGIN_DECLS

extern proc_t kernproc;

extern int proc_is_classic(proc_t p);
proc_t current_proc_EXTERNAL(void);

extern int	msleep(void *chan, lck_mtx_t *mtx, int pri, const char *wmesg, struct timespec * ts );
extern void	wakeup(void *chan);
extern void wakeup_one(caddr_t chan);

extern int proc_selfpid(void);

extern int proc_selfppid(void);

extern void proc_signal(int pid, int signum);

extern int proc_issignal(int pid, sigset_t mask);

extern int proc_isinferior(int pid1, int pid2);

void proc_name(int pid, char * buf, int size);

void proc_selfname(char * buf, int size);

extern proc_t proc_find(int pid);

extern proc_t proc_self(void);

extern int proc_rele(proc_t p);

extern int proc_pid(proc_t);

extern int proc_ppid(proc_t);

extern int proc_noremotehang(proc_t);

extern int proc_forcequota(proc_t);

extern int proc_is64bit(proc_t);

extern int proc_exiting(proc_t);

int proc_suser(proc_t p);

kauth_cred_t proc_ucred(proc_t p);

extern int proc_tbe(proc_t);

pid_t proc_selfpgrpid(void);

pid_t proc_pgrpid(proc_t);

#ifdef KERNEL_PRIVATE

void bsd_set_dependency_capable(task_t task);
extern int IS_64BIT_PROCESS(proc_t);

extern int	tsleep(void *chan, int pri, const char *wmesg, int timo);
extern int	msleep1(void *chan, lck_mtx_t *mtx, int pri, const char *wmesg, u_int64_t timo);

task_t proc_task(proc_t);
extern int proc_pidversion(proc_t);
extern int proc_getcdhash(proc_t, unsigned char *);
#endif 
#ifdef XNU_KERNEL_PRIVATE

extern uint64_t proc_uniqueid(proc_t);
extern uint64_t proc_selfuniqueid(void);
extern void proc_getexecutableuuid(proc_t, unsigned char *, unsigned long);
#endif 

__END_DECLS

#endif	

#ifdef PRIVATE

#ifdef KERNEL
#define SHUTDOWN_SOCKET_LEVEL_DISCONNECT_INTERNAL	0x0
#endif 
#define SHUTDOWN_SOCKET_LEVEL_DISCONNECT_SVC		0x1
#define SHUTDOWN_SOCKET_LEVEL_DISCONNECT_ALL		0x2

#ifndef KERNEL

__BEGIN_DECLS

int pid_suspend(int pid);
int pid_resume(int pid);

__END_DECLS

#endif 
#endif 

#endif	
