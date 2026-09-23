

#ifndef _NETINET_IN_GIF_H_
#define _NETINET_IN_GIF_H_
#include <sys/appleapiopts.h>
#ifdef KERNEL
#ifdef KERNEL_PRIVATE

#define GIF_TTL		30

extern int ip_gif_ttl;

void in_gif_input(struct mbuf *, int);
int in_gif_output(struct ifnet *, int, struct mbuf *, struct rtentry *);
int gif_encapcheck4(const struct mbuf *, int, int, void *);

#endif 
#endif 
#endif 
