

#ifndef _NETINET_IN_PCB_H_
#define _NETINET_IN_PCB_H_
#include <sys/appleapiopts.h>

#include <sys/types.h>
#include <sys/queue.h>
#ifdef KERNEL_PRIVATE
#ifdef BSD_KERNEL_PRIVATE
#include <sys/tree.h>
#endif 
#include <kern/locks.h>
#endif 

#include <netinet6/ipsec.h> 

#ifdef KERNEL_PRIVATE

#define	in6pcb		inpcb	
#define	in6p_sp		inp_sp	
#endif	

#ifdef BSD_KERNEL_PRIVATE

LIST_HEAD(inpcbhead, inpcb);
LIST_HEAD(inpcbporthead, inpcbport);
#endif 

typedef	u_quad_t	inp_gen_t;

struct in_addr_4in6 {
	u_int32_t	ia46_pad32[3];
	struct	in_addr	ia46_addr4;
};

#ifdef KERNEL_PRIVATE 

struct	icmp6_filter;
#if CONFIG_MACF_NET
struct	label;
#endif
struct ifnet;

struct inp_stat {
	u_int64_t	rxpackets;
	u_int64_t	rxbytes;
	u_int64_t	txpackets;
	u_int64_t	txbytes;
};

struct inpcb {
	LIST_ENTRY(inpcb) inp_hash;	
	int		inp_wantcnt;	
	int		inp_state;	
	u_short	inp_fport;		
	u_short	inp_lport;		
	LIST_ENTRY(inpcb) inp_list;	
	void	*inp_ppcb;		
	struct	inpcbinfo *inp_pcbinfo;	
	struct	socket *inp_socket;	
	u_int32_t nat_cookie;		
	LIST_ENTRY(inpcb) inp_portlist;	
	RB_ENTRY(inpcb) infc_link;	
	struct	inpcbport *inp_phd;	
	inp_gen_t inp_gencnt;		
	u_int32_t inp_flags;		
	u_int32_t inp_flags2;		
	u_int32_t inp_flow;

	u_char	inp_sndinprog_cnt;	
	u_char	inp_vflag;		

	u_char inp_ip_ttl;		
	u_char inp_ip_p;		
	
	union {
		
		struct	in_addr_4in6 inp46_foreign;
		struct	in6_addr inp6_foreign;
	} inp_dependfaddr;
	union {
		
		struct	in_addr_4in6 inp46_local;
		struct	in6_addr inp6_local;
	} inp_dependladdr;
	union {
		
		struct	route inp4_route;
		struct	route_in6 inp6_route;
	} inp_dependroute;
	struct {
		
		u_char inp4_ip_tos;
		
		struct mbuf *inp4_options;
		
		struct ip_moptions *inp4_moptions;
	} inp_depend4;
	struct {
		
		struct mbuf *inp6_options;
		u_int8_t	inp6_hlim;
		u_int8_t	unused_uint8_1;
		ushort	unused_uint16_1;
		
		struct	ip6_pktopts *inp6_outputopts;
		
		struct	ip6_moptions *inp6_moptions;
		
		struct	icmp6_filter *inp6_icmp6filt;
		
		int	inp6_cksum;
		u_short	inp6_ifindex;
		short	inp6_hops;
	} inp_depend6;

	int	hash_element;           
	caddr_t inp_saved_ppcb;		
	struct inpcbpolicy *inp_sp;
	decl_lck_mtx_data( ,inpcb_mtx);	
	struct ifnet *inp_boundifp;	
	struct ifnet *inp_last_outifp;	
	u_int32_t inp_reserved[2];	
	u_int32_t inp_flowhash;		

#if CONFIG_MACF_NET
	struct label *inp_label;	
#endif
	struct inp_stat	*inp_stat;
	u_int8_t inp_stat_store[sizeof(struct inp_stat) + sizeof(u_int64_t)];
};

#endif 

#pragma pack(4)

#if defined(__LP64__)
struct _inpcb_list_entry {
    u_int32_t	le_next;
    u_int32_t	le_prev;
};
#define _INPCB_PTR(x)		u_int32_t
#define _INPCB_LIST_ENTRY(x)	struct _inpcb_list_entry
#else
#define _INPCB_PTR(x)		x
#define _INPCB_LIST_ENTRY(x)	LIST_ENTRY(x)	
#endif

