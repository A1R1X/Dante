

#ifndef _NETINET_IP6_H_
#define _NETINET_IP6_H_
#include <sys/appleapiopts.h>

struct ip6_hdr {
	union {
		struct ip6_hdrctl {
			u_int32_t ip6_un1_flow;	
			u_int16_t ip6_un1_plen;	
			u_int8_t  ip6_un1_nxt;	
			u_int8_t  ip6_un1_hlim;	
		} ip6_un1;
		u_int8_t ip6_un2_vfc;	
	} ip6_ctlun;
	struct in6_addr ip6_src;	
	struct in6_addr ip6_dst;	
} __attribute__((__packed__));

#define ip6_vfc		ip6_ctlun.ip6_un2_vfc
#define ip6_flow	ip6_ctlun.ip6_un1.ip6_un1_flow
#define ip6_plen	ip6_ctlun.ip6_un1.ip6_un1_plen
#define ip6_nxt		ip6_ctlun.ip6_un1.ip6_un1_nxt
#define ip6_hlim	ip6_ctlun.ip6_un1.ip6_un1_hlim
#define ip6_hops	ip6_ctlun.ip6_un1.ip6_un1_hlim

#define IPV6_VERSION		0x60
#define IPV6_VERSION_MASK	0xf0

#if BYTE_ORDER == BIG_ENDIAN
#define IPV6_FLOWINFO_MASK	0x0fffffff	
#define IPV6_FLOWLABEL_MASK	0x000fffff	
#else
#if BYTE_ORDER == LITTLE_ENDIAN
#define IPV6_FLOWINFO_MASK	0xffffff0f	
#define IPV6_FLOWLABEL_MASK	0xffff0f00	
#endif 
#endif
#if 1

#define IP6TOS_CE		0x01	
#define IP6TOS_ECT		0x02	
#endif

struct	ip6_ext {
	u_int8_t ip6e_nxt;
	u_int8_t ip6e_len;
} __attribute__((__packed__));

struct ip6_hbh {
	u_int8_t ip6h_nxt;	
	u_int8_t ip6h_len;	
	
} __attribute__((__packed__));

struct ip6_dest {
	u_int8_t ip6d_nxt;	
	u_int8_t ip6d_len;	
	
} __attribute__((__packed__));

#define IP6OPT_PAD1		0x00	
#define IP6OPT_PADN		0x01	
#define IP6OPT_JUMBO		0xC2	
#define IP6OPT_NSAP_ADDR	0xC3	
#define IP6OPT_TUNNEL_LIMIT	0x04	
#ifndef KERNEL_PRIVATE
#define IP6OPT_RTALERT		0x05	
#endif
#define IP6OPT_ROUTER_ALERT	0x05	

#define IP6OPT_RTALERT_LEN	4
#define IP6OPT_RTALERT_MLD	0	
#define IP6OPT_RTALERT_RSVP	1	
#define IP6OPT_RTALERT_ACTNET	2 	
#define IP6OPT_MINLEN		2

#define IP6OPT_EID		0x8a	

#define IP6OPT_TYPE(o)		((o) & 0xC0)
#define IP6OPT_TYPE_SKIP	0x00
#define IP6OPT_TYPE_DISCARD	0x40
#define IP6OPT_TYPE_FORCEICMP	0x80
#define IP6OPT_TYPE_ICMP	0xC0

#define IP6OPT_MUTABLE		0x20

struct ip6_opt {
	u_int8_t ip6o_type;
	u_int8_t ip6o_len;
} __attribute__((__packed__));

struct ip6_opt_jumbo {
	u_int8_t ip6oj_type;
	u_int8_t ip6oj_len;
	u_int8_t ip6oj_jumbo_len[4];
} __attribute__((__packed__));
#define IP6OPT_JUMBO_LEN	6

struct ip6_opt_nsap {
	u_int8_t ip6on_type;
	u_int8_t ip6on_len;
	u_int8_t ip6on_src_nsap_len;
	u_int8_t ip6on_dst_nsap_len;
	
	
}__attribute__((__packed__));

