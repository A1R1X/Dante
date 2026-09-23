

#include <sys/appleapiopts.h>

#include <sys/callout.h>

#ifdef KERNEL_PRIVATE
struct rr_prefix {
	struct ifprefix	rp_ifpr;
	LIST_ENTRY(rr_prefix) rp_entry;
	LIST_HEAD(rp_addrhead, rp_addr) rp_addrhead;
	struct sockaddr_in6 rp_prefix;	
	u_int32_t rp_vltime;	
	u_int32_t rp_pltime;	
	time_t rp_expire;	
	time_t rp_preferred;	
	struct in6_prflags rp_flags;
	u_char	rp_origin; 
	struct	rp_stateflags {
		
		u_char addmark : 1;
		u_char delmark : 1; 
	} rp_stateflags;
};

#define rp_type		rp_ifpr.ifpr_type
#define rp_ifp		rp_ifpr.ifpr_ifp
#define rp_plen		rp_ifpr.ifpr_plen

#define rp_raf		rp_flags.prf_ra
#define rp_raf_onlink		rp_flags.prf_ra.onlink
#define rp_raf_auto		rp_flags.prf_ra.autonomous

#define rp_statef_addmark	rp_stateflags.addmark
#define rp_statef_delmark	rp_stateflags.delmark

#define rp_rrf		rp_flags.prf_rr
#define rp_rrf_decrvalid	rp_flags.prf_rr.decrvalid
#define rp_rrf_decrprefd	rp_flags.prf_rr.decrprefd

struct rp_addr {
	LIST_ENTRY(rp_addr)	ra_entry;
	struct in6_addr		ra_ifid;
	struct in6_ifaddr	*ra_addr;
	struct ra_flags {
		u_char anycast : 1;
	} ra_flags;
};

#define ifpr2rp(ifpr)	((struct rr_prefix *)(ifpr))
#define rp2ifpr(rp)	((struct ifprefix *)(rp))

#define RP_IN6(rp)	(&(rp)->rp_prefix.sin6_addr)

#define RR_INFINITE_LIFETIME		0xffffffff

LIST_HEAD(rr_prhead, rr_prefix);

extern struct rr_prhead rr_prefix;

int delete_each_prefix (struct rr_prefix *rpp, u_char origin);

#endif 
