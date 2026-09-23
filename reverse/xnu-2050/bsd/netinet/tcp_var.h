

#ifndef _NETINET_TCP_VAR_H_
#define _NETINET_TCP_VAR_H_
#include <sys/appleapiopts.h>
#include <sys/queue.h>
#include <netinet/in_pcb.h>
#include <netinet/tcp_timer.h>

#if defined(__LP64__)
#define _TCPCB_PTR(x)			u_int32_t
#define _TCPCB_LIST_HEAD(name, type)	\
struct name {				\
	u_int32_t	lh_first;	\
};
#else
#define _TCPCB_PTR(x)			x
#define _TCPCB_LIST_HEAD(name, type)	LIST_HEAD(name, type)
#endif

#define TCP_RETRANSHZ	1000			
#define TCP_TIMERHZ	100		

#define TCP_FASTTIMER_QUANTUM   TCP_TIMERHZ	
#define TCP_SLOWTIMER_QUANTUM   TCP_RETRANSHZ / PR_SLOWHZ	

#define TCP_RETRANSHZ_TO_USEC 1000

#ifdef KERNEL_PRIVATE
#define N_TIME_WAIT_SLOTS   128     	

#define N_RTT_BASE	5

#define MIN_IAJ_WIN 4

#define ALLOWED_IAJ 5

#define IAJ_IGNORE_PKTCNT 40

#define ACC_IAJ_HIGH_THRESH 100

#define ACC_IAJ_REACT_LIMIT 200

#define RESET_IAJ_SIZE_THRESH 20

struct tseg_qent {
	LIST_ENTRY(tseg_qent) tqe_q;
	int	tqe_len;		
	struct	tcphdr *tqe_th;		
	struct	mbuf	*tqe_m;		
};
LIST_HEAD(tsegqe_head, tseg_qent);
extern int	tcp_reass_maxseg;
extern int	tcp_reass_qsize;
#ifdef MALLOC_DECLARE
MALLOC_DECLARE(M_TSEGQ);
#endif

struct sackblk {
	tcp_seq start;		
	tcp_seq end;		
};

struct sackhole {
	tcp_seq start;		
	tcp_seq end;		
	tcp_seq rxmit;		
	TAILQ_ENTRY(sackhole) scblink;	
};

struct sackhint {
	struct sackhole	*nexthole;
	int	sack_bytes_rexmit;
};

struct tcptemp {
	u_char	tt_ipgen[40]; 
	struct	tcphdr tt_t;
};

struct bwmeas {
	tcp_seq bw_start;		
	uint32_t bw_ts;		
	uint32_t bw_size;		
	uint32_t bw_minsizepkts;	
	uint32_t bw_maxsizepkts;	
	uint32_t bw_minsize;	
	uint32_t bw_maxsize;	
	uint32_t bw_sndbw;		
};

#define tcp6cb		tcpcb  

struct tcpcb {
	struct	tsegqe_head t_segq;
	int	t_dupacks;		
	uint32_t t_timer[TCPT_NTIMERS];	
	struct tcptimerentry tentry;	

	struct	inpcb *t_inpcb;		
	int	t_state;		
	u_int	t_flags;
#define	TF_ACKNOW	0x00001		
#define	TF_DELACK	0x00002		
#define	TF_NODELAY	0x00004		
#define	TF_NOOPT	0x00008		
#define	TF_SENTFIN	0x00010		
#define	TF_REQ_SCALE	0x00020		
#define	TF_RCVD_SCALE	0x00040		
#define	TF_REQ_TSTMP	0x00080		
#define	TF_RCVD_TSTMP	0x00100		
#define	TF_SACK_PERMIT	0x00200		
#define	TF_NEEDSYN	0x00400		
#define	TF_NEEDFIN	0x00800		
#define	TF_NOPUSH	0x01000		
#define	TF_REQ_CC	0x02000		
#define	TF_RCVD_CC	0x04000		
#define	TF_SENDCCNEW	0x08000		
#define	TF_MORETOCOME	0x10000		
#define	TF_LOCAL	0x20000		
#define	TF_RXWIN0SENT	0x40000		
#define	TF_SLOWLINK	0x80000		
#define	TF_LASTIDLE	0x100000	
#define	TF_FASTRECOVERY	0x200000	
#define	TF_WASFRECOVERY	0x400000	
#define	TF_SIGNATURE	0x800000	
#define	TF_MAXSEGSNT	0x1000000	
#define TF_PMTUD	0x4000000	
#define	TF_CLOSING	0x8000000	
#define TF_TSO		0x10000000	
#define TF_BLACKHOLE	0x20000000	
#define TF_TIMER_ONLIST 0x40000000	
#define TF_STRETCHACK	0x80000000	

