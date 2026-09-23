

#ifndef _NETINET_IP_MROUTE_H_
#define _NETINET_IP_MROUTE_H_
#include <sys/appleapiopts.h>

#define	MRT_INIT	100	
#define	MRT_DONE	101	
#define	MRT_ADD_VIF	102	
#define	MRT_DEL_VIF	103	
#define MRT_ADD_MFC	104	
#define MRT_DEL_MFC	105	
#define MRT_VERSION	106	
#define MRT_ASSERT      107     

#ifdef KERNEL_PRIVATE
#define GET_TIME(t)	microtime(&t)
#endif 

#ifndef CONFIG_MAXVIFS
#define CONFIG_MAXVIFS 32  
#endif

#ifndef CONFIG_MFCTBLSIZ
#define CONFIG_MFCTBLSIZ 256  
#endif

typedef u_int32_t vifbitmap_t;
typedef u_short vifi_t;		
#define ALL_VIFS (vifi_t)-1

#define	VIFM_SET(n, m)		((m) |= (1 << (n)))
#define	VIFM_CLR(n, m)		((m) &= ~(1 << (n)))
#define	VIFM_ISSET(n, m)	((m) & (1 << (n)))
#define	VIFM_CLRALL(m)		((m) = 0x00000000)
#define	VIFM_COPY(mfrom, mto)	((mto) = (mfrom))
#define	VIFM_SAME(m1, m2)	((m1) == (m2))

struct vifctl {
    vifi_t	vifc_vifi;	    	
    u_char	vifc_flags;     	
    u_char	vifc_threshold; 	
    u_int	vifc_rate_limit;	
    struct	in_addr vifc_lcl_addr;	
    struct	in_addr vifc_rmt_addr;	
};

#define	VIFF_TUNNEL	0x1		
#define VIFF_SRCRT	0x2		

struct mfcctl {
    struct in_addr	mfcc_origin;		
    struct in_addr	mfcc_mcastgrp; 		
    vifi_t		mfcc_parent;		
    u_char		mfcc_ttls[CONFIG_MAXVIFS];	
};

struct mrtstat {
    u_int32_t	mrts_mfc_lookups;	
    u_int32_t	mrts_mfc_misses;	
    u_int32_t	mrts_upcalls;		
    u_int32_t	mrts_no_route;		
    u_int32_t	mrts_bad_tunnel;	
    u_int32_t	mrts_cant_tunnel;	
    u_int32_t	mrts_wrong_if;		
    u_int32_t	mrts_upq_ovflw;		
    u_int32_t	mrts_cache_cleanups;	
    u_int32_t	mrts_drop_sel;		
    u_int32_t	mrts_q_overflow;	
    u_int32_t	mrts_pkt2large;		
    u_int32_t	mrts_upq_sockfull;	
};

struct sioc_sg_req {
    struct in_addr	src;
    struct in_addr	grp;
    u_int32_t		pktcnt;
    u_int32_t		bytecnt;
    u_int32_t		wrong_if;
};

struct sioc_vif_req {
    vifi_t		vifi;		
    u_int32_t		icount;		
    u_int32_t		ocount;		
    u_int32_t		ibytes;		
    u_int32_t		obytes;		
};

#ifdef PRIVATE

struct tbf;
struct ifnet;
struct socket;
struct vif {
    u_char   		v_flags;     	
    u_char   		v_threshold;	
    u_int      		v_rate_limit; 	
    struct tbf 	       *v_tbf;       	
    struct in_addr 	v_lcl_addr;   	
    struct in_addr 	v_rmt_addr;   	
    struct ifnet       *v_ifp;	     	
    u_int32_t		v_pkt_in;	
    u_int32_t		v_pkt_out;	
    u_int32_t		v_bytes_in;	
    u_int32_t		v_bytes_out;	
    struct route	v_route;	
    u_int		v_rsvp_on;	
    struct socket      *v_rsvpd;	
};
#endif

struct mfc {
    struct in_addr  mfc_origin;	 		
    struct in_addr  mfc_mcastgrp;  		
    vifi_t	    mfc_parent; 		
    u_char	    mfc_ttls[CONFIG_MAXVIFS]; 		
    u_int32_t	    mfc_pkt_cnt;		
    u_int32_t	    mfc_byte_cnt;		
    u_int32_t	    mfc_wrong_if;		
    int		    mfc_expire;			
    struct timeval  mfc_last_assert;		
    struct rtdetq  *mfc_stall;			
    struct mfc     *mfc_next;			
};

struct igmpmsg {
    u_int32_t	    unused1;
    u_int32_t	    unused2;
    u_char	    im_msgtype;			
#define IGMPMSG_NOCACHE		1
#define IGMPMSG_WRONGVIF	2
    u_char	    im_mbz;			
    u_char	    im_vif;			
    u_char	    unused3;
    struct in_addr  im_src, im_dst;
};

#define MFCTBLSIZ       CONFIG_MFCTBLSIZ

#ifdef KERNEL_PRIVATE

struct rtdetq {
    struct mbuf 	*m;		
    struct ifnet	*ifp;		
    vifi_t		xmt_vif;	
#if UPCALL_TIMING
    struct timeval	t;		
#endif 
    struct rtdetq	*next;		
};

#if (CONFIG_MFCTBLSIZ & (CONFIG_MFCTBLSIZ - 1)) == 0	  
#define MFCHASHMOD(h)	((h) & (CONFIG_MFCTBLSIZ - 1))
#else
#define MFCHASHMOD(h)	((h) % CONFIG_MFCTBLSIZ)
#endif

#define MAX_UPQ	4		

#define MAX_BKT_SIZE    10000             
#define MAXQSIZE        10                

struct tbf
{
    struct timeval tbf_last_pkt_t; 
    u_int32_t tbf_n_tok;      	
    u_int32_t tbf_q_len;    	
    u_int32_t tbf_max_q_len;	
    struct mbuf *tbf_q;		
    struct mbuf *tbf_t;		
};

struct sockopt;

extern int	(*ip_mrouter_set)(struct socket *, struct sockopt *);
extern int	(*ip_mrouter_get)(struct socket *, struct sockopt *);
extern int	(*ip_mrouter_done)(void);
#if MROUTING
extern int	(*mrt_ioctl)(u_long, caddr_t);
#else
extern int	(*mrt_ioctl)(u_long, caddr_t, struct proc *);
#endif

#endif 
#endif 