#ifdef KERNEL_PRIVATE
struct inpcb_compat {
#else
struct inpcbinfo;
struct inpcbport;
struct mbuf;
struct ip6_pktopts;
struct ip6_moptions;
struct icmp6_filter;
struct inpcbpolicy;

struct inpcb {
#endif 
	_INPCB_LIST_ENTRY(inpcb) inp_hash;	
	struct	in_addr reserved1;	
	struct	in_addr reserved2; 
	u_short	inp_fport;		
	u_short	inp_lport;		
	_INPCB_LIST_ENTRY(inpcb) inp_list;	
	_INPCB_PTR(caddr_t)	inp_ppcb;	
	_INPCB_PTR(struct inpcbinfo *)	inp_pcbinfo;	
	_INPCB_PTR(void *)	inp_socket;	
	u_char	nat_owner;		
	u_int32_t nat_cookie;		
	_INPCB_LIST_ENTRY(inpcb) inp_portlist;	
	_INPCB_PTR(struct inpcbport *)	inp_phd;		
	inp_gen_t inp_gencnt;		
	int	inp_flags;		
	u_int32_t inp_flow;

	u_char	inp_vflag;

	u_char inp_ip_ttl;		
	u_char inp_ip_p;		
	
	union {
		
		struct	in_addr_4in6 inp46_foreign;
		struct	in6_addr inp6_foreign;
	} inp_dependfaddr;
	union {
		
		struct	in_addr_4in6 inp46_local;
		struct	in6_addr inp6_local;
	} inp_dependladdr;
	union {
		
		u_char	inp4_route[20];
		u_char	inp6_route[32];
	} inp_dependroute;
	struct {
		
		u_char inp4_ip_tos;
		
		_INPCB_PTR(struct mbuf *) inp4_options;
		
		_INPCB_PTR(struct ip_moptions *) inp4_moptions;
	} inp_depend4;

	struct {
		
		_INPCB_PTR(struct mbuf *)	inp6_options;
		u_int8_t	inp6_hlim;
		u_int8_t	unused_uint8_1;
		ushort	unused_uint16_1;
		
		_INPCB_PTR(struct ip6_pktopts *)	inp6_outputopts;
		
		_INPCB_PTR(struct ip6_moptions *)	inp6_moptions;
		
		_INPCB_PTR(struct icmp6_filter *)	inp6_icmp6filt;
		
		int	inp6_cksum;
		u_short	inp6_ifindex;
		short	inp6_hops;
	} inp_depend6;

