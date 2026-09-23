

#ifndef _NETINET_TCP6_VAR_H_
#define _NETINET_TCP6_VAR_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
#ifdef SYSCTL_DECL
SYSCTL_DECL(_net_inet6_tcp6);
#endif

extern	int tcp_v6mssdflt;	

struct	ip6_hdr;
void	tcp6_ctlinput(int, struct sockaddr *, void *);
void	tcp6_init(void);
int	tcp6_input(struct mbuf **, int *, int);
struct	rtentry *tcp_rtlookup6(struct inpcb *, unsigned int);

extern struct	pr_usrreqs tcp6_usrreqs;

#endif 

#endif 
