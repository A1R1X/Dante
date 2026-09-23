

#ifndef _NET_PKTSCHED_PKTSCHED_HFSC_H_
#define	_NET_PKTSCHED_PKTSCHED_HFSC_H_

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

struct service_curve {
	u_int32_t fl;	
	u_int64_t m1;	
	u_int32_t d;	
	u_int64_t m2;	
};

#define	HFSCF_M1_PCT		0x1	
#define	HFSCF_M2_PCT		0x10	

#define	HFSCF_USERFLAGS		(HFSCF_M1_PCT | HFSCF_M2_PCT)

#define	HFSC_NULLCLASS_HANDLE	0
#define	HFSC_MAX_CLASSES	64

#define	HFCF_RED		0x0001	
#define	HFCF_ECN		0x0002  
#define	HFCF_RIO		0x0004  
#define	HFCF_CLEARDSCP		0x0010  
#define	HFCF_BLUE		0x0100	
#define	HFCF_SFB		0x0200	
#define	HFCF_FLOWCTL		0x0400	
#define	HFCF_DEFAULTCLASS	0x1000	
#ifdef BSD_KERNEL_PRIVATE
#define	HFCF_RSC		0x10000 
#define	HFCF_FSC		0x20000 
#define	HFCF_USC		0x40000 
#define	HFCF_LAZY		0x10000000 
#endif 

#define	HFCF_USERFLAGS							\
	(HFCF_RED | HFCF_ECN | HFCF_RIO | HFCF_CLEARDSCP | HFCF_BLUE |	\
	HFCF_SFB | HFCF_FLOWCTL | HFCF_DEFAULTCLASS)

#ifdef BSD_KERNEL_PRIVATE
#define	HFCF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT" \
	"\21RSC\22FSC\23USC\35LAZY"
#else
#define	HFCF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT"
#endif 

#define	HFSC_REALTIMESC		1
#define	HFSC_LINKSHARINGSC	2
#define	HFSC_UPPERLIMITSC	4
#define	HFSC_DEFAULTSC		(HFSC_REALTIMESC|HFSC_LINKSHARINGSC)

struct hfsc_classstats {
	u_int32_t		class_id;
	u_int32_t		class_handle;
	struct service_curve	rsc;
	struct service_curve	fsc;
	struct service_curve	usc;	

	u_int64_t		total;	
	u_int64_t		cumul;	
					
	u_int64_t		d;		
	u_int64_t		e;		
	u_int64_t		vt;		
	u_int64_t		f;		

	
	u_int64_t		initvt;		
	u_int64_t		vtoff;		
	u_int64_t		cvtmax;		
	u_int64_t		myf;		
	u_int64_t		cfmin;		
	u_int64_t		cvtmin;		
	u_int64_t		myfadj;		
	u_int64_t		vtadj;		
	u_int64_t		cur_time;
	u_int32_t		machclk_freq;

	u_int32_t		qlength;
	u_int32_t		qlimit;
	struct pktcntr		xmit_cnt;
	struct pktcntr		drop_cnt;
	u_int32_t		period;

	u_int32_t		vtperiod;	
	u_int32_t		parentperiod;	
	int			nactive;	

	
	classq_type_t		qtype;
	union {
		
		struct red_stats	red[RIO_NDROPPREC];
		struct blue_stats	blue;
		struct sfb_stats	sfb;
	};
	classq_state_t		qstate;
};

#ifdef BSD_KERNEL_PRIVATE
#include <sys/queue.h>

struct internal_sc {
	u_int64_t	sm1;	
	u_int64_t	ism1;	
	u_int64_t	dx;	
	u_int64_t	dy;	
	u_int64_t	sm2;	
	u_int64_t	ism2;	
};

struct runtime_sc {
	u_int64_t	x;	
	u_int64_t	y;	
	u_int64_t	sm1;	
	u_int64_t	ism1;	
	u_int64_t	dx;	
	u_int64_t	dy;	
	u_int64_t	sm2;	
	u_int64_t	ism2;	
};

struct hfsc_class;
typedef TAILQ_HEAD(_eligible, hfsc_class) ellist_t;
typedef TAILQ_ENTRY(hfsc_class) elentry_t;
typedef TAILQ_HEAD(_active, hfsc_class) actlist_t;
typedef TAILQ_ENTRY(hfsc_class) actentry_t;
#define	ellist_first(s)		TAILQ_FIRST(s)
#define	actlist_first(s)	TAILQ_FIRST(s)
#define	actlist_last(s)		TAILQ_LAST(s, _active)

