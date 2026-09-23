

#ifndef _NETINET_IN_ARP_H_
#define	_NETINET_IN_ARP_H_
#include <sys/kernel_types.h>

struct sockaddr;
struct sockaddr_dl;
struct sockaddr_in;

#ifdef BSD_KERNEL_PRIVATE
#define inet_arp_lookup arp_lookup_ip
#else
extern errno_t inet_arp_lookup(ifnet_t interface,
    const struct sockaddr_in *ip_dest, struct sockaddr_dl *ll_dest,
    size_t ll_dest_len, route_t hint, mbuf_t packet);
#endif 
#ifdef KERNEL_PRIVATE
struct in_addr;
extern void arp_init(void);
extern void in_arpdrain(void *);
extern void arp_validate(struct rtentry *);
extern void arp_llreach_set_reachable(struct ifnet *, void *, unsigned int);

extern errno_t arp_lookup_ip(ifnet_t interface,
    const struct sockaddr_in *ip_dest, struct sockaddr_dl *ll_dest,
    size_t ll_dest_len, route_t hint, mbuf_t packet);
__private_extern__ errno_t arp_route_to_gateway_route(const struct sockaddr *,
    route_t, route_t *);
#endif 

#ifdef BSD_KERNEL_PRIVATE
#define inet_arp_handle_input arp_ip_handle_input
#else
extern errno_t inet_arp_handle_input(ifnet_t ifp, u_int16_t arpop,
			const struct sockaddr_dl *sender_hw,
			const struct sockaddr_in *sender_ip,
			const struct sockaddr_in *target_ip);
#endif 
#ifdef KERNEL_PRIVATE

extern errno_t arp_ip_handle_input(ifnet_t ifp, u_int16_t arpop,
			const struct sockaddr_dl *sender_hw,
			const struct sockaddr_in *sender_ip,
			const struct sockaddr_in *target_ip);
#endif 

#ifdef BSD_KERNEL_PRIVATE

#define	inet_arp_init_ifaddr	arp_ifinit
#else
extern void inet_arp_init_ifaddr(ifnet_t interface, ifaddr_t ipaddr);
#endif

#endif 
