

#ifndef _IPFW2_H
#define _IPFW2_H
#ifdef __APPLE_API_OBSOLETE

#define KEV_IPFW_SUBCLASS	1

#define KEV_IPFW_ADD		1

#define KEV_IPFW_DEL		2

#define KEV_IPFW_FLUSH		3

#define KEV_IPFW_ENABLE		4

enum ipfw_opcodes {		
	O_NOP,

	O_IP_SRC,		
	O_IP_SRC_MASK,		
	O_IP_SRC_ME,		
	O_IP_SRC_SET,		

	O_IP_DST,		
	O_IP_DST_MASK,		
	O_IP_DST_ME,		
	O_IP_DST_SET,		

	O_IP_SRCPORT,		
	O_IP_DSTPORT,		
	O_PROTO,		

	O_MACADDR2,		
	O_MAC_TYPE,		

	O_LAYER2,		
	O_IN,			
	O_FRAG,			

	O_RECV,			
	O_XMIT,			
	O_VIA,			

	O_IPOPT,		
	O_IPLEN,		
	O_IPID,			

	O_IPTOS,		
	O_IPPRECEDENCE,		
	O_IPTTL,		

	O_IPVER,		
	O_UID,			
	O_GID,			
	O_ESTAB,		
	O_TCPFLAGS,		
	O_TCPWIN,		
	O_TCPSEQ,		
	O_TCPACK,		
	O_ICMPTYPE,		
	O_TCPOPTS,		

	O_VERREVPATH,		

	O_PROBE_STATE,		
	O_KEEP_STATE,		
	O_LIMIT,		
	O_LIMIT_PARENT,		

	

	O_LOG,			
	O_PROB,			

	O_CHECK_STATE,		
	O_ACCEPT,		
	O_DENY,			
	O_REJECT,		
	O_COUNT,		
	O_SKIPTO,		
	O_PIPE,			
	O_QUEUE,		
	O_DIVERT,		
	O_TEE,			
	O_FORWARD_IP,		
	O_FORWARD_MAC,		

	

	O_IPSEC,		

	O_LAST_OPCODE		
};

typedef struct	_ipfw_insn {	
	enum ipfw_opcodes	opcode:8;
	u_int8_t	len;	
#define	F_NOT		0x80
#define	F_OR		0x40
#define	F_LEN_MASK	0x3f
#define	F_LEN(cmd)	((cmd)->len & F_LEN_MASK)

	u_int16_t	arg1;
} ipfw_insn;

#define	F_INSN_SIZE(t)	((sizeof (t))/sizeof(u_int32_t))

typedef struct	_ipfw_insn_u16 {
	ipfw_insn o;
	u_int16_t ports[2];	
} ipfw_insn_u16;

typedef struct	_ipfw_insn_u32 {
	ipfw_insn o;
	u_int32_t d[1];	
} ipfw_insn_u32;

typedef struct	_ipfw_insn_ip {
	ipfw_insn o;
	struct in_addr	addr;
	struct in_addr	mask;
} ipfw_insn_ip;

typedef struct  _ipfw_insn_sa {
	ipfw_insn o;
	struct sockaddr_in sa;
} ipfw_insn_sa;

typedef struct	_ipfw_insn_mac {
	ipfw_insn o;
	u_char addr[12];	
	u_char mask[12];	
} ipfw_insn_mac;

typedef struct	_ipfw_insn_if {
	ipfw_insn o;
	union {
		struct in_addr ip;
		int32_t unit;
	} p;
	char name[IFNAMSIZ];
} ipfw_insn_if;

typedef struct	_ipfw_insn_pipe {
	ipfw_insn	o;
	void		*pipe_ptr;	
} ipfw_insn_pipe;

typedef struct	_ipfw_insn_limit {
	ipfw_insn o;
	u_int8_t _pad;
	u_int8_t limit_mask;	
#define	DYN_SRC_ADDR	0x1
#define	DYN_SRC_PORT	0x2
#define	DYN_DST_ADDR	0x4
#define	DYN_DST_PORT	0x8

	u_int16_t conn_limit;
} ipfw_insn_limit;

