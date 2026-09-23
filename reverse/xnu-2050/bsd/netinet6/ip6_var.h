

#ifndef _NETINET6_IP6_VAR_H_
#define _NETINET6_IP6_VAR_H_
#include <sys/appleapiopts.h>

#ifdef XNU_KERNEL_PRIVATE

struct	ip6q {
	struct ip6asfrag *ip6q_down;
	struct ip6asfrag *ip6q_up;
	u_int32_t	ip6q_ident;
	u_int8_t	ip6q_nxt;
	u_int8_t	ip6q_ecn;
	u_int8_t	ip6q_ttl;
	struct in6_addr ip6q_src, ip6q_dst;
	struct ip6q	*ip6q_next;
	struct ip6q	*ip6q_prev;
	int		ip6q_unfrglen;	
#if notyet
	u_char	*ip6q_nxtp;
#endif
	int		ip6q_nfrag;	
};

struct	ip6asfrag {
	struct ip6asfrag *ip6af_down;
	struct ip6asfrag *ip6af_up;
	struct mbuf	*ip6af_m;
	int		ip6af_offset;	
	int		ip6af_frglen;	
	int		ip6af_off;	
	u_int16_t	ip6af_mff;	
};

#define IP6_REASS_MBUF(ip6af) (*(struct mbuf **)&((ip6af)->ip6af_m))

struct	ip6_moptions {
	decl_lck_mtx_data(, im6o_lock);
	uint32_t im6o_refcnt;		
	uint32_t im6o_debug;		
	struct	ifnet *im6o_multicast_ifp; 
	u_char	im6o_multicast_hlim;	
	u_char	im6o_multicast_loop;	
	u_short	im6o_num_memberships;	
	u_short	im6o_max_memberships;	
	struct	in6_multi **im6o_membership;	
	struct	in6_mfilter *im6o_mfilters;	
	void (*im6o_trace)		
	    (struct ip6_moptions *, int);
};

#define	IM6O_LOCK_ASSERT_HELD(_im6o)					\
	lck_mtx_assert(&(_im6o)->im6o_lock, LCK_MTX_ASSERT_OWNED)

#define	IM6O_LOCK_ASSERT_NOTHELD(_im6o)					\
	lck_mtx_assert(&(_im6o)->im6o_lock, LCK_MTX_ASSERT_NOTOWNED)

#define	IM6O_LOCK(_im6o)						\
	lck_mtx_lock(&(_im6o)->im6o_lock)

#define	IM6O_LOCK_SPIN(_im6o)						\
	lck_mtx_lock_spin(&(_im6o)->im6o_lock)

#define	IM6O_CONVERT_LOCK(_im6o) do {					\
	IM6O_LOCK_ASSERT_HELD(_im6o);					\
	lck_mtx_convert_spin(&(_im6o)->im6o_lock);			\
} while (0)

#define	IM6O_UNLOCK(_im6o)						\
	lck_mtx_unlock(&(_im6o)->im6o_lock)

#define	IM6O_ADDREF(_im6o)						\
	im6o_addref(_im6o, 0)

#define	IM6O_ADDREF_LOCKED(_im6o)					\
	im6o_addref(_im6o, 1)

#define	IM6O_REMREF(_im6o)						\
	im6o_remref(_im6o)

struct ip6_exthdrs {
	struct mbuf *ip6e_ip6;
	struct mbuf *ip6e_hbh;
	struct mbuf *ip6e_dest1;
	struct mbuf *ip6e_rthdr;
	struct mbuf *ip6e_dest2;
};

struct	ip6po_rhinfo {
	struct	ip6_rthdr *ip6po_rhi_rthdr; 
	struct	route_in6 ip6po_rhi_route; 
};
#define ip6po_rthdr	ip6po_rhinfo.ip6po_rhi_rthdr
#define ip6po_route	ip6po_rhinfo.ip6po_rhi_route