	int	t_force;		

	tcp_seq	snd_una;		
	tcp_seq	snd_max;		

	tcp_seq	snd_nxt;		
	tcp_seq	snd_up;			

	tcp_seq	snd_wl1;		
	tcp_seq	snd_wl2;		
	tcp_seq	iss;			
	tcp_seq	irs;			

	tcp_seq	rcv_nxt;		
	tcp_seq	rcv_adv;		
	u_int32_t	rcv_wnd;		
	tcp_seq	rcv_up;			

	u_int32_t	snd_wnd;		
	u_int32_t	snd_cwnd;		
	u_int32_t	snd_ssthresh;		

	tcp_seq	snd_recover;		

	u_int	t_maxopd;		

	u_int32_t	t_rcvtime;	
	u_int32_t	t_starttime;	
	int	t_rtttime;		
	tcp_seq	t_rtseq;		

	u_int32_t rfbuf_ts;		
	u_int32_t rfbuf_cnt;		

	int	t_rxtcur;		
	u_int	t_maxseg;		
	int	t_srtt;			
	int	t_rttvar;		

	int	t_rxtshift;		
	u_int	t_rttmin;		
	u_int	t_rttbest;		
	u_int	t_rttcur;		
	u_int32_t	t_rttupdated;		
	u_int32_t	rxt_conndroptime;	
	u_int32_t	rxt_start;		
	u_int32_t	max_sndwnd;		

	int	t_softerror;		

	char	t_oobflags;		
	char	t_iobc;			
#define	TCPOOB_HAVEDATA	0x01
#define	TCPOOB_HADDATA	0x02

	u_char	snd_scale;		
	u_char	rcv_scale;		
	u_char	request_r_scale;	
	u_char	requested_s_scale;
	u_int16_t	tcp_cc_index;	
	u_int32_t	ts_recent;		

	u_int32_t	ts_recent_age;		
	tcp_seq	last_ack_sent;

	tcp_cc	cc_send;		
	tcp_cc	cc_recv;		

	u_int32_t	t_bytes_acked;		

	u_int32_t	snd_cwnd_prev;		
	u_int32_t	snd_ssthresh_prev;	
	u_int32_t	t_badrxtwin;		

	int     t_keepidle;		
	int	t_lastchain;		
	int	t_unacksegs;		
	u_int32_t	t_persist_timeout;	
	u_int32_t	t_persist_stop;		
	u_int32_t	t_notsent_lowat;	

	u_int32_t	rcv_reset;
	u_int32_t	rcv_pps;
	u_int32_t	rcv_byps;
	u_int32_t	rcv_maxbyps;

	u_int32_t	rcv_unackwin;	
	u_int32_t	rcv_by_unackwin; 
	u_int16_t	rcv_waitforss;	
	u_int16_t		ecn_flags;
#define TE_SETUPSENT		0x01	
#define TE_SETUPRECEIVED	0x02	
#define TE_SENDIPECT		0x04	
#define TE_SENDCWR		0x08	
#define TE_SENDECE		0x10	
#define TE_ECN_ON		(TE_SETUPSENT | TE_SETUPRECEIVED) 

	tcp_seq	snd_recover_prev;	

	u_int32_t	rcv_second;		

	int	sack_enable;		
	int	snd_numholes;		
	TAILQ_HEAD(sackhole_head, sackhole) snd_holes;
						
	tcp_seq	snd_fack;		
	int	rcv_numsacks;		
	struct sackblk sackblks[MAX_SACK_BLKS]; 
	tcp_seq sack_newdata;		

	struct sackhint	sackhint;	
	
	u_int32_t	t_pktlist_sentlen; 
	struct mbuf	*t_pktlist_head; 
	struct mbuf	*t_pktlist_tail; 

