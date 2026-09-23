

#ifndef __KPI_IPFILTER_VAR__
#define __KPI_IPFILTER_VAR__

#include <sys/appleapiopts.h>
#include <netinet/kpi_ipfilter.h>

#ifdef KERNEL_PRIVATE

#include <sys/queue.h>

struct ipfilter {
	TAILQ_ENTRY(ipfilter)	ipf_link;
	struct ipf_filter	ipf_filter;
	struct ipfilter_list	*ipf_head;
	TAILQ_ENTRY(ipfilter)	ipf_tbr;
};
TAILQ_HEAD(ipfilter_list, ipfilter);

extern struct ipfilter_list	ipv6_filters;
extern struct ipfilter_list	ipv4_filters;

extern ipfilter_t ipf_get_inject_filter(struct mbuf *m);
extern void ipf_ref(void);
extern void ipf_unref(void);
extern int ipf_init(void);
extern void ip_proto_dispatch_in(struct mbuf *m, int hlen, u_int8_t proto,
    ipfilter_t ipfref);

#endif 

#endif 
