

#ifndef _SYS_SHM_INTERNALH_
#define _SYS_SHM_INTERNALH_

#include <sys/shm.h>
#include <sys/cdefs.h>

#include <machine/types.h>

#pragma pack(4)

struct user_shmid_ds {
	struct ipc_perm shm_perm;	
	user_size_t	shm_segsz;	
	pid_t		shm_lpid;	
	pid_t		shm_cpid;	
	short		shm_nattch;	
	user_time_t	shm_atime;	
	user_time_t	shm_dtime;	
	user_time_t	shm_ctime;	
	user_addr_t	shm_internal;	
};

struct user32_shmid_ds {
	struct ipc_perm shm_perm;	
	uint32_t	shm_segsz;	
	pid_t		shm_lpid;	
	pid_t		shm_cpid;	
	short		shm_nattch;	
	uint32_t		shm_atime;	
	uint32_t		shm_dtime;	
	uint32_t		shm_ctime;	
	user32_addr_t	shm_internal;	
};

#pragma pack()

struct shminfo {
	int64_t	shmmax;		
	int64_t	shmmin;		
	int64_t	shmmni;		
	int64_t	shmseg;		
	int64_t	shmall;		
};

#ifdef KERNEL

struct label;

struct shmid_kernel {
	struct user_shmid_ds u;
	struct label *label;	
};

extern struct shminfo shminfo;
extern struct shmid_kernel *shmsegs;

struct proc;

__BEGIN_DECLS

void	shmexit(struct proc *);
int	shmfork(struct proc *, struct proc *);
__private_extern__ void	shmexec(struct proc *);

__END_DECLS

#endif 

#endif 
