

#ifndef _NETINET6_ESP6_H_
#define _NETINET6_ESP6_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
extern int esp6_output(struct mbuf *, u_char *, struct mbuf *,
	struct secasvar *);
extern int esp6_input(struct mbuf **, int *, int);

extern void esp6_ctlinput(int, struct sockaddr *, void *);
#endif 

#endif 
