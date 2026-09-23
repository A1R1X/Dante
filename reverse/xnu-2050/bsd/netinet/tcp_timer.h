

#ifndef _NETINET_TCP_TIMER_H_
#define _NETINET_TCP_TIMER_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL
#include <kern/thread_call.h>
#endif 

#define	TCPT_NTIMERS	5

#define TCPT_NTIMERS_EXT	4

#define	TCPT_REXMT	0		
#define	TCPT_PERSIST	1		
#define	TCPT_KEEP	2		
#define	TCPT_2MSL	3		
#define	TCPT_DELACK	4		
#define	TCPT_MAX	4
#define	TCPT_NONE	(TCPT_MAX + 1)	

#ifdef PRIVATE

#define	TCPTV_MSL	( 15*TCP_RETRANSHZ)		
#define	TCPTV_SRTTBASE	0			

#define	TCPTV_RTOBASE	(  1*TCP_RETRANSHZ)		
#define	TCPTV_SRTTDFLT	(  1*TCP_RETRANSHZ)		

#define	TCPTV_PERSMIN	(  5*TCP_RETRANSHZ)		
#define	TCPTV_PERSMAX	( 60*TCP_RETRANSHZ)		

#define	TCPTV_KEEP_INIT	( 75*TCP_RETRANSHZ)		
#define	TCPTV_KEEP_IDLE	(120*60*TCP_RETRANSHZ)	
#define	TCPTV_KEEPINTVL	( 75*TCP_RETRANSHZ)		
#define	TCPTV_KEEPCNT	8			

#define	TCPTV_REXMTMAX	( 64*TCP_RETRANSHZ )	
#define	TCPTV_REXMTMIN	( TCP_RETRANSHZ/33 )	
#define TCPTV_UNACKWIN	( TCP_RETRANSHZ/10 )	

#define TCPTV_MAXRCVIDLE (TCP_RETRANSHZ/5 ) 	
#define TCPTV_RCVBUFIDLE (TCP_RETRANSHZ/2) 	

#define TCP_RCV_SS_PKTCOUNT     512

#define TCPTV_TWTRUNC	8			

#define	TCP_LINGERTIME	120			

#define	TCP_MAXRXTSHIFT	12			

#ifdef	TCPTIMERS
static char *tcptimers[] =
    { "REXMT", "PERSIST", "KEEP", "2MSL" , "DELACK"};
#endif

#ifdef KERNEL

#define IS_TIMER_SLOW(ind) ((ind & 0x3) != 0)

struct tcptimerlist;

struct tcptimerentry {
        LIST_ENTRY(tcptimerentry) le;	 
        uint32_t timer_start;		
	uint16_t index;			
	uint32_t runtime;		
};

LIST_HEAD(timerlisthead, tcptimerentry);

struct tcptimerlist {
	struct timerlisthead lhead;	
	lck_mtx_t *mtx;			
	lck_attr_t *mtx_attr;		
	lck_grp_t *mtx_grp;		
	lck_grp_attr_t *mtx_grp_attr;	
	uint32_t fast_quantum;		
	uint32_t slow_quantum;		
	thread_call_t call;		
	uint32_t runtime;		
	uint32_t entries;		
	uint32_t maxentries;		

	
	boolean_t running;		
#define TCP_TIMERLIST_FASTMODE 0x1
#define TCP_TIMERLIST_SLOWMODE 0x2
	uint32_t mode;			
	uint32_t pref_mode;		
	uint32_t pref_offset;		
	uint32_t idlegen;		
	struct tcptimerentry *next_te;	

};

#define TCP_FASTMODE_IDLEGEN_MAX 20	

#define TCPTV_REXMTSLOP ( TCP_RETRANSHZ/5 )	

#define TCP_ADD_REXMTSLOP(tp) (tp->t_state >= TCPS_ESTABLISHED) 

#define	TCPT_RANGESET(tv, value, tvmin, tvmax, addslop) do { \
	(tv) = ((addslop) ? tcp_rexmt_slop : 0) + (value); \
	if ((uint32_t)(tv) < (uint32_t)(tvmin)) \
		(tv) = (tvmin); \
	else if ((uint32_t)(tv) > (uint32_t)(tvmax)) \
		(tv) = (tvmax); \
} while(0)

#define TCP_KEEPIDLE(tp) \
	(tp->t_keepidle && (tp->t_inpcb->inp_socket->so_options & SO_KEEPALIVE) ? \
		tp->t_keepidle : tcp_keepidle)

#define TCP_IDLETIMEOUT(tp) \
	(((TCP_ADD_REXMTSLOP(tp)) ? 0 : tcp_rexmt_slop) + tp->t_rxtcur)

extern int tcp_keepinit;		
extern int tcp_keepidle;		
extern int tcp_keepintvl;		
extern int tcp_maxidle;			
extern int tcp_delack;			
extern int tcp_maxpersistidle;
extern int tcp_msl;
extern int tcp_ttl;			
extern int tcp_backoff[];
extern int tcp_rexmt_slop;
extern u_int32_t tcp_max_persist_timeout;	

#define OFFSET_FROM_START(tp, off) ((tcp_now + (off)) - (tp)->tentry.timer_start)

#endif 
#endif 
#endif 

