

#ifndef	_SYS_RESOURCEVAR_H_
#define	_SYS_RESOURCEVAR_H_

#include <sys/appleapiopts.h>

struct pstats {
#define	pstat_startzero	p_ru
	struct	rusage p_ru;		
	struct	rusage p_cru;		

	struct uprof {			
		struct uprof *pr_next;  
		caddr_t	pr_base;	
		u_int32_t	pr_size;	
		u_int32_t	pr_off;		
		u_int32_t	pr_scale;	
		u_int32_t	pr_addr;	
		u_int32_t	pr_ticks;	
	} p_prof;
#define	pstat_endzero	p_start

	struct  timeval p_start;	
#ifdef KERNEL
	struct user_uprof {			    
		struct user_uprof *pr_next;  
		user_addr_t	    pr_base;	
		user_size_t	    pr_size;	
		user_ulong_t	pr_off;		
		user_ulong_t	pr_scale;	
		user_ulong_t	pr_addr;	
		user_ulong_t	pr_ticks;	
	} user_p_prof;
#endif 
};

struct plimit {
	struct	rlimit pl_rlimit[RLIM_NLIMITS];
	int	pl_refcnt;		
};

#ifdef KERNEL

#define	ADDUPROF(p)							\
    addupc_task(p,							\
                (proc_is64bit((p)) ? (p)->p_stats->user_p_prof.pr_addr \
                                   : CAST_USER_ADDR_T((p)->p_stats->p_prof.pr_addr)), \
                (proc_is64bit((p)) ? (p)->p_stats->user_p_prof.pr_ticks \
                                   : (p)->p_stats->p_prof.pr_ticks))

void	 addupc_intr(struct proc *p, uint32_t pc, u_int ticks);
void	 addupc_task(struct proc *p, user_addr_t pc, u_int ticks);
void	 calcru(struct proc *p, struct timeval *up, struct timeval *sp,
	    struct timeval *ip);
void	 ruadd(struct rusage *ru, struct rusage *ru2);
void proc_limitget(proc_t p, int whichi, struct rlimit * limp);
void proc_limitdrop(proc_t p, int exiting);
void proc_limitfork(proc_t parent, proc_t child);
int proc_limitreplace(proc_t p);
void proc_limitblock(proc_t);
void proc_limitunblock(proc_t);
#endif 

#endif	