typedef struct  _ipfw_insn_log {
        ipfw_insn o;
	u_int32_t max_log;	
	u_int32_t log_left;	
} ipfw_insn_log;

#define IP_FW_VERSION_NONE 0 
#define IP_FW_VERSION_0 10	
#define IP_FW_VERSION_1 20	
#define IP_FW_VERSION_2 30	
#define IP_FW_CURRENT_API_VERSION IP_FW_VERSION_2 

struct ip_fw {
	u_int32_t version;		
							
							
	void *context;			
							
	struct ip_fw	*next;		
	struct ip_fw	*next_rule;	
	

	u_int16_t	act_ofs;	
	u_int16_t	cmd_len;	
	u_int16_t	rulenum;	
	u_int8_t	set;		
	u_int32_t	set_masks[2];	
#define	RESVD_SET	31	
	u_int8_t	_pad;		

	
	u_int64_t	pcnt;		
	u_int64_t	bcnt;		
	u_int32_t	timestamp;	
	
	u_int32_t	reserved_1;	
	u_int32_t	reserved_2;	

	ipfw_insn	cmd[1];		
};

#define ACTION_PTR(rule)				\
	(ipfw_insn *)( (u_int32_t *)((rule)->cmd) + ((rule)->act_ofs) )

#define RULESIZE(rule)  (sizeof(struct ip_fw) + \
	((struct ip_fw *)(rule))->cmd_len * 4 - 4)

struct ipfw_flow_id {
	u_int32_t	dst_ip;
	u_int32_t	src_ip;
	u_int16_t	dst_port;
	u_int16_t	src_port;
	u_int8_t	proto;
	u_int8_t	flags;	
};

typedef struct _ipfw_dyn_rule ipfw_dyn_rule;

#ifdef XNU_KERNEL_PRIVATE

#include <netinet/ip_flowid.h>

struct _ipfw_dyn_rule {
	ipfw_dyn_rule	*next;		
	struct ip_fw *rule;		
	

	ipfw_dyn_rule *parent;		
	u_int64_t	pcnt;		
	u_int64_t	bcnt;		
	struct ip_flow_id id;		
	u_int32_t	expire;		
	u_int32_t	bucket;		
	u_int32_t	state;		

	u_int32_t	ack_fwd;	
	u_int32_t	ack_rev;	
					
	u_int16_t	dyn_type;	
	u_int16_t	count;		
};
#else 
struct _ipfw_dyn_rule {
	ipfw_dyn_rule	*next;		
	struct ip_fw *rule;		
	

	ipfw_dyn_rule *parent;		
	u_int64_t	pcnt;		
	u_int64_t	bcnt;		
	struct ipfw_flow_id id;		
	u_int32_t	expire;		
	u_int32_t	bucket;		
	u_int32_t	state;		

	u_int32_t	ack_fwd;	
	u_int32_t	ack_rev;	
					
	u_int16_t	dyn_type;	
	u_int16_t	count;		
};
#endif 

#define	IP_FW_IPOPT_LSRR	0x01
#define	IP_FW_IPOPT_SSRR	0x02
#define	IP_FW_IPOPT_RR		0x04
#define	IP_FW_IPOPT_TS		0x08

#define	IP_FW_TCPOPT_MSS	0x01
#define	IP_FW_TCPOPT_WINDOW	0x02
#define	IP_FW_TCPOPT_SACK	0x04
#define	IP_FW_TCPOPT_TS		0x08
#define	IP_FW_TCPOPT_CC		0x10

#define	ICMP_REJECT_RST		0x100	

#ifdef KERNEL

#pragma pack(4)
struct ip_fw_32{
        u_int32_t version;              
 										
										
		user32_addr_t 	context;		
										
        user32_addr_t	next;			
        user32_addr_t	next_rule;
										

