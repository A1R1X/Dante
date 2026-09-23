

#ifndef _NETINET6_AH_H_
#define _NETINET6_AH_H_
#include <sys/appleapiopts.h>

struct ah {
	u_int8_t	ah_nxt;		
	u_int8_t	ah_len;		
	u_int16_t	ah_reserve;	
	u_int32_t	ah_spi;		
		
};

struct newah {
	u_int8_t	ah_nxt;		
	u_int8_t	ah_len;		
	u_int16_t	ah_reserve;	
	u_int32_t	ah_spi;		
	u_int32_t	ah_seq;		
		
};

#ifdef KERNEL_PRIVATE
struct secasvar;

struct ah_algorithm_state {
	struct secasvar *sav;
	void* foo;	
};

struct ah_algorithm {
	int (*sumsiz)(struct secasvar *);
	int (*mature)(struct secasvar *);
	int keymin;	
	int keymax;	
	const char *name;
	int (*init)(struct ah_algorithm_state *, struct secasvar *);
	void (*update)(struct ah_algorithm_state *, caddr_t, size_t);
	void (*result)(struct ah_algorithm_state *, caddr_t, size_t);
};

#define	AH_MAXSUMSIZE	64 

extern const struct ah_algorithm *ah_algorithm_lookup(int);

extern int ah_hdrlen(struct secasvar *);

extern size_t ah_hdrsiz(struct ipsecrequest *);
extern void ah4_input(struct mbuf *, int);
extern int ah4_output(struct mbuf *, struct secasvar *);
extern int ah4_calccksum(struct mbuf *, caddr_t, size_t,
	const struct ah_algorithm *, struct secasvar *);
#endif 

#endif 
