

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE
#ifdef KERNEL_PRIVATE

struct atpcb;
typedef struct atpcb gref_t;
struct atpcb {
	struct atpcb 	*atpcb_next,	
			*atpcb_prev,
			*atpcb_head;	

	struct socket 	*atpcb_socket;	
	u_char		ddptype,	
			lport,		
			rport;          
	struct at_addr  laddr,		
			raddr;		
	int		ddp_flags;	
	caddr_t		at_ppcb;	

  

	void *info;
	gbuf_t *ichead;
	gbuf_t *ictail;
	gbuf_t *rdhead;
	gbuf_t *rdtail;
	unsigned char	proto;		
	unsigned char  errno;
	unsigned short sevents;
	int pid;
	atlock_t lock;
	atevent_t event;
	atevent_t iocevent;
	int (*writeable)(gref_t *gref);
	int (*readable)(gref_t *gref);
	struct selinfo si;	

};

#define sotoatpcb(so)((struct atpcb *)(so)->so_pcb)

#define DDPFLG_CHKSUM	 0x01	
#define DDPFLG_SLFSND	 0x02	

#define DDPFLG_HDRINCL 	 0x08	
#define DDPFLG_STRIPHDR	0x200	

int	at_pcballoc(struct socket *, struct atpcb *);
int	at_pcbdetach(struct atpcb *);
int	at_pcbbind(struct atpcb *, struct sockaddr *);

int atalk_getref(struct fileproc *, int , gref_t ** , struct proc *, int);
int atalk_getref_locked(struct fileproc *, int , gref_t ** , struct proc *, int);

void atalk_notify(gref_t *, int);
void atalk_notify_sel(gref_t *);

int atalk_peek(gref_t *, unsigned char *);

void ddp_putmsg(gref_t *gref, gbuf_t *mp);
int ddp_socket_inuse(u_char, u_char);
void ddp_notify_nbp(unsigned char, int, unsigned char);

void atalk_putnext(gref_t *gref, gbuf_t *m);
void atalk_enablew(gref_t *gref);
void atalk_flush(gref_t *gref);

void at_memzone_init(void);

#endif 
#endif 
