

#ifndef _IP_FW_COMPAT_H_
#define _IP_FW_COMPAT_H_

void	ipfw_convert_from_latest(struct ip_fw *curr_rule, void *old_rule, u_int32_t api_version, int is64user);
int		ipfw_convert_to_latest(struct sockopt *sopt, struct ip_fw *rule, int api_version, int is64user);
int	ipfw_get_command_and_version(struct sockopt *sopt, int *command, u_int32_t *api_version);

union ip_fw_if_compat {
    struct in_addr fu_via_ip;	
    struct {			
#define FW_IFNLEN_COMPAT     10 
	    char  name[FW_IFNLEN_COMPAT];
	    short unit;		
    } fu_via_if_compat;
};

struct ip_fw_compat {
	u_int32_t version;		
							
	void *context;			
							
    u_int64_t fw_pcnt,fw_bcnt;		
    struct in_addr fw_src, fw_dst;	
    struct in_addr fw_smsk, fw_dmsk;	
    u_short fw_number;			
    u_int fw_flg;			
#define IP_FW_MAX_PORTS_COMPAT	10		
	union {
		u_short fw_pts[IP_FW_MAX_PORTS_COMPAT];	
#define IP_FW_ICMPTYPES_MAX_COMPAT	128
#define IP_FW_ICMPTYPES_DIM_COMPAT	(IP_FW_ICMPTYPES_MAX_COMPAT / (sizeof(unsigned) * 8))
		unsigned fw_icmptypes[IP_FW_ICMPTYPES_DIM_COMPAT]; 
	} fw_uar_compat;
    u_int fw_ipflg;			
    u_char fw_ipopt,fw_ipnopt;		
    u_char fw_tcpopt,fw_tcpnopt;	
    u_char fw_tcpf,fw_tcpnf;		
    long timestamp;			
    union ip_fw_if_compat fw_in_if, fw_out_if;	
    union {
		u_short fu_divert_port;		
		u_short fu_pipe_nr;		
		u_short fu_skipto_rule;		
		u_short fu_reject_code;		
		struct sockaddr_in fu_fwd_ip;
    } fw_un_compat;
    u_char fw_prot;			
	

    u_char fw_nports;
    void *pipe_ptr;                    
    void *next_rule_ptr ;              
    uid_t fw_uid;			
    int fw_logamount;			
    u_int64_t fw_loghighest;		
};

struct ip_fw_ext_compat {             
    struct ip_fw rule;      
    long    dont_match_prob;        
    u_int   dyn_type;  
};

struct ip_fw_chain_compat {
	LIST_ENTRY(ip_fw_chain_compat) next;
	struct ip_fw_compat *rule;
};

 
struct ipfw_dyn_rule_compat {
    struct ipfw_dyn_rule *next ;

    struct ipfw_flow_id id ;
    struct ipfw_flow_id mask ;
    struct ip_fw_chain_compat *chain ;		
    u_int32_t type ;			
    u_int32_t expire ;			
    u_int64_t pcnt, bcnt;		
    u_int32_t bucket ;			
    u_int32_t state ;			
					
} ;

#ifdef KERNEL
#pragma pack(4)

struct ip_fw_compat_32 {
	u_int32_t version;		
							
	user32_addr_t context;	
							
    u_int64_t fw_pcnt,fw_bcnt;		
    struct in_addr fw_src, fw_dst;	
    struct in_addr fw_smsk, fw_dmsk;
    u_short fw_number;		
    u_int fw_flg;			
#define IP_FW_MAX_PORTS_COMPAT	10		
	union {
		u_short fw_pts[IP_FW_MAX_PORTS_COMPAT];	
#define IP_FW_ICMPTYPES_MAX_COMPAT	128
#define IP_FW_ICMPTYPES_DIM_COMPAT	(IP_FW_ICMPTYPES_MAX_COMPAT / (sizeof(unsigned) * 8))
		unsigned fw_icmptypes[IP_FW_ICMPTYPES_DIM_COMPAT]; 
	} fw_uar_compat;
    u_int fw_ipflg;			
    u_char fw_ipopt,fw_ipnopt;		
    u_char fw_tcpopt,fw_tcpnopt;	
    u_char fw_tcpf,fw_tcpnf;		
    u_int32_t timestamp;			
    union ip_fw_if_compat fw_in_if, fw_out_if;	
    union {
		u_short fu_divert_port;		
		u_short fu_pipe_nr;		
		u_short fu_skipto_rule;		
		u_short fu_reject_code;		
		struct sockaddr_in fu_fwd_ip;
    } fw_un_compat;
    u_char fw_prot;			
	