	int		t_keepinit; 
	u_int32_t	tso_max_segment_size;	
	u_int 		t_pmtud_saved_maxopd;	
	
	struct
	{
		u_int32_t	rxduplicatebytes;
		u_int32_t	rxoutoforderbytes;
		u_int32_t	txretransmitbytes;
		u_int32_t	unused_pad_to_8;
	} t_stat;
	
	
	uint32_t	rtt_hist[N_RTT_BASE];	
	uint32_t	rtt_count;		
	uint32_t	bg_ssthresh;		
	uint32_t	t_flagsext;		
#define TF_RXTFINDROP	0x1			
#define TF_RCVUNACK_WAITSS	0x2		
#define TF_BWMEAS_INPROGRESS	0x4		
#define TF_MEASURESNDBW		0x8		
#define TF_LRO_OFFLOADED	0x10		
#if TRAFFIC_MGT
	
	uint32_t 	iaj_rcv_ts;		
	uint16_t	iaj_size;		
	uint16_t	iaj_small_pkt;		
	uint16_t	iaj_pktcnt;		
	uint16_t	acc_iaj;		
	tcp_seq 	iaj_rwintop;		
	uint32_t	avg_iaj;		
	uint32_t	std_dev_iaj;		
#endif 
	struct bwmeas	*t_bwmeas;		 
	uint32_t	t_lropktlen;		
	tcp_seq		t_idleat;		
};

#define IN_FASTRECOVERY(tp)	(tp->t_flags & TF_FASTRECOVERY)

#define ENTER_FASTRECOVERY(_tp_) do {				\
	(_tp_)->t_flags |= TF_FASTRECOVERY;			\
	if (INP_IS_FLOW_CONTROLLED((_tp_)->t_inpcb))		\
		inp_reset_fc_state((_tp_)->t_inpcb);		\
} while(0)

#define EXIT_FASTRECOVERY(tp)	tp->t_flags &= ~TF_FASTRECOVERY

#if CONFIG_DTRACE
enum tcp_cc_event {
	TCP_CC_CWND_INIT,
	TCP_CC_INSEQ_ACK_RCVD,
	TCP_CC_ACK_RCVD,
	TCP_CC_ENTER_FASTRECOVERY,
	TCP_CC_IN_FASTRECOVERY,
	TCP_CC_EXIT_FASTRECOVERY,
	TCP_CC_PARTIAL_ACK,
	TCP_CC_IDLE_TIMEOUT,
	TCP_CC_REXMT_TIMEOUT,
	TCP_CC_ECN_RCVD,
	TCP_CC_BAD_REXMT_RECOVERY,
	TCP_CC_OUTPUT_ERROR,
	TCP_CC_CHANGE_ALGO,
	TCP_CC_FLOW_CONTROL,
	TCP_CC_SUSPEND
};
#endif 

struct tcpopt {
	u_int32_t	to_flags;		
#define TOF_TS		0x0001		
#define	TOF_MSS		0x0010
#define	TOF_SCALE	0x0020
#define	TOF_SIGNATURE	0x0040	
#define	TOF_SIGLEN	0x0080	
#define	TOF_SACK	0x0100		
	u_int32_t		to_tsval;
	u_int32_t		to_tsecr;
	u_int16_t	to_mss;
	u_int8_t	to_requested_s_scale;
	u_int8_t	to_nsacks;	
	u_char		*to_sacks;	
};

struct rmxp_tao {
	tcp_cc	tao_cc;			
	tcp_cc	tao_ccsent;		
	u_short	tao_mssopt;		
#ifdef notyet
	u_short	tao_flags;		
#define	TAOF_DONT	0x0001		
#define	TAOF_OK		0x0002		
#define	TAOF_UNDEF	0		
#endif 
};
#define rmx_taop(r)	((struct rmxp_tao *)(r).rmx_filler)

#define	intotcpcb(ip)	((struct tcpcb *)(ip)->inp_ppcb)
#define	sototcpcb(so)	(intotcpcb(sotoinpcb(so)))

#define	TCP_RTT_SCALE		32	
#define	TCP_RTT_SHIFT		5	
#define	TCP_RTTVAR_SCALE	16	
#define	TCP_RTTVAR_SHIFT	4	
#define	TCP_DELTA_SHIFT		2	

