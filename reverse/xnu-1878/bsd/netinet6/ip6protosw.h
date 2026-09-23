

#ifndef _NETINET6_IP6PROTOSW_H_
#define _NETINET6_IP6PROTOSW_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
#include <kern/locks.h>

struct mbuf;
struct sockaddr;
struct socket;
struct domain;
struct proc;
struct ip6_hdr;
struct icmp6_hdr;
struct in6_addr;
struct pr_usrreqs;

struct ip6ctlparam {
	struct mbuf *ip6c_m;		
	struct icmp6_hdr *ip6c_icmp6;	
	struct ip6_hdr *ip6c_ip6;	
	int ip6c_off;			
	struct sockaddr_in6 *ip6c_src;	
	struct sockaddr_in6 *ip6c_dst;	
	struct in6_addr *ip6c_finaldst;	
	void *ip6c_cmdarg;		
	u_int8_t ip6c_nxt;		
};

#ifdef __LP64__ 
#pragma pack(4)
#endif
struct ip6protosw {
	short	pr_type;		
	struct	domain *pr_domain;	
	short	pr_protocol;		
        unsigned int pr_flags;          

	int	(*pr_input)(struct mbuf **, int *, int);
					
	int	(*pr_output)(struct mbuf *m, struct socket *so,
				     struct sockaddr_in6 *, struct mbuf *);
					
	void	(*pr_ctlinput)(int, struct sockaddr *, void *);
					
	int	(*pr_ctloutput)(struct socket *, struct sockopt *);
					

	int	(*pr_usrreq)(struct socket *, int, struct mbuf *,
			     struct mbuf *, struct mbuf *, struct proc *);
					

	void	(*pr_init)(void);	
#if __APPLE__
	void	(*pr_unused)(void);	
#else
	void	(*pr_fasttimo)(void);
					
#endif
	void	(*pr_slowtimo)(void);
					
	void	(*pr_drain)(void);
					
#ifdef __APPLE__
	
	int	(*pr_sysctl)(void);		
#endif

	struct	pr_usrreqs *pr_usrreqs;	
#ifdef __APPLE__
	int     	(*pr_lock)      (struct socket *so, int locktype, void *debug); 
	int     	(*pr_unlock)    (struct socket *so, int locktype, void *debug); 
#ifdef _KERN_LOCKS_H_
	lck_mtx_t *	(*pr_getlock)   (struct socket *so, int locktype); 
#else
	void *	(*pr_getlock)   (struct socket *so, int locktype); 
#endif
	
	TAILQ_HEAD(pr6_sfilter, NFDescriptor) pr_sfilter;
	struct ip6protosw *pr_next;	
	u_int32_t reserved[1];
#endif
};
#ifdef __LP64__ 
#pragma pack()
#endif

#endif 
#endif 
