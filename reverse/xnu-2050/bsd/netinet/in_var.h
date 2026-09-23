

#ifndef _NETINET_IN_VAR_H_
#define _NETINET_IN_VAR_H_
#include <sys/appleapiopts.h>

#include <sys/queue.h>
#ifdef __APPLE__
#include <sys/kern_event.h>
#endif

#ifdef XNU_KERNEL_PRIVATE
#include <net/route.h>

struct in_ifaddr {
	struct ifaddr		ia_ifa;		
#define	ia_ifp			ia_ifa.ifa_ifp
#define	ia_flags		ia_ifa.ifa_flags
						
	u_int32_t		ia_net;		
	u_int32_t		ia_netmask;	
	u_int32_t		ia_subnet;	
	u_int32_t		ia_subnetmask;	
	struct in_addr		ia_netbroadcast; 
	TAILQ_ENTRY(in_ifaddr)	ia_link;	
	struct sockaddr_in	ia_addr;	
	struct sockaddr_in	ia_dstaddr;	
#define	ia_broadaddr		ia_dstaddr
	struct sockaddr_in	ia_sockmask;	
	TAILQ_ENTRY(in_ifaddr)	ia_hash;	
};

#define	ifatoia(ifa)	((struct in_ifaddr *)(void *)(ifa))
#endif 

struct	in_aliasreq {
	char			ifra_name[IFNAMSIZ];	
	struct sockaddr_in	ifra_addr;
	struct sockaddr_in	ifra_broadaddr;
#define ifra_dstaddr		ifra_broadaddr
	struct sockaddr_in	ifra_mask;
	u_int32_t		ifra_unused;	
};

struct kev_in_data {
	struct net_event_data   link_data;
	struct in_addr  	ia_addr;
	u_int32_t		ia_net;		
	u_int32_t		ia_netmask;	
	u_int32_t		ia_subnet;	
	u_int32_t		ia_subnetmask;	
	struct in_addr		ia_netbroadcast;
	struct in_addr		ia_dstaddr;
};

struct kev_in_collision {
	struct net_event_data	link_data;	
	struct in_addr		ia_ipaddr;	
	u_char			hw_len;		
	u_char			hw_addr[0];	
};

#ifdef __APPLE_API_PRIVATE
struct kev_in_portinuse {
	u_int16_t		port;		
	u_int32_t		req_pid;	
	u_int32_t		reserved[2];	
};
#endif

#define KEV_INET_SUBCLASS 1

#define KEV_INET_NEW_ADDR     1
#define KEV_INET_CHANGED_ADDR 2
#define KEV_INET_ADDR_DELETED 3
#define KEV_INET_SIFDSTADDR   4
#define KEV_INET_SIFBRDADDR   5
#define KEV_INET_SIFNETMASK   6
#define KEV_INET_ARPCOLLISION 7	

#ifdef __APPLE_API_PRIVATE
#define KEV_INET_PORTINUSE    8	
#endif

#ifdef XNU_KERNEL_PRIVATE
#include <net/if_var.h>
#include <kern/locks.h>
#include <sys/tree.h>

#define IA_SIN(ia)    (&(((struct in_ifaddr *)(ia))->ia_addr))
#define IA_DSTSIN(ia) (&(((struct in_ifaddr *)(ia))->ia_dstaddr))