#define	TCP_REXMTVAL(tp) \
	max((tp)->t_rttmin, (((tp)->t_srtt >> (TCP_RTT_SHIFT - TCP_DELTA_SHIFT))  \
	  + (tp)->t_rttvar) >> TCP_DELTA_SHIFT)

struct otcpcb {
#else
struct tseg_qent;
_TCPCB_LIST_HEAD(tsegqe_head, tseg_qent);

struct tcpcb {
#endif 
#if defined(KERNEL_PRIVATE)
	u_int32_t t_segq;
#else
	struct	tsegqe_head t_segq;
#endif 
	int	t_dupacks;		
	u_int32_t unused;		

	int	t_timer[TCPT_NTIMERS_EXT];	

	_TCPCB_PTR(struct inpcb *) t_inpcb;	
	int	t_state;		
	u_int	t_flags;
#define	TF_ACKNOW	0x00001		
#define	TF_DELACK	0x00002		
#define	TF_NODELAY	0x00004		
#define	TF_NOOPT	0x00008		
#define	TF_SENTFIN	0x00010		
#define	TF_REQ_SCALE	0x00020		
#define	TF_RCVD_SCALE	0x00040		
#define	TF_REQ_TSTMP	0x00080		
#define	TF_RCVD_TSTMP	0x00100		
#define	TF_SACK_PERMIT	0x00200		
#define	TF_NEEDSYN	0x00400		
#define	TF_NEEDFIN	0x00800		
#define	TF_NOPUSH	0x01000		
#define	TF_REQ_CC	0x02000		
#define	TF_RCVD_CC	0x04000		
#define	TF_SENDCCNEW	0x08000		
#define	TF_MORETOCOME	0x10000		
#define	TF_LQ_OVERFLOW	0x20000		
#define	TF_RXWIN0SENT	0x40000		
#define	TF_SLOWLINK	0x80000		

	int	t_force;		

	tcp_seq	snd_una;		
	tcp_seq	snd_max;		

	tcp_seq	snd_nxt;		
	tcp_seq	snd_up;			

	tcp_seq	snd_wl1;		
	tcp_seq	snd_wl2;		
	tcp_seq	iss;			
	tcp_seq	irs;			

	tcp_seq	rcv_nxt;		
	tcp_seq	rcv_adv;		
	u_int32_t rcv_wnd;		
	tcp_seq	rcv_up;			

	u_int32_t snd_wnd;		
	u_int32_t snd_cwnd;		
	u_int32_t snd_ssthresh;		

	u_int	t_maxopd;		

	u_int32_t t_rcvtime;		
	u_int32_t t_starttime;		
	int	t_rtttime;		
	tcp_seq	t_rtseq;		

	int	t_rxtcur;		
	u_int	t_maxseg;		
	int	t_srtt;			
	int	t_rttvar;		

	int	t_rxtshift;		
	u_int	t_rttmin;		
	u_int32_t t_rttupdated;		
	u_int32_t max_sndwnd;		

	int	t_softerror;		

	char	t_oobflags;		
	char	t_iobc;			
#define	TCPOOB_HAVEDATA	0x01
#define	TCPOOB_HADDATA	0x02

	u_char	snd_scale;		
	u_char	rcv_scale;		
	u_char	request_r_scale;	
	u_char	requested_s_scale;
	u_int32_t ts_recent;		

	u_int32_t ts_recent_age;	
	tcp_seq	last_ack_sent;

	tcp_cc	cc_send;		
	tcp_cc	cc_recv;		
	tcp_seq	snd_recover;		

	u_int32_t snd_cwnd_prev;	
	u_int32_t snd_ssthresh_prev;	
	u_int32_t t_badrxtwin;		
};

struct	tcpstat {
	u_int32_t	tcps_connattempt;	
	u_int32_t	tcps_accepts;		
	u_int32_t	tcps_connects;		
	u_int32_t	tcps_drops;		
	u_int32_t	tcps_conndrops;		
	u_int32_t	tcps_closed;		
	u_int32_t	tcps_segstimed;		
	u_int32_t	tcps_rttupdated;	
	u_int32_t	tcps_delack;		
	u_int32_t	tcps_timeoutdrop;	
	u_int32_t	tcps_rexmttimeo;	
	u_int32_t	tcps_persisttimeo;	
	u_int32_t	tcps_keeptimeo;		
	u_int32_t	tcps_keepprobe;		
	u_int32_t	tcps_keepdrops;		

