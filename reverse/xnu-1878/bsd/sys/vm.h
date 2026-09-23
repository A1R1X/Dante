

#ifndef _SYS_VM_H
#define _SYS_VM_H

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#ifdef BSD_KERNEL_PRIVATE

#if	defined(KERNEL) && !defined(MACH_USER_API)	
#include <sys/vmmeter.h>
#include <sys/queue.h>
#include <mach/vm_param.h>
#endif

struct vmspace {
	int	vm_refcnt;	
	caddr_t	vm_shm;		

#define vm_startcopy vm_rssize
	segsz_t vm_rssize; 	
	segsz_t vm_swrss;	
	segsz_t vm_tsize;	
	segsz_t vm_dsize;	
	segsz_t vm_ssize;	
	caddr_t	vm_taddr;	
	caddr_t	vm_daddr;	
	caddr_t vm_maxsaddr;	
};

#ifdef KERNEL

struct user32_vmspace {
	int     	vm_refcnt;      
	uint32_t	vm_shm;			
	segsz_t 	vm_rssize;		
	segsz_t 	vm_swrss;		
	segsz_t 	vm_tsize;		
	segsz_t		vm_dsize;		
	segsz_t 	vm_ssize;		
	uint32_t	vm_taddr;       
	uint32_t	vm_daddr;       
	uint32_t vm_maxsaddr; 	
};
struct user_vmspace {
	int     	vm_refcnt;      
	user_addr_t	vm_shm __attribute((aligned(8)));			
	segsz_t 	vm_rssize;		
	segsz_t 	vm_swrss;		
	segsz_t 	vm_tsize;		
	segsz_t		vm_dsize;		
	segsz_t 	vm_ssize;		
	user_addr_t	vm_taddr __attribute((aligned(8)));       
	user_addr_t	vm_daddr;       
	user_addr_t vm_maxsaddr; 	
};

#endif 

#include <kern/thread.h>

#else 

struct vmspace {
	int32_t	dummy;
	caddr_t	dummy2;
	int32_t	dummy3[5];
	caddr_t	dummy4[3];
};

#endif 

#ifdef KERNEL

__BEGIN_DECLS
struct proc *current_proc(void);
__END_DECLS

#endif 

#endif 
