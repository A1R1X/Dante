

#ifndef _NETKEY_KEYSOCK_H_
#define _NETKEY_KEYSOCK_H_
#include <sys/appleapiopts.h>

struct pfkeystat {
	
	u_quad_t out_total;		
	u_quad_t out_bytes;		
	u_quad_t out_msgtype[256];	
	u_quad_t out_invlen;		
	u_quad_t out_invver;		
	u_quad_t out_invmsgtype;	
	u_quad_t out_tooshort;		
	u_quad_t out_nomem;		
	u_quad_t out_dupext;		
	u_quad_t out_invexttype;	
	u_quad_t out_invsatype;		
	u_quad_t out_invaddr;		
	
	u_quad_t in_total;		
	u_quad_t in_bytes;		
	u_quad_t in_msgtype[256];	
	u_quad_t in_msgtarget[3];	
	u_quad_t in_nomem;		
	
	u_quad_t sockerr;		
};

#define KEY_SENDUP_ONE		0
#define KEY_SENDUP_ALL		1
#define KEY_SENDUP_REGISTERED	2

#define PFKEY_STAT_INCREMENT(x)	 \
	{lck_mtx_lock(pfkey_stat_mutex); (x)++; lck_mtx_unlock(pfkey_stat_mutex);}

#ifdef KERNEL_PRIVATE
#ifdef KERNEL
struct keycb {
	struct rawcb kp_raw;	
	int kp_promisc;		
	int kp_registered;	
};

extern struct pfkeystat pfkeystat;

#ifdef __APPLE__
extern int key_output(struct mbuf *, struct socket* so);
#else
extern int key_output(struct mbuf *, ...);
#endif
extern int key_usrreq(struct socket *,
	int, struct mbuf *, struct mbuf *, struct mbuf *);

extern int key_sendup(struct socket *, struct sadb_msg *, u_int, int);
extern int key_sendup_mbuf(struct socket *, struct mbuf *, int);
#endif 
#endif 

#endif 