struct	ip6po_nhinfo {
	struct	sockaddr *ip6po_nhi_nexthop;
	struct	route_in6 ip6po_nhi_route; 
};
#define ip6po_nexthop	ip6po_nhinfo.ip6po_nhi_nexthop
#define ip6po_nextroute	ip6po_nhinfo.ip6po_nhi_route

struct	ip6_pktopts {
	struct	mbuf *ip6po_m;	
	int	ip6po_hlim;	

	
	struct	in6_pktinfo *ip6po_pktinfo;

	
	struct	ip6po_nhinfo ip6po_nhinfo;

	struct	ip6_hbh *ip6po_hbh; 

	
	struct	ip6_dest *ip6po_dest1;

	
	struct	ip6po_rhinfo ip6po_rhinfo;

	
	struct	ip6_dest *ip6po_dest2;

	int	ip6po_tclass;	

	int	ip6po_minmtu;  
#define IP6PO_MINMTU_MCASTONLY	-1 
#define IP6PO_MINMTU_DISABLE	 0 
#define IP6PO_MINMTU_ALL	 1 

	int	ip6po_prefer_tempaddr;  

#define IP6PO_TEMPADDR_SYSTEM	-1 
#define IP6PO_TEMPADDR_NOTPREFER 0 
#define IP6PO_TEMPADDR_PREFER	 1 

	int ip6po_flags;
#if 0	
#define IP6PO_REACHCONF	0x01	
#define IP6PO_MINMTU	0x02	
#endif
#define IP6PO_DONTFRAG	0x04	
#define IP6PO_USECOA	0x08	
};

#endif 

struct	ip6stat {
	u_quad_t ip6s_total;		
	u_quad_t ip6s_tooshort;		
	u_quad_t ip6s_toosmall;		
	u_quad_t ip6s_fragments;	
	u_quad_t ip6s_fragdropped;	
	u_quad_t ip6s_fragtimeout;	
	u_quad_t ip6s_fragoverflow;	
	u_quad_t ip6s_forward;		
	u_quad_t ip6s_cantforward;	
	u_quad_t ip6s_redirectsent;	
	u_quad_t ip6s_delivered;	
	u_quad_t ip6s_localout;		
	u_quad_t ip6s_odropped;		
	u_quad_t ip6s_reassembled;	
	u_quad_t ip6s_fragmented;	
	u_quad_t ip6s_ofragments;	
	u_quad_t ip6s_cantfrag;		
	u_quad_t ip6s_badoptions;	
	u_quad_t ip6s_noroute;		
	u_quad_t ip6s_badvers;		
	u_quad_t ip6s_rawout;		
	u_quad_t ip6s_badscope;		
	u_quad_t ip6s_notmember;	
	u_quad_t ip6s_nxthist[256];	
	u_quad_t ip6s_m1;		
	u_quad_t ip6s_m2m[32];		
	u_quad_t ip6s_mext1;		
	u_quad_t ip6s_mext2m;		
	u_quad_t ip6s_exthdrtoolong;	
	u_quad_t ip6s_nogif;		
	u_quad_t ip6s_toomanyhdr;	

	

	
	u_quad_t ip6s_sources_none;
	
	u_quad_t ip6s_sources_sameif[16];
	
	u_quad_t ip6s_sources_otherif[16];
	

	u_quad_t ip6s_sources_samescope[16];
	

	u_quad_t ip6s_sources_otherscope[16];
	
	u_quad_t ip6s_sources_deprecated[16];

	u_quad_t ip6s_forward_cachehit;
	u_quad_t ip6s_forward_cachemiss;

	
	u_quad_t ip6s_sources_rule[16];
#ifdef PRIVATE
	u_quad_t ip6s_pktdropcntrl;	
#endif 
};

#ifdef KERNEL_PRIVATE
#ifdef KERNEL

struct ip6aux {
	u_int32_t ip6a_flags;
#define IP6A_SWAP	0x01		
#define IP6A_HASEEN	0x02		
#define IP6A_BRUID	0x04		
#define IP6A_RTALERTSEEN 0x08		

	
	struct in6_addr ip6a_careof;	
	struct in6_addr ip6a_home;	
	u_int16_t	ip6a_bruid;	

	
	struct in6_ifaddr *ip6a_dstia6;	

	
	u_int16_t ip6a_rtalert;		

	

};