#define IN_LNAOF(in, ifa) \
	((ntohl((in).s_addr) & ~((struct in_ifaddr *)(ifa)->ia_subnetmask))

__private_extern__ TAILQ_HEAD(in_ifaddrhead, in_ifaddr) in_ifaddrhead;
__private_extern__ TAILQ_HEAD(in_ifaddrhashhead, in_ifaddr) *in_ifaddrhashtbl;
__private_extern__ lck_rw_t *in_ifaddr_rwlock;

#define	INADDR_HASH(x)	(&in_ifaddrhashtbl[inaddr_hashval(x)])

extern	struct	ifqueue	ipintrq;		
extern	struct	in_addr zeroin_addr;
extern	u_char	inetctlerrmap[];

extern int apple_hwcksum_tx;
extern int apple_hwcksum_rx;

#define INADDR_TO_IFP(addr, ifp)					\
						\
						\
{									\
	struct in_ifaddr *ia;						\
									\
	lck_rw_lock_shared(in_ifaddr_rwlock);				\
	TAILQ_FOREACH(ia, INADDR_HASH((addr).s_addr), ia_hash) {	\
		IFA_LOCK_SPIN(&ia->ia_ifa);				\
		if (IA_SIN(ia)->sin_addr.s_addr == (addr).s_addr) {	\
			IFA_UNLOCK(&ia->ia_ifa);			\
			break;						\
		}							\
		IFA_UNLOCK(&ia->ia_ifa);				\
	}								\
	(ifp) = (ia == NULL) ? NULL : ia->ia_ifp;			\
	lck_rw_done(in_ifaddr_rwlock);					\
}

#define IFP_TO_IA(ifp, ia)						\
						\
						\
{									\
	lck_rw_lock_shared(in_ifaddr_rwlock);				\
	for ((ia) = TAILQ_FIRST(&in_ifaddrhead);			\
	    (ia) != NULL && (ia)->ia_ifp != (ifp);			\
	    (ia) = TAILQ_NEXT((ia), ia_link))				\
		continue;						\
	if ((ia) != NULL)						\
		IFA_ADDREF(&(ia)->ia_ifa);				\
	lck_rw_done(in_ifaddr_rwlock);					\
}

struct router_info {
	struct ifnet *rti_ifp;
	int    rti_type; 
	int    rti_time; 
	SLIST_ENTRY(router_info) rti_list;
};

struct ip_msource {
	RB_ENTRY(ip_msource)	ims_link;	
	in_addr_t		ims_haddr;	
	struct ims_st {
		uint16_t	ex;		
		uint16_t	in;		
	}			ims_st[2];	
	uint8_t			ims_stp;	
};

struct in_msource {
	RB_ENTRY(ip_msource)	ims_link;	
	in_addr_t		ims_haddr;	
	uint8_t			imsl_st[2];	
};

RB_HEAD(ip_msource_tree, ip_msource);	

RB_PROTOTYPE_SC_PREV(__private_extern__, ip_msource_tree, ip_msource,
    ims_link, ip_msource_cmp);

struct in_mfilter {
	struct ip_msource_tree	imf_sources; 
	u_long			imf_nsrc;    
	uint8_t			imf_st[2];   
};

struct igmp_ifinfo;

struct in_multi {
	decl_lck_mtx_data(, inm_lock);
	u_int32_t inm_refcount;		
	u_int32_t inm_reqcnt;		
	u_int32_t inm_debug;		
	LIST_ENTRY(in_multi) inm_link;	
	struct	in_addr inm_addr;	
	struct	ifnet *inm_ifp;		
	struct	ifmultiaddr *inm_ifma;	
	u_int	inm_timer;		
	u_int	inm_state;		
	void *inm_rti;			

	
	struct igmp_ifinfo	*inm_igi;	
	SLIST_ENTRY(in_multi)	 inm_dtle;	
	SLIST_ENTRY(in_multi)	 inm_nrele;	
	u_int32_t		 inm_nrelecnt;	
	struct ip_msource_tree	 inm_srcs;	
	u_long			 inm_nsrc;	

	struct ifqueue		 inm_scq;	

	struct timeval		 inm_lastgsrtv;	
	uint16_t		 inm_sctimer;	
	uint16_t		 inm_scrv;	

	

	struct inm_st {
		uint16_t	iss_fmode;	
		uint16_t	iss_asm;	
		uint16_t	iss_ex;		
		uint16_t	iss_in;		
		uint16_t	iss_rec;	
	}			inm_st[2];	

	void (*inm_trace)		
	    (struct in_multi *, int);
};

#define	INM_LOCK_ASSERT_HELD(_inm)					\
	lck_mtx_assert(&(_inm)->inm_lock, LCK_MTX_ASSERT_OWNED)

#define	INM_LOCK_ASSERT_NOTHELD(_inm)					\
	lck_mtx_assert(&(_inm)->inm_lock, LCK_MTX_ASSERT_NOTOWNED)

#define	INM_LOCK(_inm)							\
	lck_mtx_lock(&(_inm)->inm_lock)

#define	INM_LOCK_SPIN(_inm)						\
	lck_mtx_lock_spin(&(_inm)->inm_lock)

#define	INM_CONVERT_LOCK(_inm) do {					\
	INM_LOCK_ASSERT_HELD(_inm);					\
	lck_mtx_convert_spin(&(_inm)->inm_lock);			\
} while (0)

#define	INM_UNLOCK(_inm)						\
	lck_mtx_unlock(&(_inm)->inm_lock)

