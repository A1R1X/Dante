

#ifndef _IP_FW_H
#define _IP_FW_H
#ifdef __APPLE_API_OBSOLETE

#include <sys/appleapiopts.h>

#ifdef IPFW2
#include <netinet/ip_fw2.h>
#else 

#include <sys/queue.h>
#include <sys/types.h>		

#define IP_FW_CURRENT_API_VERSION 20	

union ip_fw_if {
    struct in_addr fu_via_ip;	
    struct {			
#define FW_IFNLEN     10 
	    char  name[FW_IFNLEN];
	    short unit;		
    } fu_via_if;
};

struct ip_fw {
	u_int32_t version;		
							
	void *context;			
							
    u_int64_t fw_pcnt,fw_bcnt;		
    struct in_addr fw_src, fw_dst;	
    struct in_addr fw_smsk, fw_dmsk;	
    u_short fw_number;			
    u_int fw_flg;			
#define IP_FW_MAX_PORTS	10		
	union {
	u_short fw_pts[IP_FW_MAX_PORTS];	
#define IP_FW_ICMPTYPES_MAX	128
#define IP_FW_ICMPTYPES_DIM	(IP_FW_ICMPTYPES_MAX / (sizeof(unsigned) * 8))
	unsigned fw_icmptypes[IP_FW_ICMPTYPES_DIM]; 
	} fw_uar;
    u_int fw_ipflg;			
    u_char fw_ipopt,fw_ipnopt;		
    u_char fw_tcpopt,fw_tcpnopt;	
    u_char fw_tcpf,fw_tcpnf;		
    long timestamp;			
    union ip_fw_if fw_in_if, fw_out_if;	
    union {
	u_short fu_divert_port;		
	u_short fu_pipe_nr;		
	u_short fu_skipto_rule;		
	u_short fu_reject_code;		
	struct sockaddr_in fu_fwd_ip;
    } fw_un;
    u_char fw_prot;			
	

    u_char fw_nports;
    void *pipe_ptr;                    
    void *next_rule_ptr ;              
    uid_t fw_uid;			
    int fw_logamount;			
    u_int64_t fw_loghighest;		
};

struct ip_fw_ext {             
    struct ip_fw rule;      
    long    dont_match_prob;        
    u_int   dyn_type;  
};

#define IP_FW_GETNSRCP(rule)		((rule)->fw_nports & 0x0f)
#define IP_FW_SETNSRCP(rule, n)		do {				\
					  (rule)->fw_nports &= ~0x0f;	\
					  (rule)->fw_nports |= (n);	\
					} while (0)
#define IP_FW_GETNDSTP(rule)		((rule)->fw_nports >> 4)
#define IP_FW_SETNDSTP(rule, n)		do {				\
					  (rule)->fw_nports &= ~0xf0;	\
					  (rule)->fw_nports |= (n) << 4;\
					} while (0)

#define fw_divert_port	fw_un.fu_divert_port
#define fw_skipto_rule	fw_un.fu_skipto_rule
#define fw_reject_code	fw_un.fu_reject_code
#define fw_pipe_nr	fw_un.fu_pipe_nr
#define fw_fwd_ip	fw_un.fu_fwd_ip

struct ip_fw_chain {
	LIST_ENTRY(ip_fw_chain) next;
	struct ip_fw *rule;
};

struct ipfw_flow_id {
    u_int32_t dst_ip, src_ip ;
    u_int16_t dst_port, src_port ; 
    u_int8_t proto ;    
    u_int8_t flags ;    
} ;

struct ipfw_dyn_rule {
    struct ipfw_dyn_rule *next ;

    struct ipfw_flow_id id ;
    struct ipfw_flow_id mask ;
    struct ip_fw_chain *chain ;		
    u_int32_t type ;			
    u_int32_t expire ;			
    u_int64_t pcnt, bcnt;		
    u_int32_t bucket ;			
    u_int32_t state ;			
					
} ;

