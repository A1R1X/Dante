

#ifndef	_SYS_USER_H_
#define	_SYS_USER_H_

#include <sys/appleapiopts.h>
#ifndef KERNEL

#include <errno.h>
#include <sys/time.h>
#include <sys/resource.h>
#include <sys/ucred.h>
#include <sys/uio.h>
#endif
#ifdef XNU_KERNEL_PRIVATE
#include <sys/resourcevar.h>
#include <sys/signalvar.h>
#endif
#include <sys/vm.h>		
#include <sys/sysctl.h>

#ifdef KERNEL
#ifdef BSD_KERNEL_PRIVATE
#include <sys/pthread_internal.h> 
#endif  
#ifdef __APPLE_API_PRIVATE
#include <sys/eventvar.h>

#if !defined(__LP64__) || defined(XNU_KERNEL_PRIVATE)

struct vfs_context {
	thread_t	vc_thread;		
	kauth_cred_t	vc_ucred;		
};

#endif 

#ifdef BSD_KERNEL_PRIVATE

#define uu_ucred	uu_context.vc_ucred

struct label;		

#define MAXTHREADNAMESIZE 64

 
struct uthread {
	
	u_int64_t uu_arg[8]; 
	int	*uu_ap;			
    int uu_rval[2];

	
	int	uu_exception;
	mach_exception_code_t uu_code;	
	mach_exception_subcode_t uu_subcode;
	char uu_cursig;			
	
	struct _select {
			u_int32_t	*ibits, *obits; 
			uint	nbytes;	
			u_int64_t abstime;
			int poll;
			int error;
			int count;
			int _reserved1;	
			char * wql;
	} uu_select;			
	
	union {
		struct _kqueue_scan {
			kevent_callback_t call; 
			kqueue_continue_t cont; 
			uint64_t deadline;	
			void *data;		
		} ss_kqueue_scan;		
		struct _kevent {
			struct _kqueue_scan scan;
			struct fileproc *fp;	 
			int fd;			 
			int32_t *retval;	 
			user_addr_t eventlist;	 
			size_t eventsize;	
			int eventcount;	 	
			int eventout;		 
		} ss_kevent;			 
	} uu_kevent;
	struct _kauth {
		user_addr_t message;	
	} uu_kauth;
  
    int (*uu_continuation)(int);
    int uu_pri;
    int uu_timo;
	caddr_t uu_wchan;			
	const char *uu_wmesg;			
	int uu_flag;
	struct proc * uu_proc;
	thread_t uu_thread;
	void * uu_userstate;
	wait_queue_set_t uu_wqset;			
	size_t uu_allocsize;				
	sigset_t uu_siglist;				
	sigset_t  uu_sigwait;				
	sigset_t  uu_sigmask;				
	sigset_t  uu_oldmask;				
	struct vfs_context uu_context;			
	sigset_t  uu_vforkmask;				

	TAILQ_ENTRY(uthread) uu_list;		

	struct kaudit_record 	*uu_ar;			
	struct task*	uu_aio_task;			
    
	u_int32_t	uu_network_lock_held;		
	lck_mtx_t	*uu_mtx;

	TAILQ_ENTRY(uthread) uu_throttlelist;	
	int		uu_on_throttlelist;
	int		uu_lowpri_window;
	boolean_t	uu_throttle_bc;
	void	*	uu_throttle_info; 	

	struct kern_sigaltstack uu_sigstk;
        int		uu_defer_reclaims;
        vnode_t		uu_vreclaims;
	int		uu_notrigger;		
	vnode_t		uu_cdir;		
	int		uu_dupfd;		

#ifdef JOE_DEBUG
        int		uu_iocount;
        int		uu_vpindex;
        void 	*	uu_vps[32];
        void    *       uu_pcs[32][10];
#endif
#if CONFIG_DTRACE
	siginfo_t	t_dtrace_siginfo;
	uint32_t	t_dtrace_errno; 
        uint8_t         t_dtrace_stop;  
        uint8_t         t_dtrace_sig;   
        uint64_t        t_dtrace_resumepid; 
			     
        union __tdu {
                struct __tds {
                        uint8_t _t_dtrace_on;   
                        uint8_t _t_dtrace_step; 
                        uint8_t _t_dtrace_ret;  
                        uint8_t _t_dtrace_ast;  
#if __sol64 || defined(__APPLE__)
                        uint8_t _t_dtrace_reg;  
#endif
                } _tds;
                u_int32_t _t_dtrace_ft;           
        } _tdu;
#define t_dtrace_ft     _tdu._t_dtrace_ft
#define t_dtrace_on     _tdu._tds._t_dtrace_on
#define t_dtrace_step   _tdu._tds._t_dtrace_step
#define t_dtrace_ret    _tdu._tds._t_dtrace_ret
#define t_dtrace_ast    _tdu._tds._t_dtrace_ast
#if __sol64 || defined(__APPLE__)
#define t_dtrace_reg    _tdu._tds._t_dtrace_reg
#endif

        user_addr_t	t_dtrace_pc;    
        user_addr_t	t_dtrace_npc;   
        user_addr_t	t_dtrace_scrpc; 
        user_addr_t	t_dtrace_astpc; 

	struct dtrace_ptss_page_entry*	t_dtrace_scratch; 

#if __sol64 || defined(__APPLE__)
        uint64_t        t_dtrace_regv;  
#endif
	void *		t_dtrace_syscall_args;
#endif 
	void *		uu_threadlist;
	char *		pth_name;
	struct ksyn_waitq_element  uu_kwe;		
	struct label *	uu_label;	
};

typedef struct uthread * uthread_t;

#define	UT_SAS_OLDMASK	0x00000001	
#define	UT_NO_SIGMASK	0x00000002	
#define UT_NOTCANCELPT	0x00000004             
#define UT_CANCEL	0x00000008             
#define UT_CANCELED	0x00000010            
#define UT_CANCELDISABLE 0x00000020            
#define	UT_ALTSTACK	0x00000040	
#define UT_THROTTLE_IO	0x00000080	
#define UT_PASSIVE_IO	0x00000100	
#define UT_PROCEXIT	0x00000200	
#define UT_RAGE_VNODES	0x00000400		

#define UT_BACKGROUND_TRAFFIC_MGT	0x00001000 

#define	UT_VFORK	0x02000000	
#define	UT_SETUID	0x04000000	
#define UT_WASSETUID	0x08000000	

#endif 

#endif 

#endif	

 
struct	user {
  
};

#endif	
