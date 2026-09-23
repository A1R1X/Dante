

#ifndef _SYS_SEM__INTERNALH_
#define _SYS_SEM__INTERNALH_

#include <sys/sem.h>
#include <sys/cdefs.h>

#if __DARWIN_ALIGN_NATURAL
#pragma options align=natural
#endif

struct user_semid_ds {
	struct ipc_perm sem_perm;	
	struct sem	*sem_base;	
	unsigned short	sem_nsems;	
	user_time_t	sem_otime;	
	__int32_t	sem_pad1;	
	user_time_t	sem_ctime;	
    					
    					
	__int32_t	sem_pad2;	
	__int32_t	sem_pad3[4];	
};

#pragma pack(4)
struct user64_semid_ds {
	struct ipc_perm sem_perm;	
	int32_t	sem_base;	
	unsigned short	sem_nsems;	
	user64_time_t	sem_otime;	
	int32_t	sem_pad1;	
	user64_time_t	sem_ctime;	
    					
    					
	int32_t	sem_pad2;	
	int32_t	sem_pad3[4];	
};

struct user32_semid_ds {
	struct ipc_perm sem_perm;	
	int32_t	sem_base;	
	unsigned short	sem_nsems;	
	user32_time_t	sem_otime;	
	int32_t	sem_pad1;	
	user32_time_t	sem_ctime;	
    					
    					
	int32_t	sem_pad2;	
	int32_t	sem_pad3[4];	
};
#pragma pack()

union user_semun {
	user_addr_t	buf;		
	user_addr_t	array;		
};
typedef union user_semun user_semun_t;

#if __DARWIN_ALIGN_NATURAL
#pragma options align=reset
#endif

#define SEMVMX	32767		
#define SEMAEM	16384		

#ifndef SEMMNS			
#define SEMMNS	(1048576/sizeof(struct sem))
#endif				
#ifndef SEMMNI			
#define SEMMNI	SEMMNS		
#endif
#ifndef SEMUME
#define SEMUME	10		
#endif
#ifndef SEMMNU			
#define SEMMNU	SEMMNS		
#endif				

#ifndef SEMMAP
#define SEMMAP	30		
#endif
#ifndef SEMMSL
#define SEMMSL	SEMMNS		
#endif
#ifndef SEMOPM
#define SEMOPM	100		
#endif

struct sem_undo {
	int 	un_next_idx;	
	struct	proc *un_proc;		
	short	un_cnt;			
	struct undo {
		short	une_adjval;	
		short	une_num;	
		int	une_id;		
		struct undo *une_next;	
	} *un_ent;			
};

struct seminfo {
	int	semmap,		
		semmni,		
		semmns,		
		semmnu,		
		semmsl,		
		semopm,		
		semume,		
		semusz,		
		semvmx,		
		semaem;		
};
extern struct seminfo	seminfo;

struct semid_kernel {
	struct	user_semid_ds u;
	struct	label *label;	
};

#define	SEM_ALLOC	01000	
#define	SEM_DEST	02000	

#define SEMMNI_INC	8	
#define SEMMNS_INC	64	
#define SEMMNU_INC	32	

#define SEMUSZ		sizeof(struct sem_undo)

extern struct semid_kernel	*sema;		
extern struct sem		*sem_pool;	

extern struct sem_undo	*semu;		

#define SEMU(ix)        (&semu[ix])

void	semexit(struct proc *p);

#endif 