#define IP_FW_F_COMMAND 0x000000ff	
#define IP_FW_F_DENY	0x00000000	
#define IP_FW_F_REJECT	0x00000001	
#define IP_FW_F_ACCEPT	0x00000002	
#define IP_FW_F_COUNT	0x00000003	
#define IP_FW_F_DIVERT	0x00000004	
#define IP_FW_F_TEE	0x00000005	
#define IP_FW_F_SKIPTO	0x00000006	
#define IP_FW_F_FWD	0x00000007	
#define IP_FW_F_PIPE	0x00000008	
#define IP_FW_F_QUEUE	0x00000009	

#define IP_FW_F_IN	0x00000100	
#define IP_FW_F_OUT	0x00000200	
#define IP_FW_F_IIFACE	0x00000400	
#define IP_FW_F_OIFACE	0x00000800	

#define IP_FW_F_PRN	0x00001000	

#define IP_FW_F_SRNG	0x00002000	

#define IP_FW_F_DRNG	0x00004000	

#define IP_FW_F_FRAG	0x00008000	

#define IP_FW_F_IIFNAME	0x00010000	
#define IP_FW_F_OIFNAME	0x00020000	

#define IP_FW_F_INVSRC	0x00040000	
#define IP_FW_F_INVDST	0x00080000	

#define IP_FW_F_ICMPBIT 0x00100000	

#define IP_FW_F_UID	0x00200000	

#define IP_FW_F_RND_MATCH 0x00800000	
#define IP_FW_F_SMSK	0x01000000	
#define IP_FW_F_DMSK	0x02000000	
#define	IP_FW_BRIDGED	0x04000000	
#define IP_FW_F_KEEP_S	0x08000000	
#define IP_FW_F_CHECK_S	0x10000000	

#define IP_FW_F_SME	0x20000000	
#define IP_FW_F_DME	0x40000000	

#define IP_FW_F_MASK	0x7FFFFFFF	

#define	IP_FW_IF_TCPEST	0x00000020	
#define	IP_FW_IF_TCPMSK	0x00000020	

#define IF_FW_F_VIAHACK	(IP_FW_F_IN|IP_FW_F_OUT|IP_FW_F_IIFACE|IP_FW_F_OIFACE)

#define IP_FW_REJECT_RST	0x0100		

#define IP_FW_IPOPT_LSRR	0x01
#define IP_FW_IPOPT_SSRR	0x02
#define IP_FW_IPOPT_RR		0x04
#define IP_FW_IPOPT_TS		0x08

#define IP_FW_TCPOPT_MSS	0x01
#define IP_FW_TCPOPT_WINDOW	0x02
#define IP_FW_TCPOPT_SACK	0x04
#define IP_FW_TCPOPT_TS		0x08
#define IP_FW_TCPOPT_CC		0x10

#define IP_FW_TCPF_FIN		TH_FIN
#define IP_FW_TCPF_SYN		TH_SYN
#define IP_FW_TCPF_RST		TH_RST
#define IP_FW_TCPF_PSH		TH_PUSH
#define IP_FW_TCPF_ACK		TH_ACK
#define IP_FW_TCPF_URG		TH_URG

#ifdef KERNEL_PRIVATE

#define IP_FW_PORT_DYNT_FLAG	0x10000
#define	IP_FW_PORT_TEE_FLAG	0x20000
#define	IP_FW_PORT_DENY_FLAG	0x40000

void ip_fw_init(void);

struct ip;
struct sockopt;
typedef	int ip_fw_chk_t(struct ip **, int, struct ifnet *, u_int16_t *,
	     struct mbuf **, struct ip_fw_chain **, struct sockaddr_in **);
typedef	int ip_fw_ctl_t(struct sockopt *);
extern	ip_fw_chk_t *ip_fw_chk_ptr;
extern	ip_fw_ctl_t *ip_fw_ctl_ptr;
extern int fw_one_pass;
extern int fw_enable;
#define IPFW_LOADED     (ip_fw_chk_ptr != NULL)
extern struct ipfw_flow_id last_pkt ;
#endif 

#endif 
#endif 
#endif 