    u_char fw_nports;
    user32_addr_t pipe_ptr;                    
    user32_addr_t next_rule_ptr ;              
    uid_t fw_uid;			
    int fw_logamount;			
    u_int64_t fw_loghighest;		
};
#pragma pack()

struct ip_fw_compat_64 {
	u_int32_t version;		
							
	user64_addr_t context;			
									
    u_int64_t fw_pcnt,fw_bcnt;		
    struct in_addr fw_src, fw_dst;	
    struct in_addr fw_smsk, fw_dmsk;
    u_short fw_number;				
    u_int fw_flg;					
#define IP_FW_MAX_PORTS_COMPAT	10		
	union {
		u_short fw_pts[IP_FW_MAX_PORTS_COMPAT];	
#define IP_FW_ICMPTYPES_MAX_COMPAT	128
#define IP_FW_ICMPTYPES_DIM_COMPAT	(IP_FW_ICMPTYPES_MAX_COMPAT / (sizeof(unsigned) * 8))
		unsigned fw_icmptypes[IP_FW_ICMPTYPES_DIM_COMPAT]; 
	} fw_uar_compat;
    u_int fw_ipflg;					
    u_char fw_ipopt,fw_ipnopt;		
    u_char fw_tcpopt,fw_tcpnopt;	
    u_char fw_tcpf,fw_tcpnf;		
    u_int64_t timestamp;			
    union ip_fw_if_compat fw_in_if, fw_out_if;	
    union {
		u_short fu_divert_port;		
		u_short fu_pipe_nr;			
		u_short fu_skipto_rule;		
		u_short fu_reject_code;		
		struct sockaddr_in fu_fwd_ip;
    } fw_un_compat;
    u_char fw_prot;			
	

    u_char fw_nports;
    user64_addr_t pipe_ptr;                    
    user64_addr_t next_rule_ptr ;              
    uid_t fw_uid;								
    int fw_logamount;							
    u_int64_t fw_loghighest;					
};

struct ipfw_dyn_rule_compat_32 {
    user32_addr_t next ;

    struct ipfw_flow_id id ;
    struct ipfw_flow_id mask ;
    user32_addr_t chain ;		
    u_int32_t type ;			
    u_int32_t expire ;			
    u_int64_t pcnt, bcnt;		
    u_int32_t bucket ;			
    u_int32_t state ;			
					
} ;

struct ipfw_dyn_rule_compat_64 {
    user64_addr_t next ;

    struct ipfw_flow_id id ;
    struct ipfw_flow_id mask ;
    user64_addr_t chain ;		
    u_int32_t type ;			
    u_int32_t expire ;			
    u_int64_t pcnt, bcnt;		
    u_int32_t bucket ;			
    u_int32_t state ;			
					
} ;
#endif			

#define IP_FW_GETNSRCP_COMPAT(rule)		((rule)->fw_nports & 0x0f)
#define IP_FW_SETNSRCP_COMPAT(rule, n)		do {				\
					  (rule)->fw_nports &= ~0x0f;	\
					  (rule)->fw_nports |= (n);	\
					} while (0)
#define IP_FW_GETNDSTP_COMPAT(rule)		((rule)->fw_nports >> 4)
#define IP_FW_SETNDSTP_COMPAT(rule, n)		do {				\
					  (rule)->fw_nports &= ~0xf0;	\
					  (rule)->fw_nports |= (n) << 4;\
					} while (0)

