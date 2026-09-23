

#ifndef _SYS_SHM_H_
#define _SYS_SHM_H_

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

typedef unsigned short	shmatt_t;

#define SHM_RDONLY	010000	
#define SHM_RND		020000	

#define SHMLBA      4096	

#define SHM_R       (IPC_R)
#define SHM_W       (IPC_W)

#pragma pack(4)

#if __DARWIN_UNIX03 || defined(KERNEL)

#if (defined(_POSIX_C_SOURCE) && !defined(_DARWIN_C_SOURCE))
struct shmid_ds
#else
#define	shmid_ds	__shmid_ds_new
struct __shmid_ds_new
#endif
{
	struct __ipc_perm_new shm_perm;	
	size_t		shm_segsz;	
	pid_t		shm_lpid;	
	pid_t		shm_cpid;	
	shmatt_t	shm_nattch;	
	time_t		shm_atime;	
	time_t		shm_dtime;	
	time_t		shm_ctime;	
	void		*shm_internal;	
};
#else	
#define	shmid_ds	__shmid_ds_old
#endif	

#if !__DARWIN_UNIX03
struct __shmid_ds_old {
	struct __ipc_perm_old shm_perm;	
	size_t		shm_segsz;	
	pid_t		shm_lpid;	
	pid_t		shm_cpid;	
	shmatt_t	shm_nattch;	
	time_t		shm_atime;	
	time_t		shm_dtime;	
	time_t		shm_ctime;	
	void		*shm_internal;	
};
#endif	

#pragma pack()

#ifndef KERNEL

__BEGIN_DECLS
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
int	shmsys(int, ...);
#endif 
void	*shmat (int, const void *, int);
int	shmctl(int, int, struct shmid_ds *) __DARWIN_ALIAS(shmctl);
int	shmdt(const void *);
int	shmget(key_t, size_t, int);
__END_DECLS

#endif 

#endif 