#define	IPV6_UNSPECSRC		0x01	
#define	IPV6_FORWARDING		0x02	
#define	IPV6_MINMTU		0x04	
#define	IPV6_FLAG_NOSRCIFSEL	0x80	
#define	IPV6_OUTARGS		0x100	

#ifdef XNU_KERNEL_PRIVATE
#define IP6_HDR_ALIGNED_P(_ip6)	((((uintptr_t)(_ip6)) & ((uintptr_t)3)) == 0)

#if defined(__i386__) || defined(__x86_64__)
#define	IP6_HDR_STRICT_ALIGNMENT_CHECK(_ip6) do { } while (0)
#else 
#define	IP6_HDR_STRICT_ALIGNMENT_CHECK(_ip6) do {			\
	if (!IP_HDR_ALIGNED_P(_ip6)) {					\
		panic_plain("\n%s: Unaligned IPv6 header %p\n",		\
		    __func__, _ip6);					\
	}								\
} while (0)
#endif 
#endif 

#include <net/flowadv.h>

struct ip6_out_args {
	unsigned int	ip6oa_boundif;	
	struct flowadv	ip6oa_flowadv;	
	u_int32_t	ip6oa_flags;	
#define	IP6OAF_SELECT_SRCIF	0x00000001	
#define	IP6OAF_BOUND_IF		0x00000002	
#define	IP6OAF_BOUND_SRCADDR	0x00000004	
#define	IP6OAF_NO_CELLULAR	0x00000010	
};

extern struct	ip6stat ip6stat;	
extern u_int32_t ip6_id; 		
extern int	ip6_defhlim;		
extern int	ip6_defmcasthlim;	
extern int	ip6_forwarding;		
extern int	ip6_forward_srcrt;	
extern int	ip6_gif_hlim;		
extern int	ip6_use_deprecated;	
extern int	ip6_rr_prune;		

extern int	ip6_mcast_pmtu;		
#define ip6_mapped_addr_on      (!ip6_v6only)
extern int	ip6_v6only;

extern int	ip6_neighborgcthresh;	
extern int	ip6_maxifprefixes;	
extern int	ip6_maxifdefrouters;	
extern int	ip6_maxdynroutes;	
#if MROUTING
extern struct socket *ip6_mrouter; 	
#endif
extern int	ip6_sendredirects;	
extern int	ip6_maxfragpackets; 
extern int	ip6_maxfrags;	
extern int	ip6_sourcecheck;	
extern int	ip6_sourcecheck_interval; 
extern int	ip6_accept_rtadv;	
extern int	ip6_log_interval;
extern time_t	ip6_log_time;
extern int	ip6_hdrnestlimit; 
extern int	ip6_dad_count;		
extern int	ip6_only_allow_rfc4193_prefix;	

extern u_int32_t ip6_flow_seq;
extern int ip6_auto_flowlabel;
extern int ip6_auto_linklocal;

extern int   ip6_anonportmin;		
extern int   ip6_anonportmax;		
extern int   ip6_lowportmin;		
extern int   ip6_lowportmax;		

extern int	ip6_use_tempaddr; 
extern int	ip6_prefer_tempaddr; 

extern int	ip6_use_defzone; 

extern struct	pr_usrreqs rip6_usrreqs;
extern struct   pr_usrreqs icmp6_dgram_usrreqs;

extern int	ip6_doscopedroute;
extern int	ip6_restrictrecvif;

struct sockopt;

struct inpcb;

int	icmp6_ctloutput(struct socket *, struct sockopt *);
int	icmp6_dgram_ctloutput(struct socket *, struct sockopt *);
int 	icmp6_dgram_send(struct socket *, int , struct mbuf *, struct sockaddr *, struct mbuf *, struct proc *);
int 	icmp6_dgram_attach(struct socket *, int , struct proc *);

