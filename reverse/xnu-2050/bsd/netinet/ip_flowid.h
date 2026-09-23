

#ifndef __IP_FLOWID_H__
#define __IP_FLOWID_H__

#include <sys/types.h>
#include <netinet/in.h>

struct ip_flow_id {
	u_int32_t       dst_ip;
	u_int32_t       src_ip;
	u_int16_t       dst_port;
	u_int16_t       src_port;
	u_int8_t        proto;
	u_int8_t        flags;  
	u_int8_t        addr_type; 
	struct in6_addr dst_ip6;        
	struct in6_addr src_ip6;
	u_int32_t       flow_id6;
	u_int32_t       frag_id6;
};

#define IS_IP6_FLOW_ID(id)      ((id)->addr_type == 6)

#ifdef KERNEL
struct route_in6;
struct sockaddr_in6;
struct pf_rule;
struct ip_fw;

struct ip_fw_args {
	struct mbuf             *fwa_m;         
	struct ifnet            *fwa_oif;       
	struct sockaddr_in      *fwa_next_hop;  
	struct ip_fw            *fwa_ipfw_rule; 
	struct pf_rule          *fwa_pf_rule;   
	struct ether_header     *fwa_eh;        
	int			fwa_flags;      
	int                     fwa_oflags;	
	union {
		struct ip_out_args  *_fwa_ipoa;     
		struct ip6_out_args *_fwa_ip6oa;    
	} fwa_ipoa_;
	union {
		struct route        *_fwa_ro;       
		struct route_in6    *_fwa_ro6;      
	} fwa_ro_;
	union {
		struct sockaddr_in  *_fwa_dst;      
		struct sockaddr_in6 *_fwa_dst6;     
	} fwa_dst_;
	struct route_in6        *fwa_ro6_pmtu;  
	struct ifnet		*fwa_origifp;	
	u_int32_t		fwa_mtu;	
	int			fwa_alwaysfrag;	
	u_int32_t		fwa_unfragpartlen;  
	struct ip6_exthdrs 	*fwa_exthdrs;	
	struct ip_flow_id       fwa_id;         
	u_int16_t               fwa_divert_rule;
	u_int32_t               fwa_cookie;
};
#define fwa_ipoa fwa_ipoa_._fwa_ipoa
#define fwa_ip6oa fwa_ipoa_._fwa_ip6oa
#define fwa_ro fwa_ro_._fwa_ro
#define fwa_ro6 fwa_ro_._fwa_ro6
#define fwa_dst fwa_dst_._fwa_dst
#define fwa_dst6 fwa_dst_._fwa_dst6

#endif 

#endif 
