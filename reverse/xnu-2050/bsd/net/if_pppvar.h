

#include <sys/appleapiopts.h>
#ifndef DONT_WARN_OBSOLETE
#warning if_pppvar.h is not used by the darwin kernel
#endif

#ifdef KERNEL_PRIVATE

#define NP_IP	0		
#define NUM_NP	1		

struct ppp_softc {
	struct	ifnet sc_if;		
	u_int	sc_flags;		
	struct	callout_handle sc_ch;	
	void	*sc_devp;		
	void	(*sc_start)(struct ppp_softc *);	
	void	(*sc_ctlp)(struct ppp_softc *); 
	void	(*sc_relinq)(struct ppp_softc *); 
	void	(*sc_setmtu)(struct ppp_softc *); 
	short	sc_mru;			
	pid_t	sc_xfer;		
	struct	ifqueue sc_rawq;	
	struct	ifqueue sc_inq;		
	struct	ifqueue sc_fastq;	
	struct	mbuf *sc_npqueue;	
	struct	mbuf **sc_npqtail;	
	struct	pppstat sc_stats;	
	enum	NPmode sc_npmode[NUM_NP]; 
	struct	compressor *sc_xcomp;	
	void	*sc_xc_state;		
	struct	compressor *sc_rcomp;	
	void	*sc_rc_state;		
	time_t	sc_last_sent;		
	time_t	sc_last_recv;		
#if PPP_FILTER
	struct	bpf_program sc_pass_filt;   
	struct	bpf_program sc_active_filt; 
#endif 
#if	VJC
	struct	slcompress *sc_comp; 	
#endif

	
	ext_accm sc_asyncmap;		
	u_int32_t	sc_rasyncmap;		
	struct	mbuf *sc_outm;		
	struct	mbuf *sc_m;		
	struct	mbuf *sc_mc;		
	char	*sc_mp;			
	short	sc_ilen;		
	u_short	sc_fcs;			
	u_short	sc_outfcs;		
	u_char	sc_rawin[16];		
	int	sc_rawin_count;		
};

extern struct ppp_softc ppp_softc[];

struct	ppp_softc *pppalloc(pid_t pid);
void	pppdealloc(struct ppp_softc *sc);
int	pppioctl(struct ppp_softc *sc, u_long cmd, caddr_t data,
		      int flag, struct proc *p);
int	pppoutput(struct ifnet *ifp, struct mbuf *m0,
		       struct sockaddr *dst, struct rtentry *rtp);
void	ppp_restart(struct ppp_softc *sc);
void	ppppktin(struct ppp_softc *sc, struct mbuf *m, int lost);
struct	mbuf *ppp_dequeue(struct ppp_softc *sc);
#endif 
