

#ifndef _NETINET6_IP6_MROUTE_H_
#define _NETINET6_IP6_MROUTE_H_
#include <sys/appleapiopts.h>

#ifdef XNU_KERNEL_PRIVATE
#define MRT6_OINIT		100	
#endif 
#define MRT6_DONE		101	
#define MRT6_ADD_MIF		102	
#define MRT6_DEL_MIF		103	
#define MRT6_ADD_MFC		104	
#define MRT6_DEL_MFC		105	
#define MRT6_PIM                107     
#define MRT6_INIT		108	

#ifdef __APPLE__
#define GET_TIME(t)	getmicrotime(&t)
#endif

typedef u_short mifi_t;		
#define MAXMIFS		64

#ifndef	IF_SETSIZE
#define	IF_SETSIZE	256
#endif

typedef	u_int32_t	if_mask;
#define	NIFBITS	(sizeof(if_mask) * NBBY)	

#ifndef howmany
#define	howmany(x, y)	((((x) % (y)) == 0) ? ((x) / (y)) : (((x) / (y)) + 1))
#endif

typedef	struct if_set {
	if_mask	ifs_bits[howmany(IF_SETSIZE, NIFBITS)];
} if_set;

#define	IF_SET(n, p)	((p)->ifs_bits[(n)/NIFBITS] |= (1 << ((n) % NIFBITS)))
#define	IF_CLR(n, p)	((p)->ifs_bits[(n)/NIFBITS] &= ~(1 << ((n) % NIFBITS)))
#define	IF_ISSET(n, p)	((p)->ifs_bits[(n)/NIFBITS] & (1 << ((n) % NIFBITS)))
#define	IF_COPY(f, t)	bcopy(f, t, sizeof(*(f)))
#define	IF_ZERO(p)	bzero(p, sizeof(*(p)))

struct mif6ctl {
	mifi_t	    mif6c_mifi;	    	
	u_char	    mif6c_flags;     	
	u_short	    mif6c_pifi;		
#if notyet
	u_int	    mif6c_rate_limit;    
#endif
};

#define	MIFF_REGISTER	0x1	

struct mf6cctl {
	struct sockaddr_in6 mf6cc_origin;	
	struct sockaddr_in6 mf6cc_mcastgrp; 
	mifi_t		mf6cc_parent;	
	struct if_set	mf6cc_ifset;	
};

struct mrt6stat {
	u_quad_t mrt6s_mfc_lookups;	
	u_quad_t mrt6s_mfc_misses;	
	u_quad_t mrt6s_upcalls;		
	u_quad_t mrt6s_no_route;	
	u_quad_t mrt6s_bad_tunnel;	
	u_quad_t mrt6s_cant_tunnel;	
	u_quad_t mrt6s_wrong_if;	
	u_quad_t mrt6s_upq_ovflw;	
	u_quad_t mrt6s_cache_cleanups;	
	u_quad_t mrt6s_drop_sel;     	
	u_quad_t mrt6s_q_overflow;    	
	u_quad_t mrt6s_pkt2large;     	
	u_quad_t mrt6s_upq_sockfull;	
};

#ifdef XNU_KERNEL_PRIVATE
#if MRT6_OINIT

struct omrt6msg {
	u_int32_t	    unused1;
	u_char	    im6_msgtype;		
#if 0
#define MRT6MSG_NOCACHE	1
#define MRT6MSG_WRONGMIF	2
#define MRT6MSG_WHOLEPKT	3		
#endif
	u_char	    im6_mbz;			
	u_char	    im6_mif;			
	u_char	    unused2;
	struct in6_addr  im6_src, im6_dst;
};
#endif
#endif 

struct mrt6msg {
#define MRT6MSG_NOCACHE		1
#define MRT6MSG_WRONGMIF	2
#define MRT6MSG_WHOLEPKT	3		
	u_char	    im6_mbz;			
	u_char	    im6_msgtype;		
	u_int16_t   im6_mif;			
	u_int32_t   im6_pad;			
	struct in6_addr  im6_src, im6_dst;
};

struct sioc_sg_req6 {
	struct sockaddr_in6 src;
	struct sockaddr_in6 grp;
	u_quad_t pktcnt;
	u_quad_t bytecnt;
	u_quad_t wrong_if;
};

struct sioc_mif_req6 {
	mifi_t mifi;		
	u_quad_t icount;	
	u_quad_t ocount;	
	u_quad_t ibytes;	
	u_quad_t obytes;	
};

#if defined(XNU_KERNEL_PRIVATE)
struct sioc_mif_req6_32 {
	mifi_t mifi;
	u_quad_t icount;
	u_quad_t ocount;
	u_quad_t ibytes;
	u_quad_t obytes;
} __attribute__((aligned(4), packed));

struct sioc_mif_req6_64 {
	mifi_t mifi;
	u_quad_t icount __attribute__((aligned(8)));
	u_quad_t ocount;
	u_quad_t ibytes;
	u_quad_t obytes;
} __attribute__((aligned(8)));
#endif 

#ifdef PRIVATE

struct mif6 {
        u_char   	m6_flags;     	
	u_int      	m6_rate_limit; 	
#if notyet
	struct tbf      *m6_tbf;      	
#endif 
	struct in6_addr	m6_lcl_addr;   	
	struct ifnet    *m6_ifp;     	
	u_quad_t	m6_pkt_in;	
	u_quad_t	m6_pkt_out;	
	u_quad_t	m6_bytes_in;	
	u_quad_t	m6_bytes_out;	
	struct route_in6 m6_route;
#if notyet
	u_int		m6_rsvp_on;	
	struct socket   *m6_rsvpd;	
#endif 
};

struct mf6c {
	struct sockaddr_in6  mf6c_origin;	
	struct sockaddr_in6  mf6c_mcastgrp;	
	mifi_t	    	 mf6c_parent; 		
	struct if_set	 mf6c_ifset;		

	u_quad_t    	mf6c_pkt_cnt;		
	u_quad_t    	mf6c_byte_cnt;		
	u_quad_t    	mf6c_wrong_if;		
	int	    	mf6c_expire;		
	struct timeval  mf6c_last_assert;	
	struct rtdetq  *mf6c_stall;		
	struct mf6c    *mf6c_next;		
};

#define MF6C_INCOMPLETE_PARENT ((mifi_t)-1)

#define MF6CTBLSIZ	256
#if (MF6CTBLSIZ & (MF6CTBLSIZ - 1)) == 0	  
#define MF6CHASHMOD(h)	((h) & (MF6CTBLSIZ - 1))
#else
#define MF6CHASHMOD(h)	((h) % MF6CTBLSIZ)
#endif

#define MAX_UPQ6	4		

#ifndef _NETINET_IP_MROUTE_H_
struct rtdetq {		
    struct mbuf 	*m;		
    struct ifnet	*ifp;		
#if UPCALL_TIMING
    struct timeval	t;		
#endif 
    struct rtdetq	*next;
};
#endif 

#if MROUTING
#ifdef XNU_KERNEL_PRIVATE
extern struct mrt6stat mrt6stat;

extern int ip6_mrouter_set(struct socket *, struct sockopt *);
extern int ip6_mrouter_get(struct socket *, struct sockopt *);
extern int ip6_mrouter_done(void);
extern int mrt6_ioctl(u_long, caddr_t);
#endif 
#endif 
#endif

#endif 
