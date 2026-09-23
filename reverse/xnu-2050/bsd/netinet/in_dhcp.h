#ifndef _NETINET_IN_DHCP_H
#define _NETINET_IN_DHCP_H
#include <sys/appleapiopts.h>

extern int
inet_aifaddr(struct socket * so, const char * name,
	     const struct in_addr * addr, 
	     const struct in_addr * mask,
	     const struct in_addr * broadcast);

extern int
dhcp(struct ifnet * ifp, struct in_addr * iaddr_p, int max_try,
     struct in_addr * netmask_p, struct in_addr * router_p,
     struct proc * procp);

#endif 
