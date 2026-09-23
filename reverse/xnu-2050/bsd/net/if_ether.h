

#ifndef _NET_IF_ETHER_H
#define _NET_IF_ETHER_H
#ifdef KERNEL

#include <net/kpi_interface.h>

__BEGIN_DECLS

extern int ether_family_init(void) __attribute__((section("__TEXT, initcode")));

errno_t	ether_demux(ifnet_t interface, mbuf_t packet, char* header,
					protocol_family_t *protocol);
errno_t	ether_add_proto(ifnet_t interface, protocol_family_t protocol,
						const struct ifnet_demux_desc *demux_list,
						u_int32_t demux_count);
errno_t	ether_del_proto(ifnet_t interface, protocol_family_t protocol);
errno_t ether_frameout(ifnet_t interface, mbuf_t *packet,
					   const struct sockaddr *dest, const char *dest_lladdr,
					   const char *frame_type
#if KPI_INTERFACE_EMBEDDED
					   , 
					   u_int32_t *prepend_len, u_int32_t *postpend_len
#endif 
					   );
errno_t	ether_ioctl(ifnet_t interface, u_int32_t command, void* data);
errno_t	ether_check_multi(ifnet_t ifp, const struct sockaddr *multicast);

__END_DECLS

#endif 
#endif 
