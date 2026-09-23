

#ifndef LRO_EXT_H_
#define LRO_EXT_H_

#ifdef BSD_KERNEL_PRIVATE

extern int sw_lro;
extern int lrodebug;

#define TCP_LRO_NAN		0x00	
#define TCP_LRO_CONSUMED 	0x01		
#define TCP_LRO_EJECT_FLOW 	0x02	
#define TCP_LRO_COALESCE	0x03	
#define TCP_LRO_COLLISION	0x04	

void tcp_lro_init(void);

struct mbuf* tcp_lro(struct mbuf *m, unsigned int hlen);

int tcp_start_coalescing(struct ip *, struct tcphdr *, int tlen);

int tcp_lro_remove_state(struct in_addr, struct in_addr, unsigned short, 
	unsigned short);

void tcp_update_lro_seq(__uint32_t, struct in_addr, struct in_addr,
                unsigned short, unsigned short);

#endif

#endif 
