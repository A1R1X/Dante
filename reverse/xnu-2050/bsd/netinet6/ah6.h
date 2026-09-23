

#ifndef _NETINET6_AH6_H_
#define _NETINET6_AH6_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
struct secasvar;

extern int ah6_input(struct mbuf **, int *, int);
extern int ah6_output(struct mbuf *, u_char *, struct mbuf *,
	struct secasvar *);
extern int ah6_calccksum(struct mbuf *, caddr_t, size_t,
	const struct ah_algorithm *, struct secasvar *);

extern void ah6_ctlinput(int, struct sockaddr *, void *);
#endif 

#endif 