	u_int32_t	tcps_sndtotal;		
	u_int32_t	tcps_sndpack;		
	u_int32_t	tcps_sndbyte;		
	u_int32_t	tcps_sndrexmitpack;	
	u_int32_t	tcps_sndrexmitbyte;	
	u_int32_t	tcps_sndacks;		
	u_int32_t	tcps_sndprobe;		
	u_int32_t	tcps_sndurg;		
	u_int32_t	tcps_sndwinup;		
	u_int32_t	tcps_sndctrl;		

	u_int32_t	tcps_rcvtotal;		
	u_int32_t	tcps_rcvpack;		
	u_int32_t	tcps_rcvbyte;		
	u_int32_t	tcps_rcvbadsum;		
	u_int32_t	tcps_rcvbadoff;		
	u_int32_t	tcps_rcvmemdrop;	
	u_int32_t	tcps_rcvshort;		
	u_int32_t	tcps_rcvduppack;	
	u_int32_t	tcps_rcvdupbyte;	
	u_int32_t	tcps_rcvpartduppack;	
	u_int32_t	tcps_rcvpartdupbyte;	
	u_int32_t	tcps_rcvoopack;		
	u_int32_t	tcps_rcvoobyte;		
	u_int32_t	tcps_rcvpackafterwin;	
	u_int32_t	tcps_rcvbyteafterwin;	
	u_int32_t	tcps_rcvafterclose;	
	u_int32_t	tcps_rcvwinprobe;	
	u_int32_t	tcps_rcvdupack;		
	u_int32_t	tcps_rcvacktoomuch;	
	u_int32_t	tcps_rcvackpack;	
	u_int32_t	tcps_rcvackbyte;	
	u_int32_t	tcps_rcvwinupd;		
	u_int32_t	tcps_pawsdrop;		
	u_int32_t	tcps_predack;		
	u_int32_t	tcps_preddat;		
	u_int32_t	tcps_pcbcachemiss;
	u_int32_t	tcps_cachedrtt;		
	u_int32_t	tcps_cachedrttvar;	
	u_int32_t	tcps_cachedssthresh;	
	u_int32_t	tcps_usedrtt;		
	u_int32_t	tcps_usedrttvar;	
	u_int32_t	tcps_usedssthresh;	
	u_int32_t	tcps_persistdrop;	
	u_int32_t	tcps_badsyn;		
	u_int32_t	tcps_mturesent;		
	u_int32_t	tcps_listendrop;	

	
	u_int32_t	tcps_minmssdrops;	
	u_int32_t	tcps_sndrexmitbad;	
	u_int32_t	tcps_badrst;		

	u_int32_t	tcps_sc_added;		
	u_int32_t	tcps_sc_retransmitted;	
	u_int32_t	tcps_sc_dupsyn;		
	u_int32_t	tcps_sc_dropped;	
	u_int32_t	tcps_sc_completed;	
	u_int32_t	tcps_sc_bucketoverflow;	
	u_int32_t	tcps_sc_cacheoverflow;	
	u_int32_t	tcps_sc_reset;		
	u_int32_t	tcps_sc_stale;		
	u_int32_t	tcps_sc_aborted;	
	u_int32_t	tcps_sc_badack;		
	u_int32_t	tcps_sc_unreach;	
	u_int32_t	tcps_sc_zonefail;	
	u_int32_t	tcps_sc_sendcookie;	
	u_int32_t	tcps_sc_recvcookie;	

	u_int32_t	tcps_hc_added;		
	u_int32_t	tcps_hc_bucketoverflow;	

	
	u_int32_t	tcps_sack_recovery_episode; 
	u_int32_t 	tcps_sack_rexmits;	    
	u_int32_t 	tcps_sack_rexmit_bytes;	    
	u_int32_t 	tcps_sack_rcv_blocks;	    
	u_int32_t 	tcps_sack_send_blocks;	    
	u_int32_t 	tcps_sack_sboverflow;	    

