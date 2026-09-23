

#ifndef _SYS_PRIV_H_
#define	_SYS_PRIV_H_

#define	PRIV_ADJTIME		1000	

#define	PRIV_VM_PRESSURE	6000	
#define	PRIV_VM_JETSAM	   	6001	

#define	PRIV_NET_PRIVILEGED_TRAFFIC_CLASS	10000	 

#define	PRIV_NETINET_RESERVEDPORT	11000	

#ifdef KERNEL

#include <sys/kauth.h>
int	priv_check_cred(kauth_cred_t cred, int priv, int flags);
#endif

#endif 
