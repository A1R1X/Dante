

#ifndef _NETINET_CC_H_
#define _NETINET_CC_H_

#ifdef KERNEL

#include <netinet/tcp_var.h>

#define TCP_CC_ALGO_NEWRENO_INDEX 0	
#define TCP_CC_ALGO_BACKGROUND_INDEX 1	
#define TCP_CC_ALGO_COUNT 2		

#define TCP_CA_NAME_MAX 16		

struct tcp_cc_algo {
	char name[TCP_CA_NAME_MAX];
	uint32_t num_sockets;
	uint32_t flags;

	
	int (*init) (struct tcpcb *tp);

	
	int (*cleanup) (struct tcpcb *tp); 

	
	void (*cwnd_init) (struct tcpcb *tp);

	
	void (*inseq_ack_rcvd) (struct tcpcb *tp, struct tcphdr *th);

	
	void (*ack_rcvd) (struct tcpcb *tp, struct tcphdr *th);

	
	void (*pre_fr) (struct tcpcb *tp);

	
	void (*post_fr) (struct tcpcb *tp, struct tcphdr *th);

	
	void (*after_idle) (struct tcpcb *tp);

	
	void (*after_timeout) (struct tcpcb *tp);

	
	int (*delay_ack)(struct tcpcb *tp, struct tcphdr *th);

	
	void (*switch_to)(struct tcpcb *tp, uint16_t old_cc_index); 

} __attribute__((aligned(4)));

extern struct tcp_cc_algo* tcp_cc_algo_list[TCP_CC_ALGO_COUNT];

#define CC_ALGO(tp) (tcp_cc_algo_list[tp->tcp_cc_index])

extern void tcp_cc_resize_sndbuf(struct tcpcb *tp);
extern void tcp_bad_rexmt_fix_sndbuf(struct tcpcb *tp);

#endif 
#endif 