	int	hash_element;           
	_INPCB_PTR(caddr_t)	inp_saved_ppcb;	
	_INPCB_PTR(struct inpcbpolicy *)	inp_sp;
	u_int32_t	reserved[3];	
};

struct	xinpcb {
	u_int32_t	xi_len;		
#ifdef KERNEL_PRIVATE
	struct	inpcb_compat xi_inp;
#else
	struct	inpcb xi_inp;
#endif
	struct	xsocket xi_socket;
	u_quad_t	xi_alignment_hack;
};

#if !CONFIG_EMBEDDED

struct inpcb64_list_entry {
    u_int64_t   le_next;
    u_int64_t   le_prev;
};

struct	xinpcb64 {
	u_int64_t		xi_len;		
	u_int64_t		xi_inpp;
	u_short 		inp_fport;	
	u_short			inp_lport;	
	struct inpcb64_list_entry	
				inp_list;	
	u_int64_t		inp_ppcb;	
	u_int64_t		inp_pcbinfo;	
	struct inpcb64_list_entry	
				inp_portlist;	
	u_int64_t		inp_phd;	
	inp_gen_t		inp_gencnt;	
	int			inp_flags;	
	u_int32_t		inp_flow;
	u_char			inp_vflag;
	u_char			inp_ip_ttl;	
	u_char			inp_ip_p;	
	union {					
			struct  in_addr_4in6	inp46_foreign;
			struct  in6_addr	inp6_foreign;
	}			inp_dependfaddr;
	union {					
			struct  in_addr_4in6	inp46_local;
			struct  in6_addr	inp6_local;
	}			inp_dependladdr;
	struct {
			u_char		inp4_ip_tos;	
	}			inp_depend4;
	struct {
			u_int8_t        inp6_hlim;
	int		inp6_cksum;
			u_short		inp6_ifindex;
			short   	inp6_hops;
	}			inp_depend6;
	struct  xsocket64       xi_socket;
	u_quad_t		xi_alignment_hack;
};

#endif 

#ifdef PRIVATE

struct xinpcb_list_entry {
    u_int64_t   le_next;
    u_int64_t   le_prev;
};

struct	xinpcb_n {
	u_int32_t		xi_len;		
	u_int32_t		xi_kind;		
	u_int64_t		xi_inpp;
	u_short 		inp_fport;	
	u_short			inp_lport;	
	u_int64_t		inp_ppcb;	
	inp_gen_t		inp_gencnt;	
	int				inp_flags;	
	u_int32_t		inp_flow;
	u_char			inp_vflag;
	u_char			inp_ip_ttl;	
	u_char			inp_ip_p;	
	union {					
		struct  in_addr_4in6	inp46_foreign;
		struct  in6_addr	inp6_foreign;
	}				inp_dependfaddr;
	union {					
		struct  in_addr_4in6	inp46_local;
		struct  in6_addr	inp6_local;
	}				inp_dependladdr;
	struct {
		u_char		inp4_ip_tos;	
	}				inp_depend4;
	struct {
		u_int8_t	inp6_hlim;
		int			inp6_cksum;
		u_short		inp6_ifindex;
		short		inp6_hops;
	}				inp_depend6;
	u_int32_t		inp_flowhash;
};

#endif 

struct	xinpgen {
	u_int32_t xig_len;	
	u_int	xig_count;	
	inp_gen_t xig_gen;	
	so_gen_t xig_sogen;	
};

#pragma pack()

#define INP_IPV4	0x1
#define INP_IPV6	0x2
#define	inp_faddr	inp_dependfaddr.inp46_foreign.ia46_addr4
#define	inp_laddr	inp_dependladdr.inp46_local.ia46_addr4
#define	in6p_faddr	inp_dependfaddr.inp6_foreign
#define	in6p_laddr	inp_dependladdr.inp6_local

#ifdef BSD_KERNEL_PRIVATE
#define	inp_route	inp_dependroute.inp4_route
#define	inp_ip_tos	inp_depend4.inp4_ip_tos
#define	inp_options	inp_depend4.inp4_options
#define	inp_moptions	inp_depend4.inp4_moptions
#define	in6p_route	inp_dependroute.inp6_route
#define	in6p_ip6_hlim	inp_depend6.inp6_hlim
#define	in6p_hops	inp_depend6.inp6_hops	
#define	in6p_ip6_nxt	inp_ip_p
#define	in6p_flowinfo	inp_flow
#define	in6p_vflag	inp_vflag
#define	in6p_options	inp_depend6.inp6_options
#define	in6p_outputopts	inp_depend6.inp6_outputopts
#define	in6p_moptions	inp_depend6.inp6_moptions
#define	in6p_icmp6filt	inp_depend6.inp6_icmp6filt
#define	in6p_cksum	inp_depend6.inp6_cksum
#define	in6p_ifindex	inp_depend6.inp6_ifindex
#define	in6p_flags	inp_flags  
#define	in6p_socket	inp_socket  
#endif 

#define	in6p_lport	inp_lport  
#define	in6p_fport	inp_fport  
#define	in6p_ppcb	inp_ppcb  

#ifdef BSD_KERNEL_PRIVATE
#define	in6p_state	inp_state
#define	in6p_wantcnt	inp_wantcnt
#define	in6p_last_outifp inp_last_outifp
#endif 

#ifdef BSD_KERNEL_PRIVATE
struct inpcbport {
	LIST_ENTRY(inpcbport) phd_hash;
	struct inpcbhead phd_pcblist;
	u_short phd_port;
};

struct inpcbinfo {		
	struct	inpcbhead *hashbase;
#ifdef __APPLE__
	u_int32_t hashsize; 		
#endif
	u_long	hashmask;		
	struct	inpcbporthead *porthashbase;
	u_long	porthashmask;		
	struct	inpcbhead *listhead;
	u_short	lastport;
	u_short	lastlow;
	u_short	lasthi;
	void   *ipi_zone; 		
	u_int	ipi_count;		
	u_quad_t ipi_gencnt;		
#ifdef __APPLE__
#ifdef _KERN_LOCKS_H_
	lck_attr_t	*mtx_attr;	
	lck_grp_t	*mtx_grp;	
	lck_grp_attr_t	*mtx_grp_attr;	
	lck_rw_t	*mtx;		
#else
	void	*mtx_attr;	
	void	*mtx_grp;	
	void	*mtx_grp_attr;	
	void	*mtx;		
#endif	
#endif
};

#define INP_PCBHASH(faddr, lport, fport, mask) \
	(((faddr) ^ ((faddr) >> 16) ^ ntohs((lport) ^ (fport))) & (mask))
#define INP_PCBPORTHASH(lport, mask) \
	(ntohs((lport)) & (mask))

#define INP_IS_FLOW_CONTROLLED(_inp_) ((_inp_)->inp_flags & INP_FLOW_CONTROLLED)
#define INP_IS_FLOW_SUSPENDED(_inp_) \
	(((_inp_)->inp_flags & INP_FLOW_SUSPENDED) || \
	((_inp_)->inp_socket->so_flags & SOF_SUSPENDED))
#define INP_WAIT_FOR_IF_FEEDBACK(_inp_) \
	(((_inp_)->inp_flags & (INP_FLOW_CONTROLLED | INP_FLOW_SUSPENDED)) != 0)

#endif 

#ifdef BSD_KERNEL_PRIVATE
#define	INP_RECVOPTS		0x01	
#define	INP_RECVRETOPTS		0x02	
#define	INP_RECVDSTADDR		0x04	
#define	INP_HDRINCL		0x08	
#define	INP_HIGHPORT		0x10	
#define	INP_LOWPORT		0x20	
#endif 
#define	INP_ANONPORT		0x40	
#ifdef BSD_KERNEL_PRIVATE
#define	INP_RECVIF		0x80	
#define	INP_MTUDISC		0x100	
#ifdef __APPLE__
#define INP_STRIPHDR		0x200	
#endif
#define  INP_RECV_ANYIF		0x400   
#endif 
#define  INP_INADDR_ANY 	0x800   

#ifdef BSD_KERNEL_PRIVATE
#define INP_RECVTTL		0x1000
#define	INP_UDP_NOCKSUM		0x2000	
#define	INP_BOUND_IF		0x4000	
#endif 

#define IN6P_IPV6_V6ONLY	0x8000 

#ifdef BSD_KERNEL_PRIVATE
#define	IN6P_PKTINFO		0x10000 
#define	IN6P_HOPLIMIT		0x20000 
#define	IN6P_HOPOPTS		0x40000 
#define	IN6P_DSTOPTS		0x80000 
#define	IN6P_RTHDR		0x100000 
#define	IN6P_RTHDRDSTOPTS	0x200000 
#define	IN6P_TCLASS		0x400000 
#define	IN6P_AUTOFLOWLABEL	0x800000 
#endif 

#define	IN6P_BINDV6ONLY		0x1000000 

#ifdef BSD_KERNEL_PRIVATE
#define	IN6P_RFC2292		0x2000000 
#define	IN6P_MTU		0x4000000 
#define	INP_PKTINFO		0x8000000 
#define INP_FLOW_SUSPENDED	0x10000000 
#define	INP_NO_IFT_CELLULAR	0x20000000 
#define INP_FLOW_CONTROLLED	0x40000000 
#define INP_FC_FEEDBACK	0x80000000 

#define	INP_CONTROLOPTS		(INP_RECVOPTS|INP_RECVRETOPTS|INP_RECVDSTADDR|\
				 INP_RECVIF|INP_RECVTTL|INP_PKTINFO|\
				 IN6P_PKTINFO|IN6P_HOPLIMIT|IN6P_HOPOPTS|\
				 IN6P_DSTOPTS|IN6P_RTHDR|IN6P_RTHDRDSTOPTS|\
				 IN6P_TCLASS|IN6P_RFC2292|IN6P_MTU)