struct hfsc_class {
	u_int32_t	cl_id;		
	u_int32_t	cl_handle;	
	struct hfsc_if	*cl_hif;	
	u_int32_t	cl_flags;	

	struct hfsc_class *cl_parent;	
	struct hfsc_class *cl_siblings;	
	struct hfsc_class *cl_children;	

	class_queue_t	cl_q;		
	u_int32_t	cl_qflags;	
	union {
		void		*ptr;
		struct red	*red;	
		struct rio	*rio;	
		struct blue	*blue;	
		struct sfb	*sfb;	
	} cl_qalg;

	u_int64_t	cl_total;	
	u_int64_t	cl_cumul;	
					
	u_int64_t	cl_d;		
	u_int64_t	cl_e;		
	u_int64_t	cl_vt;		
	u_int64_t	cl_f;		
					
	u_int64_t	cl_myf;		
					
					
	u_int64_t	cl_myfadj;	
					
	u_int64_t	cl_cfmin;	
					
	u_int64_t	cl_cvtmin;	
					
					
	u_int64_t	cl_vtadj;	
					
	u_int64_t	cl_vtoff;	
	u_int64_t	cl_cvtmax;	

	u_int64_t	cl_initvt;	

	struct service_curve cl_rsc0;	
	struct service_curve cl_fsc0;	
	struct service_curve cl_usc0;	
	struct internal_sc cl_rsc;	
	struct internal_sc cl_fsc;	
	struct internal_sc cl_usc;	
	struct runtime_sc  cl_deadline;	
	struct runtime_sc  cl_eligible;	
	struct runtime_sc  cl_virtual;	
	struct runtime_sc  cl_ulimit;	

	u_int32_t	cl_vtperiod;	
	u_int32_t	cl_parentperiod;  
	u_int32_t	cl_nactive;	
	actlist_t	cl_actc;	

	actentry_t	cl_actlist;	
	elentry_t	cl_ellist;	

	struct {
		struct pktcntr	xmit_cnt;
		struct pktcntr	drop_cnt;
		u_int32_t period;
	} cl_stats;
};

#define	cl_red	cl_qalg.red
#define	cl_rio	cl_qalg.rio
#define	cl_blue	cl_qalg.blue
#define	cl_sfb	cl_qalg.sfb

#define	HFSCIFF_ALTQ		0x1	

struct hfsc_if {
	struct ifclassq		*hif_ifq;	
	struct hfsc_class	*hif_rootclass;		
	struct hfsc_class	*hif_defaultclass;	
	struct hfsc_class	**hif_class_tbl;
	struct hfsc_class	*hif_pollcache;	

	u_int32_t		hif_flags;	
	u_int32_t		hif_maxclasses;	
	u_int32_t		hif_classes;	
	u_int32_t		hif_packets;	
	u_int32_t		hif_classid;	
	u_int64_t		hif_eff_rate;	

	ellist_t hif_eligible;			
};

#define	HFSCIF_IFP(_hif)	((_hif)->hif_ifq->ifcq_ifp)

extern void hfsc_init(void);
extern struct hfsc_if *hfsc_alloc(struct ifnet *, int, boolean_t);
extern int hfsc_destroy(struct hfsc_if *);
extern void hfsc_purge(struct hfsc_if *);
extern void hfsc_event(struct hfsc_if *, cqev_t);
extern int hfsc_add_queue(struct hfsc_if *, struct service_curve *,
    struct service_curve *, struct service_curve *, u_int32_t, int,
    u_int32_t, u_int32_t, struct hfsc_class **);
extern int hfsc_remove_queue(struct hfsc_if *, u_int32_t);
extern int hfsc_get_class_stats(struct hfsc_if *, u_int32_t,
    struct hfsc_classstats *);
extern int hfsc_enqueue(struct hfsc_if *, struct hfsc_class *,
    struct mbuf *, struct pf_mtag *);
extern struct mbuf *hfsc_dequeue(struct hfsc_if *, cqdq_op_t);
extern int hfsc_setup_ifclassq(struct ifclassq *, u_int32_t);
extern int hfsc_teardown_ifclassq(struct ifclassq *);
extern int hfsc_getqstats_ifclassq(struct ifclassq *, u_int32_t,
    struct if_ifclassq_stats *);
#endif 

#ifdef __cplusplus
}
#endif
#endif 
#endif 
