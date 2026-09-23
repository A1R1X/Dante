

#ifndef _NETINET6_RAW_IP6_H_
#define _NETINET6_RAW_IP6_H_
#include <sys/appleapiopts.h>

struct rip6stat {
	u_quad_t rip6s_ipackets;	
	u_quad_t rip6s_isum;		
	u_quad_t rip6s_badsum;		
	u_quad_t rip6s_nosock;		
	u_quad_t rip6s_nosockmcast;	
	u_quad_t rip6s_fullsock;	

	u_quad_t rip6s_opackets;	
};

#ifdef KERNEL_PRIVATE
extern struct rip6stat rip6stat;
#endif 
#endif
