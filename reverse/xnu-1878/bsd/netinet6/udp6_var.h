

#ifndef _NETINET6_UDP6_VAR_H_
#define _NETINET6_UDP6_VAR_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
SYSCTL_DECL(_net_inet6_udp6);

extern struct	pr_usrreqs udp6_usrreqs;

void	udp6_ctlinput(int, struct sockaddr *, void *);
int	udp6_input(struct mbuf **, int *, int);
int	udp6_output(struct inpcb *inp, struct mbuf *m,
			struct sockaddr *addr, struct mbuf *control,
			struct proc *p);
#endif 

#endif 
