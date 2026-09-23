

#ifndef _NETINET6_PIM6_VAR_H_
#define _NETINET6_PIM6_VAR_H_
#include <sys/appleapiopts.h>

struct pim6stat {
	u_quad_t pim6s_rcv_total;	
	u_quad_t pim6s_rcv_tooshort;	
	u_quad_t pim6s_rcv_badsum;	
	u_quad_t pim6s_rcv_badversion;	
	u_quad_t pim6s_rcv_registers;	
	u_quad_t pim6s_rcv_badregisters; 
	u_quad_t pim6s_snd_registers;	
};

#define PIM6CTL_STATS		1	
#define PIM6CTL_MAXID		2

#ifdef KERNEL_PRIVATE
#define PIM6CTL_NAMES { \
	{ 0, 0 }, \
	{ 0, 0 }, \
}

int pim6_input(struct mbuf **, int*);

#endif 
#endif 