#define	INM_ADDREF(_inm)						\
	inm_addref(_inm, 0)

#define	INM_ADDREF_LOCKED(_inm)						\
	inm_addref(_inm, 1)

#define	INM_REMREF(_inm)						\
	inm_remref(_inm, 0)

#define	INM_REMREF_LOCKED(_inm)						\
	inm_remref(_inm, 1)

#ifdef SYSCTL_DECL
SYSCTL_DECL(_net_inet_ip);
SYSCTL_DECL(_net_inet_raw);
#endif

extern LIST_HEAD(in_multihead, in_multi) in_multihead;

struct in_multistep {
	struct in_multi *i_inm;
};

#define IN_LOOKUP_MULTI(addr, ifp, inm)					\
						\
						\
						\
do {									\
	struct in_multistep _step;					\
	IN_FIRST_MULTI(_step, inm);					\
	while ((inm) != NULL) {						\
		INM_LOCK_SPIN(inm);					\
		if ((inm)->inm_ifp == (ifp) &&				\
		    (inm)->inm_addr.s_addr == (addr)->s_addr) {		\
			INM_ADDREF_LOCKED(inm);				\
			INM_UNLOCK(inm);				\
			break;						\
		}							\
		INM_UNLOCK(inm);					\
		IN_NEXT_MULTI(_step, inm);				\
	}								\
} while (0)

#define IN_NEXT_MULTI(step, inm)					\
					\
						\
do {									\
	in_multihead_lock_assert(LCK_RW_ASSERT_HELD);			\
	if (((inm) = (step).i_inm) != NULL)				\
		(step).i_inm = LIST_NEXT((step).i_inm, inm_link);	\
} while (0)

#define IN_FIRST_MULTI(step, inm)					\
						\
						\
do {									\
	in_multihead_lock_assert(LCK_RW_ASSERT_HELD);			\
	(step).i_inm = LIST_FIRST(&in_multihead);			\
	IN_NEXT_MULTI((step), (inm));					\
} while (0)

struct	route;
struct	ip_moptions;
struct inpcb;

#define MCAST_PASS		0	
#define MCAST_NOTGMEMBER	1	
#define MCAST_NOTSMEMBER	2	
#define MCAST_MUTED		3	

extern void in_ifaddr_init(void);
extern int imo_multi_filter(const struct ip_moptions *, const struct ifnet *,
    const struct sockaddr *, const struct sockaddr *);
extern int imo_clone(struct inpcb *, struct inpcb *);
extern void inm_commit(struct in_multi *);
extern void inm_clear_recorded(struct in_multi *);
extern void inm_print(const struct in_multi *);
extern int inm_record_source(struct in_multi *inm, const in_addr_t);
extern void inm_release(struct in_multi *);
extern void in_multi_init(void);
extern struct in_multi *in_addmulti(struct in_addr *, struct ifnet *);
extern void in_delmulti(struct in_multi *);
extern int in_leavegroup(struct in_multi *,  struct in_mfilter *);
extern int in_multi_detach(struct in_multi *);
extern void inm_addref(struct in_multi *, int);
extern void inm_remref(struct in_multi *, int);
extern void inm_purge(struct in_multi *);
extern uint8_t ims_get_mode(const struct in_multi *,
    const struct ip_msource *, uint8_t);
extern int in_control(struct socket *, u_long, caddr_t, struct ifnet *,
    struct proc *);
extern void in_rtqdrain(void);
extern struct radix_node *in_validate(struct radix_node *);
extern void ip_input(struct mbuf *);
extern int in_ifadown(struct ifaddr *ifa, int);
extern void in_ifscrub(struct ifnet *, struct in_ifaddr *, int);
extern u_int32_t inaddr_hashval(u_int32_t);
extern void in_purgeaddrs(struct ifnet *);
extern void	imf_leave(struct in_mfilter *);
extern void	imf_purge(struct in_mfilter *);

__private_extern__ int inp_join_group(struct inpcb *, struct sockopt *);
__private_extern__ int inp_leave_group(struct inpcb *, struct sockopt *);
__private_extern__ void in_multihead_lock_exclusive(void);
__private_extern__ void in_multihead_lock_shared(void);
__private_extern__ void in_multihead_lock_assert(int);
__private_extern__ void in_multihead_lock_done(void);
#endif 

#include <netinet6/in6_var.h>

#endif 
