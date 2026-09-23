

 

#include <sys/aio.h>

#ifndef _SYS_AIO_KERN_H_
#define	_SYS_AIO_KERN_H_

#ifdef KERNEL

struct aio_workq_entry
{
	TAILQ_ENTRY( aio_workq_entry )	aio_workq_link; 
	TAILQ_ENTRY( aio_workq_entry )  aio_proc_link;  

	
	void		*group_tag;	

	
	struct proc	*procp;		
	user_addr_t	uaiocbp;  	
	struct user_aiocb	aiocb;	
	vm_map_t	aio_map;	

	
	int		aio_refcount;
	user_ssize_t	returnval;		
	int		errorval;	
	int		flags;		
};
typedef struct aio_workq_entry aio_workq_entry;

#define	AIO_READ		0x00000001	
#define	AIO_WRITE		0x00000002	
#define	AIO_FSYNC		0x00000004	
#define	AIO_DSYNC		0x00000008	
#define	AIO_LIO			0x00000010	
#define	AIO_DO_FREE		0x00000800	
						
#define	AIO_DISABLE		0x00002000	
						
#define	AIO_CLOSE_WAIT		0x00004000	
						
						
#define AIO_EXIT_WAIT		0x00008000	
						
						

#define AIO_LIO_NOTIFY		0x00010000	

__private_extern__ void		
_aio_close(struct proc *p, int fd);

__private_extern__ void		
_aio_exit(struct proc *p);

__private_extern__ void		
_aio_exec(struct proc *p);

__private_extern__ void		
_aio_create_worker_threads(int num);

__private_extern__ void		
aio_init(void) __attribute__((section("__TEXT, initcode")));

task_t						
get_aiotask(void);

#endif 

#endif 