	u_int32_t	tcps_bg_rcvtotal;	
	u_int32_t	tcps_rxtfindrop;	
	u_int32_t	tcps_fcholdpacket;	

	
	u_int32_t	tcps_coalesced_pack;	
	u_int32_t	tcps_flowtbl_full;	
	u_int32_t	tcps_flowtbl_collision;	
	u_int32_t	tcps_lro_twopack;	
	u_int32_t	tcps_lro_multpack;	
	u_int32_t	tcps_lro_largepack;	
};

struct tcpstat_local {
	u_int64_t badformat;
	u_int64_t unspecv6;
	u_int64_t synfin;
	u_int64_t badformatipsec;
	u_int64_t noconnnolist;
	u_int64_t noconnlist;
	u_int64_t listbadsyn;
	u_int64_t icmp6unreach;
	u_int64_t deprecate6;
	u_int64_t ooopacket;
	u_int64_t rstinsynrcv;
	u_int64_t dospacket;
	u_int64_t cleanup;
	u_int64_t synwindow;
};

#pragma pack(4)

struct  xtcpcb {
        u_int32_t       xt_len;
#ifdef KERNEL_PRIVATE
        struct  inpcb_compat    xt_inp;
#else
        struct  inpcb   xt_inp;
#endif
#ifdef KERNEL_PRIVATE
        struct  otcpcb  xt_tp;
#else
        struct  tcpcb   xt_tp;
#endif
        struct  xsocket xt_socket;
        u_quad_t        xt_alignment_hack;
};

#if !CONFIG_EMBEDDED

struct  xtcpcb64 {
        u_int32_t      		xt_len;
        struct xinpcb64		xt_inpcb;

        u_int64_t t_segq;
        int     t_dupacks;              

        int t_timer[TCPT_NTIMERS_EXT];  

        int     t_state;                
        u_int   t_flags;

        int     t_force;                

        tcp_seq snd_una;                
        tcp_seq snd_max;                

        tcp_seq snd_nxt;                
        tcp_seq snd_up;                 

        tcp_seq snd_wl1;                
        tcp_seq snd_wl2;                
        tcp_seq iss;                    
        tcp_seq irs;                    

        tcp_seq rcv_nxt;                
        tcp_seq rcv_adv;                
        u_int32_t rcv_wnd;              
        tcp_seq rcv_up;                 

        u_int32_t snd_wnd;              
        u_int32_t snd_cwnd;             
        u_int32_t snd_ssthresh;         

        u_int   t_maxopd;               

        u_int32_t t_rcvtime;            
        u_int32_t t_starttime;          
        int     t_rtttime;              
        tcp_seq t_rtseq;                

        int     t_rxtcur;               
        u_int   t_maxseg;               
        int     t_srtt;                 
        int     t_rttvar;               

        int     t_rxtshift;             
        u_int   t_rttmin;               
        u_int32_t t_rttupdated;         
        u_int32_t max_sndwnd;           

        int     t_softerror;            

        char    t_oobflags;             
        char    t_iobc;                 

        u_char  snd_scale;              
        u_char  rcv_scale;              
        u_char  request_r_scale;        
        u_char  requested_s_scale;
        u_int32_t ts_recent;            

        u_int32_t ts_recent_age;        
        tcp_seq last_ack_sent;

        tcp_cc  cc_send;                
        tcp_cc  cc_recv;                
        tcp_seq snd_recover;            

        u_int32_t snd_cwnd_prev;        
        u_int32_t snd_ssthresh_prev;    
        u_int32_t t_badrxtwin;          

        u_quad_t		xt_alignment_hack;
};

#endif 

#ifdef PRIVATE

struct  xtcpcb_n {
	u_int32_t      		xt_len;
	u_int32_t			xt_kind;		

	u_int64_t t_segq;
	int     t_dupacks;              
	
	int t_timer[TCPT_NTIMERS_EXT];  
	
	int     t_state;                
	u_int   t_flags;
	
	int     t_force;                
	
	tcp_seq snd_una;                
	tcp_seq snd_max;                

	tcp_seq snd_nxt;                
	tcp_seq snd_up;                 
	
	tcp_seq snd_wl1;                
	tcp_seq snd_wl2;                
	tcp_seq iss;                    
	tcp_seq irs;                    
	
	tcp_seq rcv_nxt;                
	tcp_seq rcv_adv;                
	u_int32_t rcv_wnd;              
	tcp_seq rcv_up;                 
	
