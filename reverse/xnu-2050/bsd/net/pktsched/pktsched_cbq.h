

#ifndef _NET_PKTSCHED_PKTSCHED_CBQ_H_
#define	_NET_PKTSCHED_PKTSCHED_CBQ_H_

#ifdef PRIVATE
#include <net/pktsched/pktsched_rmclass.h>
#include <net/classq/classq.h>
#include <net/classq/classq_red.h>
#include <net/classq/classq_rio.h>
#include <net/classq/classq_blue.h>
#include <net/classq/classq_sfb.h>

#ifdef __cplusplus
extern "C" {
#endif

#define	CBQCLF_RED		RMCF_RED	
#define	CBQCLF_ECN		RMCF_ECN	
#define	CBQCLF_RIO		RMCF_RIO	
#define	CBQCLF_FLOWVALVE	RMCF_FLOWVALVE	
#define	CBQCLF_CLEARDSCP	RMCF_CLEARDSCP	
#define	CBQCLF_BORROW		0x0020		

#define	CBQCLF_WRR		RMCF_WRR	
#define	CBQCLF_EFFICIENT	RMCF_EFFICIENT	

#define	CBQCLF_ROOTCLASS	0x1000		
#define	CBQCLF_DEFCLASS		0x2000		
#define	CBQCLF_CLASSMASK	0xf000		

#define	CBQCLF_BLUE		RMCF_BLUE	
#define	CBQCLF_SFB		RMCF_SFB	
#define	CBQCLF_FLOWCTL		RMCF_FLOWCTL	

#ifdef BSD_KERNEL_PRIVATE
#define	CBQCLF_LAZY		0x10000000 
#endif 

#define	CBQCLF_USERFLAGS						   \
	(CBQCLF_RED | CBQCLF_ECN | CBQCLF_RIO | CBQCLF_FLOWVALVE |	   \
	CBQCLF_CLEARDSCP | CBQCLF_BORROW | CBQCLF_WRR | CBQCLF_EFFICIENT | \
	CBQCLF_ROOTCLASS | CBQCLF_DEFCLASS | CBQCLF_BLUE | CBQCLF_SFB |	   \
	CBQCLF_FLOWCTL)

#ifdef BSD_KERNEL_PRIVATE
#define	CBQCLF_BITS \
	"\020\1RED\2ECN\3RIO\4FLOWVALVE\5CLEARDSCP\6BORROW" \
	"\11WRR\12EFFICIENT\15ROOT\16DEFAULT\21BLUE\22SFB\23FLOWCTL\35LAZY"
#else
#define	CBQCLF_BITS \
	"\020\1RED\2ECN\3RIO\4FLOWVALVE\5CLEARDSCP\6BORROW" \
	"\11WRR\12EFFICIENT\15ROOT\16DEFAULT\21BLUE\22SFB\23FLOWCTL"
#endif 

#define	CBQ_MAXQSIZE		200
#define	CBQ_MAXPRI		RM_MAXPRIO

typedef struct cbq_classstats {
	u_int32_t	handle;
	u_int32_t	depth;

	struct pktcntr	xmit_cnt;	
	struct pktcntr	drop_cnt;	
	u_int32_t	over;		
	u_int32_t	borrows;	
	u_int32_t	overactions;	
	u_int32_t	delays;		

	
	int		priority;
	int		maxidle;
	int		minidle;
	int		offtime;
	int		qmax;
	int		ns_per_byte;
	int		wrr_allot;

	int		qcnt;		
	int		avgidle;

	
	classq_type_t	qtype;
	union {
		
		struct red_stats	red[RIO_NDROPPREC];
		struct blue_stats	blue;
		struct sfb_stats	sfb;
	};
	classq_state_t	qstate;
} class_stats_t;

#ifdef BSD_KERNEL_PRIVATE

#define	CBQ_WATCHDOG		(hz / 20)
#define	CBQ_TIMEOUT		10
#define	CBQ_LS_TIMEOUT		(20 * hz / 1000)

#define	CBQ_MAX_CLASSES	256

#define	CBQSF_ALTQ		0x1	

typedef struct cbqstate {
	int			 cbq_qlen;	
	u_int32_t		 cbq_flags;	
	struct rm_class		*cbq_class_tbl[CBQ_MAX_CLASSES];

	struct rm_ifdat		 ifnp;
	struct callout		 cbq_callout;	
} cbq_state_t;

#define	CBQS_IFP(_cs)		((_cs)->ifnp.ifq_->ifcq_ifp)

extern void cbq_init(void);
extern cbq_state_t *cbq_alloc(struct ifnet *, int, boolean_t);
extern int cbq_destroy(cbq_state_t *);
extern void cbq_purge(cbq_state_t *);
extern void cbq_event(cbq_state_t *, cqev_t);
extern int cbq_add_queue(cbq_state_t *, u_int32_t, u_int32_t, u_int32_t,
    u_int32_t, u_int32_t, u_int32_t, u_int32_t, u_int32_t, int, u_int32_t,
    u_int32_t, u_int32_t, u_int32_t, struct rm_class **);
extern int cbq_remove_queue(cbq_state_t *, u_int32_t);
extern int cbq_get_class_stats(cbq_state_t *, u_int32_t, class_stats_t *);
extern int cbq_enqueue(cbq_state_t *, struct rm_class *, struct mbuf *,
    struct pf_mtag *);
extern struct mbuf *cbq_dequeue(cbq_state_t *, cqdq_op_t);
extern int cqb_setup_ifclassq(struct ifclassq *, u_int32_t);
extern int cbq_teardown_ifclassq(struct ifclassq *);
extern int cbq_getqstats_ifclassq(struct ifclassq *, u_int32_t,
    struct if_ifclassq_stats *);
#endif 
#ifdef __cplusplus
}
#endif
#endif 
#endif 
