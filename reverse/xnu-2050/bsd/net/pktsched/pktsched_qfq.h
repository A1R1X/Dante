

#ifndef _NET_PKTSCHED_PKTSCHED_QFQ_H_
#define	_NET_PKTSCHED_PKTSCHED_QFQ_H_

#ifdef PRIVATE
#include <net/pktsched/pktsched.h>
#include <net/classq/classq.h>
#include <net/classq/classq_red.h>
#include <net/classq/classq_rio.h>
#include <net/classq/classq_blue.h>
#include <net/classq/classq_sfb.h>

#ifdef __cplusplus
extern "C" {
#endif

#define	QFCF_RED		0x0001	
#define	QFCF_ECN		0x0002  
#define	QFCF_RIO		0x0004  
#define	QFCF_CLEARDSCP		0x0010  
#define	QFCF_BLUE		0x0100	
#define	QFCF_SFB		0x0200	
#define	QFCF_FLOWCTL		0x0400	
#define	QFCF_DEFAULTCLASS	0x1000	
#ifdef BSD_KERNEL_PRIVATE
#define	QFCF_LAZY		0x10000000 
#endif 

#define	QFCF_USERFLAGS							\
	(QFCF_RED | QFCF_ECN | QFCF_RIO | QFCF_CLEARDSCP | QFCF_BLUE |	\
	QFCF_SFB | QFCF_FLOWCTL | QFCF_DEFAULTCLASS)

#ifdef BSD_KERNEL_PRIVATE
#define	QFCF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT" \
	"\35LAZY"
#else
#define	QFCF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT"
#endif 

#define	QFQ_MAX_CLASSES		32
#define	QFQ_MAX_WSHIFT		16	
#define	QFQ_MAX_WEIGHT		(1 << QFQ_MAX_WSHIFT)

struct qfq_classstats {
	u_int32_t		class_handle;
	u_int32_t		index;
	u_int32_t		weight;
	u_int32_t		lmax;

	u_int32_t		qlength;
	u_int32_t		qlimit;
	u_int32_t		period;
	struct pktcntr		xmitcnt;  
	struct pktcntr		dropcnt;  

	
	classq_type_t		qtype;
	union {
		
		struct red_stats	red[RIO_NDROPPREC];
		struct blue_stats	blue;
		struct sfb_stats	sfb;
	};
	classq_state_t		qstate;
};

#ifdef BSD_KERNEL_PRIVATE
#define	QFQ_DEBUG	1	

#define	QFQ_MAX_INDEX		19
#define	QFQ_MAX_WSUM		(2 * QFQ_MAX_WEIGHT)

#define	QFQ_FRAC_BITS		30	
#define	QFQ_ONE_FP		(1UL << QFQ_FRAC_BITS)
#define	QFQ_IWSUM		(QFQ_ONE_FP / QFQ_MAX_WSUM)

#define	QFQ_MTU_SHIFT		11	
#define	QFQ_MIN_SLOT_SHIFT	(QFQ_FRAC_BITS + QFQ_MTU_SHIFT - QFQ_MAX_INDEX)

enum qfq_state {
	ER = 0,				
	IR = 1,				
	EB = 2,				
	IB = 3,				
	QFQ_MAX_STATE
};

struct qfq_group;

struct qfq_class {
	u_int32_t	cl_handle;	
	class_queue_t	cl_q;		
	u_int32_t	cl_qflags;	
	union {
		void		*ptr;
		struct red	*red;	
		struct rio	*rio;	
		struct blue	*blue;	
		struct sfb	*sfb;	
	} cl_qalg;
	struct qfq_if	*cl_qif;	
	u_int32_t	cl_flags;	

	u_int64_t	cl_S, cl_F;	
	struct qfq_class *cl_next;	
	

	struct qfq_group *cl_grp;
	u_int32_t	cl_inv_w;	
	u_int32_t	cl_lmax;	

	
	u_int32_t	cl_period;	
	struct pktcntr  cl_xmitcnt;	
	struct pktcntr  cl_dropcnt;	
};

#define	cl_red	cl_qalg.red
#define	cl_rio	cl_qalg.rio
#define	cl_blue	cl_qalg.blue
#define	cl_sfb	cl_qalg.sfb

struct qfq_group {
	u_int64_t	qfg_S, qfg_F;	
	u_int8_t	qfg_slot_shift;	
	u_int8_t	qfg_index;	
	u_int8_t	qfg_front;	
	pktsched_bitmap_t qfg_full_slots; 

	
	struct qfq_class **qfg_slots;
};

#define	QFQIFF_ALTQ		0x1	

struct qfq_if {
	struct ifclassq		*qif_ifq;	
	u_int32_t		qif_flags;	
	u_int32_t		qif_throttle;	
	u_int8_t		qif_classes;	
	u_int8_t		qif_maxclasses;	
	u_int8_t		qif_maxslots;	
	struct qfq_class	*qif_default;	
	struct qfq_class	**qif_class_tbl;

	u_int64_t		qif_V;		
	u_int32_t		qif_wsum;	
#if QFQ_DEBUG
	u_int32_t		qif_i_wsum;	
	u_int32_t		qif_queued;	
	u_int32_t		qif_emptygrp;	
#endif 
	pktsched_bitmap_t	qif_bitmaps[QFQ_MAX_STATE]; 
	struct qfq_group	**qif_groups;	
};

#define	QFQIF_IFP(_qif)	((_qif)->qif_ifq->ifcq_ifp)

struct if_ifclassq_stats;

extern void qfq_init(void);
extern struct qfq_if *qfq_alloc(struct ifnet *, int, boolean_t);
extern int qfq_destroy(struct qfq_if *);
extern void qfq_purge(struct qfq_if *);
extern void qfq_event(struct qfq_if *, cqev_t);
extern int qfq_add_queue(struct qfq_if *, u_int32_t, u_int32_t, u_int32_t,
    u_int32_t, u_int32_t, struct qfq_class **);
extern int qfq_remove_queue(struct qfq_if *, u_int32_t);
extern int qfq_get_class_stats(struct qfq_if *, u_int32_t,
    struct qfq_classstats *);
extern int qfq_enqueue(struct qfq_if *, struct qfq_class *, struct mbuf *,
    struct pf_mtag *);
extern struct mbuf *qfq_dequeue(struct qfq_if *, cqdq_op_t);
extern int qfq_setup_ifclassq(struct ifclassq *, u_int32_t);
extern int qfq_teardown_ifclassq(struct ifclassq *ifq);
extern int qfq_getqstats_ifclassq(struct ifclassq *, u_int32_t,
    struct if_ifclassq_stats *);
#endif 
#ifdef __cplusplus
}
#endif
#endif 
#endif 
