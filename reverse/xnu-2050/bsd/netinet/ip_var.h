

#ifndef _NETINET_IP_VAR_H_
#define	_NETINET_IP_VAR_H_
#include <sys/appleapiopts.h>

struct ipovly {
	u_char	ih_x1[9];		
	u_char	ih_pr;			
	u_short	ih_len;			
	struct	in_addr ih_src;		
	struct	in_addr ih_dst;		
};

#ifdef KERNEL_PRIVATE
#if CONFIG_MACF_NET
struct label;
#endif

struct ipq {
	struct	ipq *next,*prev;	
	u_char	ipq_ttl;		
	u_char	ipq_p;			
	u_short	ipq_id;			
	struct mbuf *ipq_frags;		
	struct	in_addr ipq_src,ipq_dst;
	u_int32_t	ipq_nfrags;
	TAILQ_ENTRY(ipq) ipq_list;
#if CONFIG_MACF_NET
	struct label *ipq_label;	
#endif
#if IPDIVERT
#ifdef IPDIVERT_44
	u_int32_t ipq_div_info;		
#else
	u_int16_t ipq_divert;		
#endif
	u_int16_t ipq_div_cookie;	
#endif
};

#endif 
#define MAX_IPOPTLEN	40
#ifdef XNU_KERNEL_PRIVATE

struct ipoption {
	struct	in_addr ipopt_dst;	
	char	ipopt_list[MAX_IPOPTLEN];	
};

struct ip_moptions {
	decl_lck_mtx_data(, imo_lock);
	uint32_t imo_refcnt;		
	uint32_t imo_debug;		
	struct	ifnet *imo_multicast_ifp; 
	u_char	imo_multicast_ttl;	
	u_char	imo_multicast_loop;	
	u_short	imo_num_memberships;	
	u_short	imo_max_memberships;	
	struct	in_multi **imo_membership;	
	struct	in_mfilter *imo_mfilters;	
	u_int32_t imo_multicast_vif;	
	struct	in_addr imo_multicast_addr; 
	void (*imo_trace)		
	    (struct ip_moptions *, int);
};

#define	IMO_LOCK_ASSERT_HELD(_imo)					\
	lck_mtx_assert(&(_imo)->imo_lock, LCK_MTX_ASSERT_OWNED)

#define	IMO_LOCK_ASSERT_NOTHELD(_imo)					\
	lck_mtx_assert(&(_imo)->imo_lock, LCK_MTX_ASSERT_NOTOWNED)

#define	IMO_LOCK(_imo)							\
	lck_mtx_lock(&(_imo)->imo_lock)

#define	IMO_LOCK_SPIN(_imo)						\
	lck_mtx_lock_spin(&(_imo)->imo_lock)

#define	IMO_CONVERT_LOCK(_imo) do {					\
	IMO_LOCK_ASSERT_HELD(_imo);					\
	lck_mtx_convert_spin(&(_imo)->imo_lock);			\
} while (0)

#define	IMO_UNLOCK(_imo)						\
	lck_mtx_unlock(&(_imo)->imo_lock)

#define	IMO_ADDREF(_imo)						\
	imo_addref(_imo, 0)

#define	IMO_ADDREF_LOCKED(_imo)						\
	imo_addref(_imo, 1)

#define	IMO_REMREF(_imo)						\
	imo_remref(_imo)

struct ip_fwd_tag {
	struct sockaddr_in *next_hop;	
};

#endif 

struct	ipstat {
	u_int32_t	ips_total;		
	u_int32_t	ips_badsum;		
	u_int32_t	ips_tooshort;		
	u_int32_t	ips_toosmall;		
	u_int32_t	ips_badhlen;		
	u_int32_t	ips_badlen;		
	u_int32_t	ips_fragments;		
	u_int32_t	ips_fragdropped;	
	u_int32_t	ips_fragtimeout;	
	u_int32_t	ips_forward;		
	u_int32_t	ips_fastforward;	
	u_int32_t	ips_cantforward;	
	u_int32_t	ips_redirectsent;	
	u_int32_t	ips_noproto;		
	u_int32_t	ips_delivered;		
	u_int32_t	ips_localout;		
	u_int32_t	ips_odropped;		
	u_int32_t	ips_reassembled;	
	u_int32_t	ips_fragmented;		
	u_int32_t	ips_ofragments;		
	u_int32_t	ips_cantfrag;		
	u_int32_t	ips_badoptions;		
	u_int32_t	ips_noroute;		
	u_int32_t	ips_badvers;		
	u_int32_t	ips_rawout;		
	u_int32_t	ips_toolong;		
	u_int32_t	ips_notmember;		
	u_int32_t	ips_nogif;		
	u_int32_t	ips_badaddr;		
#ifdef PRIVATE
	u_int32_t	ips_pktdropcntrl;		
#endif 
};

struct ip_linklocal_stat {
	u_int32_t	iplls_in_total;
	u_int32_t	iplls_in_badttl;
	u_int32_t	iplls_out_total;
	u_int32_t	iplls_out_badttl;
};