struct in6_ifaddr;
void	ip6_init(void);
void	ip6_input(struct mbuf *);
struct in6_ifaddr *ip6_getdstifaddr(struct mbuf *);
void	ip6_freepcbopts(struct ip6_pktopts *);
int	ip6_unknown_opt(u_int8_t *, struct mbuf *, int);
char *	ip6_get_prevhdr(struct mbuf *, int);
int	ip6_nexthdr(struct mbuf *, int, int, int *);
int	ip6_lasthdr(struct mbuf *, int, int, int *);

extern void ip6_moptions_init(void);
extern struct ip6_moptions *ip6_allocmoptions(int);
extern void im6o_addref(struct ip6_moptions *, int);
extern void im6o_remref(struct ip6_moptions *);

struct ip6aux *ip6_addaux(struct mbuf *);
struct ip6aux *ip6_findaux(struct mbuf *);
void	ip6_delaux(struct mbuf *);
extern void ip6_destroyaux(struct ip6aux *);
extern void ip6_copyaux(struct ip6aux *, struct ip6aux *);

int	ip6_mforward(struct ip6_hdr *, struct ifnet *, struct mbuf *);
int	ip6_process_hopopts(struct mbuf *, u_int8_t *, int, u_int32_t *,
				 u_int32_t *);
struct mbuf	**ip6_savecontrol_v4(struct inpcb *, struct mbuf *,
	    struct mbuf **, int *);
int	ip6_savecontrol(struct inpcb *, struct mbuf *, struct mbuf **);
struct mbuf *ip6_forward(struct mbuf *, struct route_in6 *, int);
void	ip6_notify_pmtu __P((struct inpcb *, struct sockaddr_in6 *,
			     u_int32_t *));
void	ip6_mloopback(struct ifnet *, struct mbuf *, struct sockaddr_in6 *);
int	ip6_output(struct mbuf *, struct ip6_pktopts *, struct route_in6 *,
	    int, struct ip6_moptions *, struct ifnet **, struct ip6_out_args *);
int	ip6_output_list(struct mbuf *, int, struct ip6_pktopts *,
	    struct route_in6 *, int, struct ip6_moptions *, struct ifnet **,
	    struct ip6_out_args *);
int	ip6_ctloutput(struct socket *, struct sockopt *sopt);
void	ip6_initpktopts(struct ip6_pktopts *);
int	ip6_setpktoptions(struct mbuf *, struct ip6_pktopts *, int, int);
void	ip6_clearpktopts(struct ip6_pktopts *, int);
struct ip6_pktopts *ip6_copypktopts(struct ip6_pktopts *, int);
int	ip6_optlen(struct inpcb *);

int	route6_input(struct mbuf **, int *, int);

void	frag6_init(void);
int	frag6_input(struct mbuf **, int *, int);
void	frag6_slowtimo(void);
void	frag6_drain(void);

int	rip6_input(struct mbuf **, int *, int);
void	rip6_ctlinput(int, struct sockaddr *, void *);
int	rip6_ctloutput(struct socket *so, struct sockopt *sopt);
int	rip6_output(struct mbuf *, struct socket *, struct sockaddr_in6 *, struct mbuf *, int);

int	dest6_input(struct mbuf **, int *, int);
extern struct in6_addr *in6_selectsrc(struct sockaddr_in6 *,
	    struct ip6_pktopts *, struct inpcb *, struct route_in6 *,
	    struct ifnet **, struct in6_addr *, unsigned int, int *);
extern struct in6_addrpolicy *
	in6_addrsel_lookup_policy(struct sockaddr_in6 *);
int in6_selectroute(struct sockaddr_in6 *, struct sockaddr_in6 *,
	struct ip6_pktopts *, struct ip6_moptions *, struct route_in6 *,
	struct ifnet **, struct rtentry **, int, const struct ip6_out_args *);
int ip6_setpktopts(struct mbuf *control, struct ip6_pktopts *opt, struct ip6_pktopts *stickyopt, int uproto);
u_int32_t ip6_randomid(void);
u_int32_t ip6_randomflowlabel(void);

#endif 
#endif 

#endif 