#define fw_divert_port_compat	fw_un_compat.fu_divert_port
#define fw_skipto_rule_compat	fw_un_compat.fu_skipto_rule
#define fw_reject_code_compat	fw_un_compat.fu_reject_code
#define fw_pipe_nr_compat	fw_un_compat.fu_pipe_nr
#define fw_fwd_ip_compat	fw_un_compat.fu_fwd_ip

#define IP_FW_F_COMMAND_COMPAT 0x000000ff	
#define IP_FW_F_DENY_COMPAT	0x00000000	
#define IP_FW_F_REJECT_COMPAT	0x00000001	
#define IP_FW_F_ACCEPT_COMPAT	0x00000002	
#define IP_FW_F_COUNT_COMPAT	0x00000003	
#define IP_FW_F_DIVERT_COMPAT	0x00000004	
#define IP_FW_F_TEE_COMPAT	0x00000005	
#define IP_FW_F_SKIPTO_COMPAT	0x00000006	
#define IP_FW_F_FWD_COMPAT	0x00000007	
#define IP_FW_F_PIPE_COMPAT	0x00000008	
#define IP_FW_F_QUEUE_COMPAT	0x00000009	

#define IP_FW_F_IN_COMPAT	0x00000100	
#define IP_FW_F_OUT_COMPAT	0x00000200	
#define IP_FW_F_IIFACE_COMPAT	0x00000400	
#define IP_FW_F_OIFACE_COMPAT	0x00000800	

#define IP_FW_F_PRN_COMPAT	0x00001000	

#define IP_FW_F_SRNG_COMPAT	0x00002000	

#define IP_FW_F_DRNG_COMPAT	0x00004000	

#define IP_FW_F_FRAG_COMPAT	0x00008000	

#define IP_FW_F_IIFNAME_COMPAT	0x00010000	
#define IP_FW_F_OIFNAME_COMPAT	0x00020000	

#define IP_FW_F_INVSRC_COMPAT	0x00040000	
#define IP_FW_F_INVDST_COMPAT	0x00080000	

#define IP_FW_F_ICMPBIT_COMPAT 0x00100000	

#define IP_FW_F_UID_COMPAT	0x00200000	

#define IP_FW_F_RND_MATCH_COMPAT 0x00800000	
#define IP_FW_F_SMSK_COMPAT	0x01000000	
#define IP_FW_F_DMSK_COMPAT	0x02000000	
#define	IP_FW_BRIDGED_COMPAT	0x04000000	
#define IP_FW_F_KEEP_S_COMPAT	0x08000000	
#define IP_FW_F_CHECK_S_COMPAT	0x10000000	

#define IP_FW_F_SME_COMPAT	0x20000000	
#define IP_FW_F_DME_COMPAT	0x40000000	

#define IP_FW_F_MASK_COMPAT	0x7FFFFFFF	

#define	IP_FW_IF_TCPEST_COMPAT	0x00000020	
#define	IP_FW_IF_TCPMSK_COMPAT	0x00000020	

#define IP_FW_TCPF_FIN_COMPAT		TH_FIN
#define IP_FW_TCPF_SYN_COMPAT		TH_SYN
#define IP_FW_TCPF_RST_COMPAT		TH_RST
#define IP_FW_TCPF_PSH_COMPAT		TH_PUSH
#define IP_FW_TCPF_ACK_COMPAT		TH_ACK
#define IP_FW_TCPF_URG_COMPAT		TH_URG

#define IF_FW_F_VIAHACK_COMPAT	(IP_FW_F_IN_COMPAT|IP_FW_F_OUT_COMPAT|IP_FW_F_IIFACE_COMPAT|IP_FW_F_OIFACE_COMPAT)

#define IP_FW_REJECT_RST_COMPAT	0x0100		

union ip_old_fw_if {
    struct in_addr fu_via_ip;	
    struct {			
#define OLD_FW_IFNLEN     10 
	    char  name[OLD_FW_IFNLEN];
	    short unit;		
    } fu_via_if;
};

