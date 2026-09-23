

#ifndef _NETINET_UDP_VAR_H_
#define _NETINET_UDP_VAR_H_
#include <sys/appleapiopts.h>

#include <sys/sysctl.h>

struct	udpiphdr {
	struct 	ipovly ui_i;		
	struct	udphdr ui_u;		
};
#define	ui_x1		ui_i.ih_x1
#define	ui_pr		ui_i.ih_pr
#define	ui_len		ui_i.ih_len
#define	ui_src		ui_i.ih_src
#define	ui_dst		ui_i.ih_dst
#define	ui_sport	ui_u.uh_sport
#define	ui_dport	ui_u.uh_dport
#define	ui_ulen		ui_u.uh_ulen
#define	ui_sum		ui_u.uh_sum
#define ui_next		ui_i.ih_next
#define ui_prev		ui_i.ih_prev

struct	udpstat {
				
	u_int32_t	udps_ipackets;		
	u_int32_t	udps_hdrops;		
	u_int32_t	udps_badsum;		
	u_int32_t	udps_badlen;		
	u_int32_t	udps_noport;		
	u_int32_t	udps_noportbcast;	
	u_int32_t	udps_fullsock;		
	u_int32_t	udpps_pcbcachemiss;	
	u_int32_t	udpps_pcbhashmiss;	
				
	u_int32_t	udps_opackets;		
	u_int32_t	udps_fastout;		
#ifndef __APPLE__
	u_int32_t	udps_nosum;		
				
	u_int32_t	udps_noportmcast;
#endif
};

#define	UDPCTL_CHECKSUM		1	
#define UDPCTL_STATS		2	
#define	UDPCTL_MAXDGRAM		3	
#define	UDPCTL_RECVSPACE	4	
#define	UDPCTL_PCBLIST		5	
#define UDPCTL_MAXID		6

#ifdef KERNEL_PRIVATE
#define UDPCTL_NAMES { \
	{ 0, 0 }, \
	{ "checksum", CTLTYPE_INT }, \
	{ "stats", CTLTYPE_STRUCT }, \
	{ "maxdgram", CTLTYPE_INT }, \
	{ "recvspace", CTLTYPE_INT }, \
	{ "pcblist", CTLTYPE_STRUCT }, \
}

SYSCTL_DECL(_net_inet_udp);

struct udpstat_local {
	u_int64_t	port_unreach;
	u_int64_t	faithprefix;	
	u_int64_t	port0;
	u_int64_t	badlength;
	u_int64_t	badchksum;
	u_int64_t	badmcast;
	u_int64_t	cleanup;
	u_int64_t	badipsec;
}; 

extern struct	pr_usrreqs udp_usrreqs;
extern struct	inpcbhead udb;
extern struct	inpcbinfo udbinfo;
extern u_int32_t	udp_sendspace;
extern u_int32_t	udp_recvspace;
extern struct	udpstat udpstat;
extern int	log_in_vain;

void	udp_ctlinput(int, struct sockaddr *, void *);
int	udp_ctloutput(struct socket *, struct sockopt *);

void	udp_init(void) __attribute__((section("__TEXT, initcode")));
void	udp_input(struct mbuf *, int);

void	udp_notify(struct inpcb *inp, int errno);
int	udp_shutdown(struct socket *so);
int	udp_lock (struct socket *, int, void *);
int	udp_unlock (struct socket *, int, void *);
void	udp_slowtimo (void);
#ifdef _KERN_LOCKS_H_
lck_mtx_t *	udp_getlock (struct socket *, int);
#else
void *	udp_getlock (struct socket *, int);
#endif
void udp_get_ports_used(unsigned int, uint8_t *);
uint32_t udp_count_opportunistic(unsigned int, u_int32_t);

#endif 
#endif 
