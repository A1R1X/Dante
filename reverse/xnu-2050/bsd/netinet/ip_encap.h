

#ifndef _NETINET_IP_ENCAP_H_
#define _NETINET_IP_ENCAP_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE

struct encaptab {
	LIST_ENTRY(encaptab) chain;
	int af;
	int proto;			
	struct sockaddr_storage src;	
	struct sockaddr_storage srcmask;
	struct sockaddr_storage dst;	
	struct sockaddr_storage dstmask;
	int (*func)(const struct mbuf *, int, int, void *);
	const struct protosw *psw;	
	void *arg;			
};

void	encap_init(void) __attribute__((section("__TEXT, initcode")));
void	encap4_input(struct mbuf *, int);
int	encap6_input(struct mbuf **, int *, int);
const struct encaptab *encap_attach(int, int, const struct sockaddr *,
	const struct sockaddr *, const struct sockaddr *,
	const struct sockaddr *, const struct protosw *, void *);
const struct encaptab *encap_attach_func(int, int,
	int (*)(const struct mbuf *, int, int, void *),
	const struct protosw *, void *);
int	encap_detach(const struct encaptab *);
void	*encap_getarg(struct mbuf *);
#endif 

#endif 
