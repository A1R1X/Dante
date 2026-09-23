

#ifndef _SYS_SEM_H_
#define _SYS_SEM_H_

#include <sys/cdefs.h>
#include <sys/_types.h>

#include <sys/ipc.h>

#ifndef _PID_T
typedef __darwin_pid_t	pid_t;
#define _PID_T
#endif

#ifndef	_TIME_T
#define	_TIME_T
typedef	__darwin_time_t	time_t;
#endif

#ifndef _SIZE_T
#define _SIZE_T
typedef __darwin_size_t	size_t;
#endif

#if __DARWIN_UNIX03 || defined(KERNEL)
#pragma pack(4)

#if (defined(_POSIX_C_SOURCE) && !defined(_DARWIN_C_SOURCE))
struct semid_ds
#else
#define	semid_ds	__semid_ds_new
struct __semid_ds_new
#endif
{
	struct __ipc_perm_new sem_perm;	
	__int32_t	sem_base;	
	unsigned short	sem_nsems;	
	time_t		sem_otime;	
	__int32_t	sem_pad1;	
	time_t		sem_ctime;	
    					
    					
	__int32_t	sem_pad2;	
	__int32_t	sem_pad3[4];	
};
#pragma pack()
#else	
#define	semid_ds	__semid_ds_old
#endif	

#if !__DARWIN_UNIX03
struct __semid_ds_old {
	struct __ipc_perm_old sem_perm;	
	__int32_t	sem_base;	
	unsigned short	sem_nsems;	
	time_t		sem_otime;	
	__int32_t	sem_pad1;	
	time_t		sem_ctime;	
    					
    					
	__int32_t	sem_pad2;	
	__int32_t	sem_pad3[4];	
};
#endif	

#define GETNCNT	3	
#define GETPID	4	
#define GETVAL	5	
#define GETALL	6	
#define GETZCNT	7	
#define SETVAL	8	
#define SETALL	9	

struct sem {
	unsigned short	semval;		
	pid_t		sempid;		
	unsigned short	semncnt;	
	unsigned short	semzcnt;	
};

struct sembuf {
	unsigned short	sem_num;	
	short		sem_op;		
	short		sem_flg;	
};

#define SEM_UNDO	010000		

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#define MAX_SOPS	5	

union semun {
	int		val;		
	struct semid_ds	*buf;		
	unsigned short	*array;		
};
typedef union semun semun_t;

#define SEM_A		0200	
#define SEM_R		0400	

#endif	

#ifndef KERNEL

__BEGIN_DECLS
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
int	semsys(int, ...);
#endif 
int	semctl(int, int, int, ...) __DARWIN_ALIAS(semctl);
int	semget(key_t, int, int);
int	semop(int, struct sembuf *, size_t);
__END_DECLS

#endif 

#endif 