#define	INP_UNMAPPABLEOPTS	(IN6P_HOPOPTS|IN6P_DSTOPTS|IN6P_RTHDR|\
				 IN6P_TCLASS|IN6P_AUTOFLOWLABEL)

 
#define	IN6P_HIGHPORT		INP_HIGHPORT
#define	IN6P_LOWPORT		INP_LOWPORT
#define	IN6P_ANONPORT		INP_ANONPORT
#define	IN6P_RECVIF		INP_RECVIF
#define	IN6P_MTUDISC		INP_MTUDISC
#define	IN6P_RECV_ANYIF		INP_RECV_ANYIF
#define	IN6P_CONTROLOPTS INP_CONTROLOPTS
#define	IN6P_NO_IFT_CELLULAR	INP_NO_IFT_CELLULAR

#define INP2_IN_FCTREE		0x2	
	

#define	INPLOOKUP_WILDCARD	1
#ifdef __APPLE__
#define INPCB_ALL_OWNERS	0xff
#define INPCB_NO_OWNER		0x0
#define INPCB_OWNED_BY_X	0x80
#define INPCB_MAX_IDS		7
#endif 
#endif 

#define	sotoinpcb(so)	((struct inpcb *)(so)->so_pcb)
#define	sotoin6pcb(so)	sotoinpcb(so) 

#ifdef BSD_KERNEL_PRIVATE
#define	INP_SOCKAF(so) so->so_proto->pr_domain->dom_family
#define	INP_SOCKTYPE(so) so->so_proto->pr_type

