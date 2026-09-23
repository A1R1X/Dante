

#ifndef _SYS_ACCT_H_
#define _SYS_ACCT_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

typedef u_int16_t comp_t;

struct acct {
	char	  ac_comm[10];	
	comp_t	  ac_utime;	
	comp_t	  ac_stime;	
	comp_t	  ac_etime;	
	u_int32_t ac_btime;	
	uid_t	  ac_uid;	
	gid_t	  ac_gid;	
	u_int16_t ac_mem;	
	comp_t	  ac_io;	
	dev_t	  ac_tty;	

#define	AFORK	0x01		
#define	ASU	0x02		
#define	ACOMPAT	0x04		
#define	ACORE	0x08		
#define	AXSIG	0x10		
	u_int8_t  ac_flag;	
};

#define	AHZ	64

#ifdef KERNEL
#ifdef __APPLE_API_PRIVATE
extern struct vnode	*acctp;

__BEGIN_DECLS
int	acct_process(struct proc *p);
__END_DECLS

#endif 
#endif 

#endif 
