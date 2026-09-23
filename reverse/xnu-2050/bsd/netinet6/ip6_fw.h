

#ifndef _IP6_FW_H
#define _IP6_FW_H
#ifdef __APPLE_API_OBSOLETE

#include <sys/appleapiopts.h>

#define KEV_IP6FW_SUBCLASS	2

#define KEV_IP6FW_ADD		1

#define KEV_IP6FW_DEL		2

#define KEV_IP6FW_FLUSH		3

#define KEV_IP6FW_ENABLE	4

#include <net/if.h>

#define IPV6_FW_CURRENT_API_VERSION 20	

union ip6_fw_if {
    struct in6_addr fu_via_ip6;	
    struct {			
#define IP6FW_IFNLEN     IFNAMSIZ
	    char  name[IP6FW_IFNLEN];
	    short unit;		
    } fu_via_if;
};

struct ip6_fw {
	u_int32_t version;		
							
	void *context;			
							
    u_int32_t fw_pcnt,fw_bcnt;		
    struct in6_addr fw_src, fw_dst;	
    struct in6_addr fw_smsk, fw_dmsk;	
    u_short fw_number;			
    u_short fw_flg;			
#define IPV6_FW_MAX_PORTS	10	
    u_int fw_ipflg;			
    u_short fw_pts[IPV6_FW_MAX_PORTS];	
    u_char fw_ip6opt,fw_ip6nopt;	
    u_char fw_tcpf,fw_tcpnf;		
#define IPV6_FW_ICMPTYPES_DIM (256 / (sizeof(unsigned) * 8))
    unsigned fw_icmp6types[IPV6_FW_ICMPTYPES_DIM]; 
    long timestamp;			
    union ip6_fw_if fw_in_if, fw_out_if;
    union {
	u_short fu_divert_port;		
	u_short fu_skipto_rule;		
	u_short fu_reject_code;		
    } fw_un;
    u_char fw_prot;			
    u_char fw_nports;			
					
					
					
};

#if defined(KERNEL_PRIVATE)
#pragma pack(4)

struct ip6_fw_32 {
	u_int32_t version;		
	
	user32_addr_t context;			
	
    u_int32_t fw_pcnt,fw_bcnt;		
    struct in6_addr fw_src, fw_dst;	
    struct in6_addr fw_smsk, fw_dmsk;	
    u_short fw_number;			
    u_short fw_flg;			
#define IPV6_FW_MAX_PORTS	10	
    u_int fw_ipflg;			
    u_short fw_pts[IPV6_FW_MAX_PORTS];	
    u_char fw_ip6opt,fw_ip6nopt;	
    u_char fw_tcpf,fw_tcpnf;		
#define IPV6_FW_ICMPTYPES_DIM (256 / (sizeof(unsigned) * 8))
    unsigned fw_icmp6types[IPV6_FW_ICMPTYPES_DIM]; 
    user32_time_t timestamp;			
    union ip6_fw_if fw_in_if, fw_out_if;
    union {
		u_short fu_divert_port;		
		u_short fu_skipto_rule;		
		u_short fu_reject_code;		
    } fw_un;
    u_char fw_prot;			
    u_char fw_nports;			
	
	
	
};

#pragma pack()

struct ip6_fw_64 {
	u_int32_t version;	 	
	
	__uint64_t context __attribute__((aligned(8)));			
	
    u_int32_t fw_pcnt,fw_bcnt;		
    struct in6_addr fw_src, fw_dst;	
    struct in6_addr fw_smsk, fw_dmsk;	
    u_short fw_number;			
    u_short fw_flg;			
#define IPV6_FW_MAX_PORTS	10	
    u_int fw_ipflg;			
    u_short fw_pts[IPV6_FW_MAX_PORTS];	
    u_char fw_ip6opt,fw_ip6nopt;	
    u_char fw_tcpf,fw_tcpnf;		
#define IPV6_FW_ICMPTYPES_DIM (256 / (sizeof(unsigned) * 8))
    unsigned fw_icmp6types[IPV6_FW_ICMPTYPES_DIM]; 
    user64_time_t timestamp;			
    union ip6_fw_if fw_in_if, fw_out_if;
    union {
		u_short fu_divert_port;		
		u_short fu_skipto_rule;		
		u_short fu_reject_code;		
    } fw_un;
    u_char fw_prot;			
    u_char fw_nports;			
	
	
	
};

