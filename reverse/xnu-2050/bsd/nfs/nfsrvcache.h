

#ifndef _NFS_NFSRVCACHE_H_
#define _NFS_NFSRVCACHE_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE

union nethostaddr {
	in_addr_t had_inetaddr;
	struct in6_addr had_inet6addr;
	mbuf_t had_nam;
};

#define	NFSRVCACHESIZ	64

struct nfsrvcache {
	TAILQ_ENTRY(nfsrvcache) rc_lru;		
	LIST_ENTRY(nfsrvcache) rc_hash;		
	u_int32_t	rc_xid;				
	union {
		mbuf_t ru_repmb;		
		int ru_repstat;			
	} rc_un;
	sa_family_t rc_family;			
	union nethostaddr rc_haddr;		
	u_int32_t rc_proc;			
	u_char	rc_state;		
	u_char	rc_flag;		
};

#define	rc_reply	rc_un.ru_repmb
#define	rc_status	rc_un.ru_repstat
#define	rc_inetaddr	rc_haddr.had_inetaddr
#define	rc_inet6addr	rc_haddr.had_inet6addr
#define	rc_nam		rc_haddr.had_nam

#define	RC_UNUSED	0
#define	RC_INPROG	1
#define	RC_DONE		2

#define	RC_DROPIT	0
#define	RC_REPLY	1
#define	RC_DOIT		2
#define	RC_CHECKIT	3

#define	RC_LOCKED	0x01
#define	RC_WANTED	0x02
#define	RC_REPSTATUS	0x04
#define	RC_REPMBUF	0x08
#define	RC_INETADDR	0x20
#define	RC_NAM		0x40

__private_extern__ lck_grp_t *nfsrv_reqcache_lck_grp;
__private_extern__ lck_mtx_t *nfsrv_reqcache_mutex;

#endif 
#endif 
