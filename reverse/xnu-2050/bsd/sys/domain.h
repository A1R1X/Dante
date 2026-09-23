

#ifndef _SYS_DOMAIN_H_
#define _SYS_DOMAIN_H_

#ifdef PRIVATE

#include <sys/appleapiopts.h>
#ifdef KERNEL
#include <kern/locks.h>
#endif 

#include <sys/cdefs.h>

struct	mbuf;
#define DOM_REENTRANT	0x01

#pragma pack(4)

struct	domain {
	int	dom_family;		
	const char	*dom_name;
	void	(*dom_init)(void);	
	int	(*dom_externalize)(struct mbuf *);
					
	void	(*dom_dispose)(struct mbuf *);
					
	struct	protosw *dom_protosw;	
	struct	domain *dom_next;
	int	(*dom_rtattach)(void **, int);
					
	int	dom_rtoffset;		
	int	dom_maxrtkey;		
	int	dom_protohdrlen;	
	int	dom_refs;		
#ifdef _KERN_LOCKS_H_
	lck_mtx_t 	*dom_mtx;		
#else
	void 	*dom_mtx;		
#endif
	uint32_t		dom_flags;
	uint32_t		reserved[2];
};

#pragma pack()

#ifdef KERNEL
extern struct	domain *domains;
extern struct	domain localdomain;

__BEGIN_DECLS
extern void	net_add_domain(struct domain *dp);
extern int	net_del_domain(struct domain *);
extern int	domain_proto_mtx_lock(void);
extern void	domain_proto_mtx_unlock(int locked);
__END_DECLS

#define DOMAIN_SET(domain_set) 

#endif 
#endif 
#endif	
