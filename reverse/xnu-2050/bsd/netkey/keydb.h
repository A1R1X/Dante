

#ifndef _NETKEY_KEYDB_H_
#define _NETKEY_KEYDB_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL
#ifdef KERNEL_PRIVATE

#include <netkey/key_var.h>
#include <net/if_utun.h>

struct secasindex {
	struct sockaddr_storage src;	
	struct sockaddr_storage dst;	
	u_int16_t proto;		
	u_int8_t mode;			
	u_int32_t reqid;		
					
};

struct secashead {
	LIST_ENTRY(secashead) chain;

	struct secasindex saidx;

	struct sadb_ident *idents;	
	struct sadb_ident *identd;	
					

	u_int8_t dir;                   
	u_int8_t state;			
	LIST_HEAD(_satree, secasvar) savtree[SADB_SASTATE_MAX+1];
					
					

	struct route sa_route;		
};

typedef int (*utun_is_keepalive_func) __P((void *, void *, u_int16_t, u_int32_t, size_t));
typedef int (*utun_input_func) __P((void *, void *, protocol_family_t family));

struct secasvar {
	LIST_ENTRY(secasvar) chain;
	LIST_ENTRY(secasvar) spihash;
	int refcnt;			
	u_int8_t state;			

	u_int8_t alg_auth;		
	u_int8_t alg_enc;		
	u_int32_t spi;			
	u_int32_t flags;		

	struct sadb_key *key_auth;	
	struct sadb_key *key_enc;	
	caddr_t iv;			
	u_int ivlen;			
	void *sched;			
	size_t schedlen;

	struct secreplay *replay;	
	long created;			

	struct sadb_lifetime *lft_c;	
	struct sadb_lifetime *lft_h;	
	struct sadb_lifetime *lft_s;	

	u_int32_t seq;			
	pid_t pid;			

	struct secashead *sah;		
	
	
	u_int32_t	natt_last_activity;
	u_int16_t	remote_ike_port;
	u_int16_t	natt_encapsulated_src_port;	

	void              *utun_pcb;
	utun_is_keepalive_func    utun_is_keepalive_fn;
	utun_input_func    utun_in_fn;
};

struct secreplay {
	u_int32_t count;
	u_int wsize;		
	u_int32_t seq;		
	u_int32_t lastseq;	
	caddr_t bitmap;		
	int overflow;		
};

struct secreg {
	LIST_ENTRY(secreg) chain;

	struct socket *so;
};

#ifndef IPSEC_NONBLOCK_ACQUIRE

struct secacq {
	LIST_ENTRY(secacq) chain;

	struct secasindex saidx;

	u_int32_t seq;		
	long created;		
	int count;		
};
#endif

#define SADB_KILL_INTERVAL	600	

struct key_cb {
	int key_count;
	int any_count;
};

extern struct secpolicy *keydb_newsecpolicy(void);
extern void keydb_delsecpolicy(struct secpolicy *);

extern struct secashead *keydb_newsecashead(void);

extern struct secreplay *keydb_newsecreplay(size_t);
extern void keydb_delsecreplay(struct secreplay *);

#endif 
#endif 

#endif 