        u_int16_t       act_ofs;		
        u_int16_t       cmd_len;        
        u_int16_t       rulenum;        
        u_int8_t        set;            
        u_int32_t       set_masks[2];   
#define RESVD_SET       31      
        u_int8_t        _pad;           

        
        u_int64_t       pcnt;           
        u_int64_t       bcnt;           
        u_int32_t       timestamp;      

        u_int32_t       reserved_1;     
        u_int32_t       reserved_2;     

        ipfw_insn       cmd[1];         
};

#pragma pack()

struct ip_fw_64{
        u_int32_t version;              
										
										
		__uint64_t context __attribute__((aligned(8))); 
                                                        
        user64_addr_t	next;          
        user64_addr_t	next_rule;     
        

        u_int16_t       act_ofs;        
        u_int16_t       cmd_len;        
        u_int16_t       rulenum;        
        u_int8_t        set;            
        u_int32_t       set_masks[2];   
#define RESVD_SET       31      
        u_int8_t        _pad;           

        
        u_int64_t       pcnt __attribute__((aligned(8)));	
        u_int64_t       bcnt __attribute__((aligned(8)));      
        u_int32_t       timestamp;      

        u_int32_t       reserved_1;     
        u_int32_t       reserved_2;     

        ipfw_insn       cmd[1];         
};

typedef struct _ipfw_dyn_rule_64 ipfw_dyn_rule_64;
typedef struct _ipfw_dyn_rule_32 ipfw_dyn_rule_32;

#pragma pack(4)
struct _ipfw_dyn_rule_32 {
        user32_addr_t	next;			
        user32_addr_t	rule;			
        

        user32_addr_t	parent;          
        u_int64_t       pcnt;           
        u_int64_t       bcnt;           
        struct ipfw_flow_id id;         
        u_int32_t       expire;         
        u_int32_t       bucket;         
        u_int32_t       state;          

        u_int32_t       ack_fwd;        
        u_int32_t       ack_rev;        
                                        
        u_int16_t       dyn_type;       
        u_int16_t       count;          
};

#pragma pack()

struct _ipfw_dyn_rule_64 {
        user64_addr_t	next;          
        user64_addr_t	rule;             
        

        user64_addr_t	parent;          
        u_int64_t       pcnt;           
        u_int64_t       bcnt;           
        struct ipfw_flow_id id;         
        u_int32_t       expire;         
        u_int32_t       bucket;         
        u_int32_t       state;          

        u_int32_t       ack_fwd;        
        u_int32_t       ack_rev;        
                                        
        u_int16_t       dyn_type;       
        u_int16_t       count;          
};

typedef struct  _ipfw_insn_pipe_64 {
        ipfw_insn       o;
        user64_addr_t	pipe_ptr;      
} ipfw_insn_pipe_64;

typedef struct  _ipfw_insn_pipe_32{
        ipfw_insn       o;
        user32_addr_t	pipe_ptr;      
} ipfw_insn_pipe_32;

#endif	

#ifdef KERNEL

#define IPFW_DEFAULT_RULE       65535

#if IPFIREWALL

#define	IP_FW_PORT_DYNT_FLAG	0x10000
#define	IP_FW_PORT_TEE_FLAG	0x20000
#define	IP_FW_PORT_DENY_FLAG	0x40000

#ifdef PRIVATE
#include <netinet/ip_flowid.h>
#else
struct ip_fw_args;
#endif

struct sockopt;
struct dn_flow_set;

void flush_pipe_ptrs(struct dn_flow_set *match); 
void ipfw_init(void);	

typedef int ip_fw_chk_t (struct ip_fw_args *args);
typedef int ip_fw_ctl_t (struct sockopt *);
extern ip_fw_chk_t *ip_fw_chk_ptr;
extern ip_fw_ctl_t *ip_fw_ctl_ptr;
extern int fw_one_pass;
extern int fw_enable;
#define	IPFW_LOADED	(ip_fw_chk_ptr != NULL)
#endif 
#endif 

#endif 
#endif 
