

#ifndef _SYS_SYSENT_H_
#define	_SYS_SYSENT_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#ifdef KERNEL_PRIVATE
#ifdef __APPLE_API_PRIVATE

typedef	int32_t	sy_call_t(struct proc *, void *, int *);
typedef	void	sy_munge_t(const void *, void *);

struct sysent {		
	int16_t		sy_narg;	
	int8_t		sy_resv;	
	int8_t		sy_flags;	
	sy_call_t	*sy_call;	
	sy_munge_t	*sy_arg_munge32; 
	sy_munge_t	*sy_arg_munge64; 
	int32_t		sy_return_type; 
	uint16_t	sy_arg_bytes;	

};

#ifndef __INIT_SYSENT_C__
extern struct sysent sysent[];
#endif	

extern int nsysent;
#define NUM_SYSENT	439	

#define FUNNEL_MASK	0x07f
#define	UNSAFE_64BIT	0x080

#define _SYSCALL_CANCEL_NONE	0		
#define _SYSCALL_CANCEL_PRE		1		
#define _SYSCALL_CANCEL_POST	2		

#define _SYSCALL_RET_NONE		0
#define _SYSCALL_RET_INT_T		1	
#define _SYSCALL_RET_UINT_T		2	
#define _SYSCALL_RET_OFF_T		3	
#define _SYSCALL_RET_ADDR_T		4	
#define _SYSCALL_RET_SIZE_T		5	
#define _SYSCALL_RET_SSIZE_T	6	
#define _SYSCALL_RET_UINT64_T	7

#endif 
#endif 

#endif 