	u_int32_t snd_wnd;              
	u_int32_t snd_cwnd;             
	u_int32_t snd_ssthresh;         

	u_int   t_maxopd;               
	
	u_int32_t t_rcvtime;            
	u_int32_t t_starttime;          
	int     t_rtttime;              
	tcp_seq t_rtseq;                
	
	int     t_rxtcur;               
	u_int   t_maxseg;               
	int     t_srtt;                 
	int     t_rttvar;               
	
	int     t_rxtshift;             
	u_int   t_rttmin;               
	u_int32_t t_rttupdated;         
	u_int32_t max_sndwnd;           
	
	int     t_softerror;            
	
	char    t_oobflags;             
	char    t_iobc;                 
	
	u_char  snd_scale;              
	u_char  rcv_scale;              
	u_char  request_r_scale;        
	u_char  requested_s_scale;
	u_int32_t ts_recent;            
	
	u_int32_t ts_recent_age;        
	tcp_seq last_ack_sent;
	
	tcp_cc  cc_send;                
	tcp_cc  cc_recv;                
	tcp_seq snd_recover;            
	
	u_int32_t snd_cwnd_prev;        
	u_int32_t snd_ssthresh_prev;    
	u_int32_t t_badrxtwin;          
};

#endif 

#pragma pack()

#define	TCPCTL_DO_RFC1323	1	
#define	TCPCTL_DO_RFC1644	2	
#define	TCPCTL_MSSDFLT		3	
#define TCPCTL_STATS		4	
#define	TCPCTL_RTTDFLT		5	
#define	TCPCTL_KEEPIDLE		6	
#define	TCPCTL_KEEPINTVL	7	
#define	TCPCTL_SENDSPACE	8	
#define	TCPCTL_RECVSPACE	9	
#define	TCPCTL_KEEPINIT		10	
#define	TCPCTL_PCBLIST		11	
#define	TCPCTL_DELACKTIME	12	
#define	TCPCTL_V6MSSDFLT	13	
#define	TCPCTL_MAXID		14

#ifdef KERNEL_PRIVATE
#define	TCP_PKTLIST_CLEAR(tp) {						\
	(tp)->t_pktlist_head = (tp)->t_pktlist_tail = NULL;		\
	(tp)->t_lastchain = (tp)->t_pktlist_sentlen = 0;		\
}

#define TCPCTL_NAMES { \
	{ 0, 0 }, \
	{ "rfc1323", CTLTYPE_INT }, \
	{ "rfc1644", CTLTYPE_INT }, \
	{ "mssdflt", CTLTYPE_INT }, \
	{ "stats", CTLTYPE_STRUCT }, \
	{ "rttdflt", CTLTYPE_INT }, \
	{ "keepidle", CTLTYPE_INT }, \
	{ "keepintvl", CTLTYPE_INT }, \
	{ "sendspace", CTLTYPE_INT }, \
	{ "recvspace", CTLTYPE_INT }, \
	{ "keepinit", CTLTYPE_INT }, \
	{ "pcblist", CTLTYPE_STRUCT }, \
	{ "delacktime", CTLTYPE_INT }, \
	{ "v6mssdflt", CTLTYPE_INT }, \
}

#ifdef SYSCTL_DECL
SYSCTL_DECL(_net_inet_tcp);
#endif 

extern	struct inpcbhead tcb;		
extern	struct inpcbinfo tcbinfo;
extern	struct tcpstat tcpstat;	
extern	int tcp_mssdflt;	
extern	int tcp_minmss;
extern	int tcp_minmssoverload;
extern	int ss_fltsz;
extern	int ss_fltsz_local;
extern 	int tcp_do_rfc3390;		
#ifdef __APPLE__
extern	u_int32_t tcp_now;		 
extern struct timeval tcp_uptime;
extern lck_spin_t *tcp_uptime_lock;

extern	int tcp_delack_enabled;
#endif 

extern	int tcp_do_sack;	

#if CONFIG_IFEF_NOWINDOWSCALE
extern int tcp_obey_ifef_nowindowscale;
#endif

void	 tcp_canceltimers(struct tcpcb *);
struct tcpcb *
	 tcp_close(struct tcpcb *);