#endif	

#define IPV6_FW_GETNSRCP(rule)		((rule)->fw_nports & 0x0f)
#define IPV6_FW_SETNSRCP(rule, n)		do {				\
					  (rule)->fw_nports &= ~0x0f;	\
					  (rule)->fw_nports |= (n);	\
					} while (0)
#define IPV6_FW_GETNDSTP(rule)		((rule)->fw_nports >> 4)
#define IPV6_FW_SETNDSTP(rule, n)		do {				\
					  (rule)->fw_nports &= ~0xf0;	\
					  (rule)->fw_nports |= (n) << 4;\
					} while (0)

#define fw_divert_port	fw_un.fu_divert_port
#define fw_skipto_rule	fw_un.fu_skipto_rule
#define fw_reject_code	fw_un.fu_reject_code

struct ip6_fw_chain {
        LIST_ENTRY(ip6_fw_chain) chain;
        struct ip6_fw    *rule;
};

#define IPV6_FW_F_IN	0x0001	
#define IPV6_FW_F_OUT	0x0002	
#define IPV6_FW_F_IIFACE	0x0004	
#define IPV6_FW_F_OIFACE	0x0008	

#define IPV6_FW_F_COMMAND 0x0070	
#define IPV6_FW_F_DENY	0x0000	
#define IPV6_FW_F_REJECT	0x0010	
#define IPV6_FW_F_ACCEPT	0x0020	
#define IPV6_FW_F_COUNT	0x0030	
#define IPV6_FW_F_DIVERT	0x0040	
#define IPV6_FW_F_TEE	0x0050	
#define IPV6_FW_F_SKIPTO	0x0060	

#define IPV6_FW_F_PRN	0x0080	

#define IPV6_FW_F_SRNG	0x0100	

#define IPV6_FW_F_DRNG	0x0200	

#define IPV6_FW_F_IIFNAME	0x0400	
#define IPV6_FW_F_OIFNAME	0x0800	

#define IPV6_FW_F_INVSRC	0x1000	
#define IPV6_FW_F_INVDST	0x2000	

#define IPV6_FW_F_FRAG	0x4000	

#define IPV6_FW_F_ICMPBIT 0x8000	

#define IPV6_FW_F_MASK	0xFFFF	

#define	IPV6_FW_IF_TCPEST 0x00000020	
#define IPV6_FW_IF_TCPMSK 0x00000020	

#define IF6_FW_F_VIAHACK	(IPV6_FW_F_IN|IPV6_FW_F_OUT|IPV6_FW_F_IIFACE|IPV6_FW_F_OIFACE)

#define IPV6_FW_REJECT_RST	0x0100		

#define IPV6_FW_IP6OPT_HOPOPT	0x01
#define IPV6_FW_IP6OPT_ROUTE	0x02
#define IPV6_FW_IP6OPT_FRAG	0x04
#define IPV6_FW_IP6OPT_ESP	0x08
#define IPV6_FW_IP6OPT_AH	0x10
#define IPV6_FW_IP6OPT_NONXT	0x20
#define IPV6_FW_IP6OPT_OPTS	0x40

#define IPV6_FW_TCPF_FIN	TH_FIN
#define IPV6_FW_TCPF_SYN	TH_SYN
#define IPV6_FW_TCPF_RST	TH_RST
#define IPV6_FW_TCPF_PSH	TH_PUSH
#define IPV6_FW_TCPF_ACK	TH_ACK
#define IPV6_FW_TCPF_URG	TH_URG

#ifdef KERNEL_PRIVATE

#define M_IP6FW M_IPFW

void ip6_fw_init(void);
void load_ip6fw(void);

struct ip6_hdr;
struct sockopt;
typedef	int ip6_fw_chk_t(struct ip6_hdr**, struct ifnet*,
				u_short *, struct mbuf**);
typedef	int ip6_fw_ctl_t(struct sockopt *);
extern	ip6_fw_chk_t *ip6_fw_chk_ptr;
extern	ip6_fw_ctl_t *ip6_fw_ctl_ptr;
extern	int ip6_fw_enable;

#endif 

#endif 
#endif 
