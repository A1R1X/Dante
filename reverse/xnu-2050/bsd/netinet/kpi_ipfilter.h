

#ifndef __KPI_IPFILTER__
#define __KPI_IPFILTER__

#include <sys/kernel_types.h>

struct ipf_pktopts {
	u_int32_t			ippo_flags;
	ifnet_t				ippo_mcast_ifnet;
	int				ippo_mcast_loop;
	u_int8_t			ippo_mcast_ttl;
};
#define IPPOF_MCAST_OPTS	0x1
#ifdef PRIVATE
#define IPPOF_BOUND_IF		0x2
#define IPPOF_NO_IFT_CELLULAR	0x4
#define IPPOF_SELECT_SRCIF	0x8
#define IPPOF_BOUND_SRCADDR	0x10
#define IPPOF_SHIFT_IFSCOPE	16
#endif 

typedef struct ipf_pktopts *ipf_pktopts_t;

__BEGIN_DECLS

typedef	errno_t (*ipf_input_func)(void *cookie, mbuf_t *data, int offset,
    u_int8_t protocol);

typedef	errno_t (*ipf_output_func)(void *cookie, mbuf_t *data,
    ipf_pktopts_t options);

typedef	void (*ipf_detach_func)(void *cookie);

struct ipf_filter {
	void		*cookie;
	const char	*name;
	ipf_input_func	ipf_input;
	ipf_output_func	ipf_output;
	ipf_detach_func	ipf_detach;
};

struct opaque_ipfilter;
typedef	struct opaque_ipfilter *ipfilter_t;

extern errno_t ipf_addv4(const struct ipf_filter *filter,
    ipfilter_t *filter_ref);

extern errno_t ipf_addv6(const struct ipf_filter *filter,
    ipfilter_t *filter_ref);

extern errno_t ipf_remove(ipfilter_t filter_ref);

extern errno_t ipf_inject_input(mbuf_t data, ipfilter_t filter_ref);

extern errno_t ipf_inject_output(mbuf_t data, ipfilter_t filter_ref,
    ipf_pktopts_t options);

__END_DECLS
#endif 
