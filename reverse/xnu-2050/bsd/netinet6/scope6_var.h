

#ifndef _NETINET6_SCOPE6_VAR_H_
#define _NETINET6_SCOPE6_VAR_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE

struct scope6_id {
	

	u_int32_t s6id_list[16];
};

void	scope6_init (void);
int	scope6_ifattach(struct ifnet *);
void scope6_ifdetach (struct scope6_id *);
int	scope6_set(struct ifnet *, u_int32_t *);
int	scope6_get(struct ifnet *, u_int32_t *);
void	scope6_setdefault(struct ifnet *);
int	scope6_get_default(u_int32_t *);
u_int32_t scope6_in6_addrscope(struct in6_addr *);
u_int32_t scope6_addr2default(struct in6_addr *);
int	sa6_embedscope (struct sockaddr_in6 *, int);
int	sa6_recoverscope (struct sockaddr_in6 *, boolean_t);
int	in6_setscope (struct in6_addr *, struct ifnet *, u_int32_t *);
int	in6_clearscope (struct in6_addr *);
extern void rtkey_to_sa6(struct rtentry *, struct sockaddr_in6 *);
extern void rtgw_to_sa6(struct rtentry *, struct sockaddr_in6 *);

#endif 

#endif 
