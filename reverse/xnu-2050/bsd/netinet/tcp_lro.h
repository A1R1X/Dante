

#ifndef TCP_LRO_H_
#define TCP_LRO_H_

#ifdef BSD_KERNEL_PRIVATE

#define TCP_LRO_NUM_FLOWS (16)	
#define TCP_LRO_FLOW_MAP  (1024)

struct lro_flow {
	struct mbuf		*lr_mhead;	
	struct mbuf		*lr_mtail;	
	struct tcphdr		*lr_tcphdr;	
	u_int32_t		*lr_tsval;	
	u_int32_t		*lr_tsecr;	
	tcp_seq			lr_seq;		
	unsigned int	 	lr_len;		
	struct in_addr		lr_faddr;	
	struct in_addr		lr_laddr;	
	unsigned short int 	lr_fport;	
	unsigned short int	lr_lport;	
	u_int32_t		lr_timestamp;	
	unsigned short int	lr_hash_map;	
	unsigned short int	lr_flags;	
} __attribute__((aligned(8)));

#define LRO_EJECT_REQ	0x1 

#define TCP_LRO_FLOW_UNINIT TCP_LRO_NUM_FLOWS+1
#define TCP_LRO_FLOW_NOTFOUND TCP_LRO_FLOW_UNINIT

#define LRO_MX_COALESCE_PKTS (8)

#define LRO_MIN_COALESC_SZ  (1300)

#define LRO_MX_TIME_TO_BUFFER 10

#define LRO_HASH(faddr, laddr, fport, lport, mask) \
	(((faddr) ^ ((laddr) >> 16) ^ ntohs((lport) ^ (fport))) & (mask))
#endif

#endif 