void	 tcp_ctlinput(int, struct sockaddr *, void *);
int	 tcp_ctloutput(struct socket *, struct sockopt *);
struct tcpcb *
	 tcp_drop(struct tcpcb *, int);
void	 tcp_drain(void);
void	 tcp_getrt_rtt(struct tcpcb *tp, struct rtentry *rt);
struct rmxp_tao *
	 tcp_gettaocache(struct inpcb *);
void	 tcp_init(void) __attribute__((section("__TEXT, initcode")));
void	 tcp_input(struct mbuf *, int);
void	 tcp_mss(struct tcpcb *, int, unsigned int);
int	 tcp_mssopt(struct tcpcb *);
void	 tcp_drop_syn_sent(struct inpcb *, int);
void	 tcp_mtudisc(struct inpcb *, int);
struct tcpcb *
	 tcp_newtcpcb(struct inpcb *);
int	 tcp_output(struct tcpcb *);
void	 tcp_respond(struct tcpcb *, void *,
	    struct tcphdr *, struct mbuf *, tcp_seq, tcp_seq, int,
	    unsigned int, unsigned int);
struct rtentry *tcp_rtlookup(struct inpcb *, unsigned int);
void	 tcp_setpersist(struct tcpcb *);
void	 tcp_slowtimo(void);
void 	 tcp_check_timer_state(struct tcpcb *tp);
void	 tcp_run_timerlist(void *arg1, void *arg2);

struct tcptemp *
	 tcp_maketemplate(struct tcpcb *);
void	 tcp_fillheaders(struct tcpcb *, void *, void *);
struct tcpcb *
	 tcp_timers(struct tcpcb *, int);
void	 tcp_trace(int, int, struct tcpcb *, void *, struct tcphdr *, int);

void tcp_sack_doack(struct tcpcb *, struct tcpopt *, tcp_seq);
void	 tcp_update_sack_list(struct tcpcb *tp, tcp_seq rcv_laststart, tcp_seq rcv_lastend);
void	 tcp_clean_sackreport(struct tcpcb *tp);
void	 tcp_sack_adjust(struct tcpcb *tp);
struct sackhole *tcp_sack_output(struct tcpcb *tp, int *sack_bytes_rexmt);
void	 tcp_sack_partialack(struct tcpcb *, struct tcphdr *);
void	 tcp_free_sackholes(struct tcpcb *tp);
int32_t	 tcp_sbspace(struct tcpcb *tp);
void	 tcp_set_tso(struct tcpcb *tp, struct ifnet *ifp);
void	 tcp_reset_stretch_ack(struct tcpcb *tp);
void	 tcp_get_ports_used(unsigned int , uint8_t *);
uint32_t tcp_count_opportunistic(unsigned int ifindex, u_int32_t flags);
void	 tcp_set_max_rwinscale(struct tcpcb *tp, struct socket *so);
u_int8_t tcp_cansbgrow(struct sockbuf *sb);
struct bwmeas* tcp_bwmeas_alloc(struct tcpcb *tp);
void tcp_bwmeas_free(struct tcpcb *tp);

extern void tcp_set_background_cc(struct socket *);
extern void tcp_set_foreground_cc(struct socket *);
extern void tcp_set_recv_bg(struct socket *);
extern void tcp_clear_recv_bg(struct socket *);
#define	IS_TCP_RECV_BG(_so)	\
	((_so)->so_traffic_mgt_flags & TRAFFIC_MGT_TCP_RECVBG)

#if TRAFFIC_MGT
#define CLEAR_IAJ_STATE(_tp_) (_tp_)->iaj_rcv_ts = 0
void	 reset_acc_iaj(struct tcpcb *tp);
#endif 

int	 tcp_lock (struct socket *, int, void *);
int	 tcp_unlock (struct socket *, int, void *);
void	 calculate_tcp_clock(void);

#ifdef _KERN_LOCKS_H_
lck_mtx_t *	 tcp_getlock (struct socket *, int);
#else
void *	 tcp_getlock (struct socket *, int);
#endif

extern	struct pr_usrreqs tcp_usrreqs;
extern	u_int32_t tcp_sendspace;
extern	u_int32_t tcp_recvspace;
tcp_seq tcp_new_isn(struct tcpcb *);

#endif 

#endif 