struct ip6_opt_tunnel {
	u_int8_t ip6ot_type;
	u_int8_t ip6ot_len;
	u_int8_t ip6ot_encap_limit;
}__attribute__((__packed__));

struct ip6_opt_router {
	u_int8_t ip6or_type;
	u_int8_t ip6or_len;
	u_int8_t ip6or_value[2];
}__attribute__((__packed__));

#if BYTE_ORDER == BIG_ENDIAN
#define IP6_ALERT_MLD	0x0000
#define IP6_ALERT_RSVP	0x0001
#define IP6_ALERT_AN	0x0002
#else
#if BYTE_ORDER == LITTLE_ENDIAN
#define IP6_ALERT_MLD	0x0000
#define IP6_ALERT_RSVP	0x0100
#define IP6_ALERT_AN	0x0200
#endif 
#endif

struct ip6_rthdr {
	u_int8_t  ip6r_nxt;	
	u_int8_t  ip6r_len;	
	u_int8_t  ip6r_type;	
	u_int8_t  ip6r_segleft;	
	
} __attribute__((__packed__));

struct ip6_rthdr0 {
	u_int8_t  ip6r0_nxt;		
	u_int8_t  ip6r0_len;		
	u_int8_t  ip6r0_type;		
	u_int8_t  ip6r0_segleft;	
	u_int8_t  ip6r0_reserved;	
	u_int8_t  ip6r0_slmap[3];	
	struct in6_addr  ip6r0_addr[1];	
} __attribute__((__packed__));

struct ip6_frag {
	u_int8_t  ip6f_nxt;		
	u_int8_t  ip6f_reserved;	
	u_int16_t ip6f_offlg;		
	u_int32_t ip6f_ident;		
} __attribute__((__packed__));

#if BYTE_ORDER == BIG_ENDIAN
#define IP6F_OFF_MASK		0xfff8	
#define IP6F_RESERVED_MASK	0x0006	
#define IP6F_MORE_FRAG		0x0001	
#else 
#define IP6F_OFF_MASK		0xf8ff	
#define IP6F_RESERVED_MASK	0x0600	
#define IP6F_MORE_FRAG		0x0100	
#endif 

#define IPV6_MAXHLIM	255	
#define IPV6_DEFHLIM	64	
#define IPV6_FRAGTTL	120	
#define IPV6_HLIMDEC	1	

#define IPV6_MMTU	1280	
#define IPV6_MAXPACKET	65535	
#define IPV6_MAXOPTHDR	2048	

#ifdef KERNEL_PRIVATE

#define IP6_EXTHDR_CHECK(m, off, hlen, action)				\
do {									\
    if ((m)->m_next != NULL) {						\
	if (((m)->m_flags & M_LOOP) &&					\
	    ((m)->m_len < (off) + (hlen)) &&				\
	    (((m) = m_pullup((m), (off) + (hlen))) == NULL)) {		\
		ip6stat.ip6s_exthdrtoolong++;				\
		action;							\
	} else if ((m)->m_flags & M_EXT) {				\
		if ((m)->m_len < (off) + (hlen)) {			\
			ip6stat.ip6s_exthdrtoolong++;			\
			m_freem(m);					\
			action;						\
		}							\
	} else {							\
		if ((m)->m_len < (off) + (hlen)) {			\
			ip6stat.ip6s_exthdrtoolong++;			\
			m_freem(m);					\
			action;						\
		}							\
	}								\
    } else {								\
	if ((m)->m_len < (off) + (hlen)) {				\
		ip6stat.ip6s_tooshort++;				\
		in6_ifstat_inc(m->m_pkthdr.rcvif, ifs6_in_truncated);	\
		m_freem(m);						\
		action;							\
	}								\
    }									\
} while (0)

#define IP6_EXTHDR_GET(val, typ, m, off, len)				\
	M_STRUCT_GET(val, typ, m, off, len)

#define IP6_EXTHDR_GET0(val, typ, m, off, len)				\
	M_STRUCT_GET0(val, typ, m, off, len)

#endif 
#endif 
