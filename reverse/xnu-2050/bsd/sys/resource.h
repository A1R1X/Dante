

#ifndef _SYS_RESOURCE_H_
#define	_SYS_RESOURCE_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>
#include <sys/_types.h>

#ifndef KERNEL 
#include <Availability.h>
#endif

#define __need_struct_timeval
#ifdef KERNEL
#define __need_struct_user32_timeval
#define __need_struct_user64_timeval
#endif
#include <sys/_structs.h>

#ifndef _ID_T
#define _ID_T
typedef __darwin_id_t	id_t;		
#endif

typedef __uint64_t	rlim_t;

#define	PRIO_PROCESS	0		
#define	PRIO_PGRP	1		
#define	PRIO_USER	2		

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	PRIO_DARWIN_THREAD	3		
#define	PRIO_DARWIN_PROCESS	4		

#define	PRIO_MIN	-20
#define	PRIO_MAX	20

#define PRIO_DARWIN_BG 0x1000

#define PRIO_DARWIN_NONUI 0x1001

#endif	

#define	RUSAGE_SELF	0		
#define	RUSAGE_CHILDREN	-1		

struct	rusage {
	struct timeval ru_utime;	
	struct timeval ru_stime;	
#if defined(_POSIX_C_SOURCE) && !defined(_DARWIN_C_SOURCE)
	long	ru_opaque[14];		
#else	
	

	long	ru_maxrss;		
#define	ru_first	ru_ixrss	
	long	ru_ixrss;		
	long	ru_idrss;		
	long	ru_isrss;		
	long	ru_minflt;		
	long	ru_majflt;		
	long	ru_nswap;		
	long	ru_inblock;		
	long	ru_oublock;		
	long	ru_msgsnd;		
	long	ru_msgrcv;		
	long	ru_nsignals;		
	long	ru_nvcsw;		
	long	ru_nivcsw;		
#define	ru_last		ru_nivcsw	
#endif	
};

#ifdef KERNEL

struct	user64_rusage {
	struct user64_timeval ru_utime;	
	struct user64_timeval ru_stime;	
	user64_long_t	ru_maxrss;		
	user64_long_t	ru_ixrss;		
	user64_long_t	ru_idrss;		
	user64_long_t	ru_isrss;		
	user64_long_t	ru_minflt;		
	user64_long_t	ru_majflt;		
	user64_long_t	ru_nswap;		
	user64_long_t	ru_inblock;		
	user64_long_t	ru_oublock;		
	user64_long_t	ru_msgsnd;		
	user64_long_t	ru_msgrcv;		
	user64_long_t	ru_nsignals;	
	user64_long_t	ru_nvcsw;		
	user64_long_t	ru_nivcsw;		
};

struct	user32_rusage {
	struct user32_timeval ru_utime;	
	struct user32_timeval ru_stime;	
	user32_long_t	ru_maxrss;		
	user32_long_t	ru_ixrss;		
	user32_long_t	ru_idrss;		
	user32_long_t	ru_isrss;		
	user32_long_t	ru_minflt;		
	user32_long_t	ru_majflt;		
	user32_long_t	ru_nswap;		
	user32_long_t	ru_inblock;		
	user32_long_t	ru_oublock;		
	user32_long_t	ru_msgsnd;		
	user32_long_t	ru_msgrcv;		
	user32_long_t	ru_nsignals;	
	user32_long_t	ru_nvcsw;		
	user32_long_t	ru_nivcsw;		
};

#endif 

#define	RLIM_INFINITY	(((__uint64_t)1 << 63) - 1)	
#define	RLIM_SAVED_MAX	RLIM_INFINITY	
#define	RLIM_SAVED_CUR	RLIM_INFINITY	

#define	RLIMIT_CPU	0		
#define	RLIMIT_FSIZE	1		
#define	RLIMIT_DATA	2		
#define	RLIMIT_STACK	3		
#define	RLIMIT_CORE	4		
#define	RLIMIT_AS	5		
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	RLIMIT_RSS	RLIMIT_AS	
#define	RLIMIT_MEMLOCK	6		
#define	RLIMIT_NPROC	7		
#endif	
#define	RLIMIT_NOFILE	8		
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	RLIM_NLIMITS	9		
#endif	
#define _RLIMIT_POSIX_FLAG	0x1000	

struct rlimit {
	rlim_t	rlim_cur;		
	rlim_t	rlim_max;		
};

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#define IOPOL_TYPE_DISK	0

#define IOPOL_SCOPE_PROCESS   0
#define IOPOL_SCOPE_THREAD    1

#define IOPOL_DEFAULT	0
#define IOPOL_NORMAL	1
#define IOPOL_PASSIVE	2
#define IOPOL_THROTTLE	3
#define IOPOL_UTILITY	4

#ifdef PRIVATE

#define	IOPOL_CMD_GET		0x00000001	
#define	IOPOL_CMD_SET		0x00000002	

struct _iopol_param_t {
	int iop_scope;	
	int iop_iotype;
	int iop_policy;
};

#endif	
#endif 

#ifndef KERNEL

__BEGIN_DECLS
int	getpriority(int, id_t);
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
int	getiopolicy_np(int, int) __OSX_AVAILABLE_STARTING(__MAC_10_5, __IPHONE_2_0);
#endif 
int	getrlimit(int, struct rlimit *) __DARWIN_ALIAS(getrlimit);
int	getrusage(int, struct rusage *);
int	setpriority(int, id_t, int);
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
int	setiopolicy_np(int, int, int) __OSX_AVAILABLE_STARTING(__MAC_10_5, __IPHONE_2_0);
#endif 
int	setrlimit(int, const struct rlimit *) __DARWIN_ALIAS(setrlimit);
__END_DECLS

#endif	
#endif	