#ifdef KERNEL_PRIVATE

#define	IP_FORWARDING		0x1		
#define	IP_RAWOUTPUT		0x2		
#define	IP_NOIPSEC		0x4		
#define	IP_ROUTETOIF		SO_DONTROUTE	
#define	IP_ALLOWBROADCAST	SO_BROADCAST	
#define	IP_OUTARGS		0x100		

#ifdef XNU_KERNEL_PRIVATE
#define IP_HDR_ALIGNED_P(_ip)	((((uintptr_t)(_ip)) & ((uintptr_t)3)) == 0)

#if defined(__i386__) || defined(__x86_64__)
#define	IP_HDR_STRICT_ALIGNMENT_CHECK(_ip) do { } while (0)
#else 
#define	IP_HDR_STRICT_ALIGNMENT_CHECK(_ip) do {				\
	if (!IP_HDR_ALIGNED_P(_ip)) {					\
		panic_plain("\n%s: Unaligned IP header %p\n",		\
		    __func__, _ip);					\
	}								\
} while (0)
#endif 
#endif 

struct ip;
struct inpcb;
struct route;
struct sockopt;

#include <net/flowadv.h>

struct ip_out_args {
	unsigned int	ipoa_boundif;	
	struct flowadv	ipoa_flowadv;	
	u_int32_t	ipoa_flags;	
#define	IPOAF_SELECT_SRCIF	0x00000001	
#define	IPOAF_BOUND_IF		0x00000002	
#define	IPOAF_BOUND_SRCADDR	0x00000004	
#define	IPOAF_NO_CELLULAR	0x00000010	
};

extern struct	ipstat	ipstat;
#if !defined(RANDOM_IP_ID) || RANDOM_IP_ID == 0
extern u_short	ip_id;				
#endif
extern int	ip_defttl;			
extern int	ipforwarding;			
extern struct protosw *ip_protox[];
extern struct socket *ip_rsvpd;	
extern struct socket *ip_mrouter; 
extern int	(*legal_vif_num)(int);
extern u_int32_t	(*ip_mcast_src)(int);
extern int rsvp_on;
extern struct	pr_usrreqs rip_usrreqs;
extern int	ip_doscopedroute;
extern int	ip_restrictrecvif;

extern void ip_moptions_init(void);
extern struct ip_moptions *ip_allocmoptions(int);
extern int inp_getmoptions(struct inpcb *, struct sockopt *);
extern int inp_setmoptions(struct inpcb *, struct sockopt *);
extern void imo_addref(struct ip_moptions *, int);
extern void imo_remref(struct ip_moptions *);

int	 ip_ctloutput(struct socket *, struct sockopt *sopt);
void	 ip_drain(void);
void	 ip_init(void) __attribute__((section("__TEXT, initcode")));
extern int	 (*ip_mforward)(struct ip *, struct ifnet *, struct mbuf *,
			  struct ip_moptions *);
extern int ip_output(struct mbuf *, struct mbuf *, struct route *, int,
    struct ip_moptions *, struct ip_out_args *);
extern int ip_output_list(struct mbuf *, int, struct mbuf *, struct route *,
    int, struct ip_moptions *, struct ip_out_args *);
struct in_ifaddr *ip_rtaddr(struct in_addr);
int	 ip_savecontrol(struct inpcb *, struct mbuf **, struct ip *,
		struct mbuf *);
void	 ip_slowtimo(void);
struct mbuf *
	 ip_srcroute(void);
void	 ip_stripoptions(struct mbuf *, struct mbuf *);
#if RANDOM_IP_ID
u_int16_t	
	 ip_randomid(void);
#endif
int	rip_ctloutput(struct socket *, struct sockopt *);
void	rip_ctlinput(int, struct sockaddr *, void *);
void	rip_init(void) __attribute__((section("__TEXT, initcode")));
void	rip_input(struct mbuf *, int);
int	rip_output(struct mbuf *, struct socket *, u_int32_t, struct mbuf *);
int	rip_unlock(struct socket *, int, void *);
void	ipip_input(struct mbuf *, int);
void	rsvp_input(struct mbuf *, int);
int	ip_rsvp_init(struct socket *);
int	ip_rsvp_done(void);
int	ip_rsvp_vif_init(struct socket *, struct sockopt *);
int	ip_rsvp_vif_done(struct socket *, struct sockopt *);
void	ip_rsvp_force_done(struct socket *);
void	ip_proto_dispatch_in_wrapper(struct mbuf *, int, u_int8_t);
void	in_delayed_cksum(struct mbuf *m);

extern void tcp_in_cksum_stats(u_int32_t);
extern void tcp_out_cksum_stats(u_int32_t);

extern void udp_in_cksum_stats(u_int32_t);
extern void udp_out_cksum_stats(u_int32_t);

int rip_send(struct socket *, int , struct mbuf *, struct sockaddr *, 
			struct mbuf *, struct proc *);

extern int ip_fragment(struct mbuf *, struct ifnet *, unsigned long, int);

#endif 
#endif 
