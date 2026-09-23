

#ifndef _NETINET6_IN6_IFATTACH_H_
#define _NETINET6_IN6_IFATTACH_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
extern int in6_domifattach(struct ifnet *);
extern int in6_ifattach(struct ifnet *, struct ifnet *, struct in6_aliasreq *);
extern void in6_ifdetach(struct ifnet *);
extern void in6_get_tmpifid(struct ifnet *, u_int8_t *, const u_int8_t *, int);
extern void in6_tmpaddrtimer(void *);
extern int in6_nigroup(struct ifnet *, const char *, int, struct in6_addr *);
#endif 

#endif 
