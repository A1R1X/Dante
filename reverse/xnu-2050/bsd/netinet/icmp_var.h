

#ifndef _NETINET_ICMP_VAR_H_
#define _NETINET_ICMP_VAR_H_
#include <sys/appleapiopts.h>

struct	icmpstat {

	u_int32_t	icps_error;	
	u_int32_t	icps_oldshort;	
	u_int32_t	icps_oldicmp;	
	u_int32_t	icps_outhist[ICMP_MAXTYPE + 1];

	u_int32_t	icps_badcode;	
	u_int32_t	icps_tooshort;	
	u_int32_t	icps_checksum;	
	u_int32_t	icps_badlen;	
	u_int32_t	icps_reflect;	
	u_int32_t	icps_inhist[ICMP_MAXTYPE + 1];
	u_int32_t	icps_bmcastecho;
	u_int32_t	icps_bmcasttstamp; 
};

#define	ICMPCTL_MASKREPL	1	
#define	ICMPCTL_STATS		2	
#define ICMPCTL_ICMPLIM		3
#define ICMPCTL_TIMESTAMP	4	
#define ICMPCTL_MAXID		5

#ifdef KERNEL_PRIVATE
#define ICMPCTL_NAMES { \
	{ 0, 0 }, \
	{ "maskrepl", CTLTYPE_INT }, \
	{ "stats", CTLTYPE_STRUCT }, \
	{ "icmplim", CTLTYPE_INT }, \
	{ "icmptimestamp", CTLTYPE_INT }, \
}

SYSCTL_DECL(_net_inet_icmp);
#ifdef ICMP_BANDLIM
extern int badport_bandlim(int);
#endif
#define BANDLIM_UNLIMITED -1
#define BANDLIM_ICMP_UNREACH 0
#define BANDLIM_ICMP_ECHO 1
#define BANDLIM_ICMP_TSTAMP 2
#define BANDLIM_RST_CLOSEDPORT 3 
#define BANDLIM_RST_OPENPORT 4   
#define BANDLIM_MAX 4

extern struct	icmpstat icmpstat;
#endif 
#endif 