#define	INP_CHECK_SOCKAF(so, af) 	(INP_SOCKAF(so) == af)
#define	INP_CHECK_SOCKTYPE(so, type) 	(INP_SOCKTYPE(so) == type)

extern int	ipport_lowfirstauto;
extern int	ipport_lowlastauto;
extern int	ipport_firstauto;
extern int	ipport_lastauto;
#endif 

extern int	ipport_hifirstauto;
extern int	ipport_hilastauto;

struct sysctl_req;

#ifdef BSD_KERNEL_PRIVATE

#define INPCB_STATE_INUSE	0x1	
#define INPCB_STATE_CACHED	0x2	
#define INPCB_STATE_DEAD	0x3	

#define WNT_STOPUSING	0xffff	
#define WNT_ACQUIRE	0x1		
#define WNT_RELEASE	0x2		

extern void	in_losing(struct inpcb *);
extern void	in_rtchange(struct inpcb *, int);
extern int	in_pcballoc(struct socket *, struct inpcbinfo *, struct proc *);
extern int	in_pcbbind(struct inpcb *, struct sockaddr *, struct proc *);
extern int	in_pcbconnect(struct inpcb *, struct sockaddr *, struct proc *,
		    struct ifnet **);
extern void	in_pcbdetach(struct inpcb *);
extern void	in_pcbdispose (struct inpcb *);
extern void	in_pcbdisconnect(struct inpcb *);
extern int	in_pcbinshash(struct inpcb *, int);
extern int	in_pcbladdr(struct inpcb *, struct sockaddr *,
		    struct sockaddr_in *, struct ifnet **);
extern struct inpcb *in_pcblookup_local(struct inpcbinfo *, struct in_addr,
		    u_int, int);
extern struct inpcb *in_pcblookup_local_and_cleanup(struct inpcbinfo *,
		    struct in_addr, u_int, int);
extern struct inpcb *in_pcblookup_hash(struct inpcbinfo *, struct in_addr,
		    u_int, struct in_addr, u_int, int, struct ifnet *);
extern int	in_pcblookup_hash_exists(struct inpcbinfo *, struct in_addr,
		    u_int, struct in_addr, u_int, int, uid_t *, gid_t *, struct ifnet *);
extern void	in_pcbnotifyall(struct inpcbinfo *, struct in_addr, int,
		    void (*)(struct inpcb *, int));
extern void	in_pcbrehash(struct inpcb *);
extern int	in_setpeeraddr(struct socket *so, struct sockaddr **nam);
extern int	in_setsockaddr(struct socket *so, struct sockaddr **nam);
extern int	in_pcb_checkstate(struct inpcb *pcb, int mode, int locked);

extern void	in_pcbremlists(struct inpcb *inp);
extern void	inpcb_to_compat(struct inpcb *inp,
		    struct inpcb_compat *inp_compat);
#if !CONFIG_EMBEDDED
extern void	inpcb_to_xinpcb64(struct inpcb *inp,
		        struct xinpcb64 *xinp);
#endif
extern int get_pcblist_n(short , struct sysctl_req *, struct inpcbinfo *);
extern void inpcb_get_ports_used(unsigned int , uint8_t *, struct inpcbinfo *);

#define INPCB_OPPORTUNISTIC_THROTTLEON 0x0001
#define INPCB_OPPORTUNISTIC_SETCMD     0x0002
extern uint32_t inpcb_count_opportunistic(unsigned int , struct inpcbinfo *, u_int32_t);
extern void	inp_route_copyout(struct inpcb *, struct route *);
extern void	inp_route_copyin(struct inpcb *, struct route *);
extern int	inp_bindif(struct inpcb *, unsigned int);
extern int	inp_nocellular(struct inpcb *, unsigned int);
extern u_int32_t inp_calc_flowhash(struct inpcb *);
extern void	socket_flowadv_init(void);

#define INPFC_SOLOCKED	0x1
#define INPFC_REMOVE	0x2
extern struct inpcb *inp_fc_getinp(u_int32_t, u_int32_t);
extern void	inp_fc_feedback(struct inpcb *);
extern void	inp_reset_fc_state(struct inpcb *);
extern int	inp_set_fc_state(struct inpcb *, int advcode);
extern void	inp_fc_unthrottle_tcp(struct inpcb *);
extern int	inp_flush(struct inpcb *, int);
#endif 

#ifdef KERNEL_PRIVATE
extern void	inp_clear_INP_INADDR_ANY(struct socket *so);
#endif 

#endif 