struct ip_old_fw {
    u_int64_t fw_pcnt,fw_bcnt;		
    struct in_addr fw_src, fw_dst;	
    struct in_addr fw_smsk, fw_dmsk;	
    u_short fw_number;			
    u_int fw_flg;			
#define IP_OLD_FW_MAX_PORTS	10		
	union {
	u_short fw_pts[IP_OLD_FW_MAX_PORTS];	
#define IP_OLD_FW_ICMPTYPES_MAX	128
#define IP_OLD_FW_ICMPTYPES_DIM	(IP_OLD_FW_ICMPTYPES_MAX / (sizeof(unsigned) * 8))
	unsigned fw_icmptypes[IP_OLD_FW_ICMPTYPES_DIM]; 
	} fw_uar;
    u_char fw_ipopt,fw_ipnopt;		
    u_char fw_tcpf,fw_tcpnf;		
    long timestamp;			
    union ip_old_fw_if fw_in_if, fw_out_if;	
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
};

#define IP_OLD_FW_GETNSRCP(rule)		((rule)->fw_nports & 0x0f)
#define IP_OLD_FW_SETNSRCP(rule, n)		do {				\
					  (rule)->fw_nports &= ~0x0f;	\
					  (rule)->fw_nports |= (n);	\
					} while (0)
#define IP_OLD_FW_GETNDSTP(rule)		((rule)->fw_nports >> 4)
#define IP_OLD_FW_SETNDSTP(rule, n)		do {				\
					  (rule)->fw_nports &= ~0xf0;	\
					  (rule)->fw_nports |= (n) << 4;\
					} while (0)

#define old_fw_divert_port	fw_un.fu_divert_port
#define old_fw_skipto_rule	fw_un.fu_skipto_rule
#define old_fw_reject_code	fw_un.fu_reject_code
#define old_fw_pipe_nr	fw_un.fu_pipe_nr
#define old_fw_fwd_ip	fw_un.fu_fwd_ip

#define IP_OLD_FW_F_COMMAND 0x000000ff	
#define IP_OLD_FW_F_DENY	0x00000000	
#define IP_OLD_FW_F_REJECT	0x00000001	
#define IP_OLD_FW_F_ACCEPT	0x00000002	
#define IP_OLD_FW_F_COUNT	0x00000003	
#define IP_OLD_FW_F_DIVERT	0x00000004	
#define IP_OLD_FW_F_TEE	0x00000005	
#define IP_OLD_FW_F_SKIPTO	0x00000006	
#define IP_OLD_FW_F_FWD	0x00000007	
#define IP_OLD_FW_F_PIPE	0x00000008	

#define IP_OLD_FW_F_IN	0x00000100	
#define IP_OLD_FW_F_OUT	0x00000200	
#define IP_OLD_FW_F_IIFACE	0x00000400	
#define IP_OLD_FW_F_OIFACE	0x00000800	

#define IP_OLD_FW_F_PRN	0x00001000	

#define IP_OLD_FW_F_SRNG	0x00002000	

#define IP_OLD_FW_F_DRNG	0x00004000	

#define IP_OLD_FW_F_FRAG	0x00008000	

#define IP_OLD_FW_F_IIFNAME	0x00010000	
#define IP_OLD_FW_F_OIFNAME	0x00020000	

#define IP_OLD_FW_F_INVSRC	0x00040000	
#define IP_OLD_FW_F_INVDST	0x00080000	

#define IP_OLD_FW_F_ICMPBIT 0x00100000	

#define IP_OLD_FW_F_MASK	0x001FFFFF	

#define IF_OLD_FW_F_VIAHACK	(IP_OLD_FW_F_IN|IP_OLD_FW_F_OUT|IP_OLD_FW_F_IIFACE|IP_OLD_FW_F_OIFACE)

#define IP_OLD_FW_TCPF_ESTAB	0x40

#endif 
