

#ifndef _NETINET6_IPCOMP_H_
#define _NETINET6_IPCOMP_H_
#include <sys/appleapiopts.h>
#include <netinet6/ipsec.h>

struct ipcomp {
	u_int8_t comp_nxt;	
	u_int8_t comp_flags;	
	u_int16_t comp_cpi;	
};

#define IPCOMP_OUI	1	
#define IPCOMP_DEFLATE	2	
#define IPCOMP_LZS	3	
#define IPCOMP_MAX	4

#define IPCOMP_CPI_NEGOTIATE_MIN	256

#ifdef KERNEL
#ifdef KERNEL_PRIVATE
struct ipcomp_algorithm {
	int (*compress)(struct mbuf *, struct mbuf *, size_t *);
	int (*decompress)(struct mbuf *, struct mbuf *, size_t *);
	size_t minplen;		
};

struct ipsecrequest;
extern const struct ipcomp_algorithm *ipcomp_algorithm_lookup(int);
extern void ipcomp4_input(struct mbuf *, int);
extern int ipcomp4_output(struct mbuf *, struct secasvar *);
#endif 
#endif 

#endif 
