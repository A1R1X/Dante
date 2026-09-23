

#ifndef	_NM_DEFS_
#define	_NM_DEFS_

#include	<sys/netport.h>

#ifdef	notdef
typedef unsigned long	netaddr_t;
#endif	

typedef union {
    struct {
	unsigned char ia_net_owner;
	unsigned char ia_net_node_type;
	unsigned char ia_host_high;
	unsigned char ia_host_low;
    } ia_bytes;
    netaddr_t ia_netaddr;
} ip_addr_t;

#endif	

