

#ifndef _NET_PKTSCHED_PKTSCHED_PRIQ_H_
#define	_NET_PKTSCHED_PKTSCHED_PRIQ_H_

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

#define	PRIQ_MAXPRI	16	

#define	PRCF_RED		0x0001	
#define	PRCF_ECN		0x0002  
#define	PRCF_RIO		0x0004  
#define	PRCF_CLEARDSCP		0x0010  
#define	PRCF_BLUE		0x0100	
#define	PRCF_SFB		0x0200	
#define	PRCF_FLOWCTL		0x0400	
#define	PRCF_DEFAULTCLASS	0x1000	
#ifdef BSD_KERNEL_PRIVATE
#define	PRCF_LAZY		0x10000000 
#endif 

#define	PRCF_USERFLAGS							\
	(PRCF_RED | PRCF_ECN | PRCF_RIO | PRCF_CLEARDSCP | PRCF_BLUE |	\
	PRCF_SFB | PRCF_FLOWCTL | PRCF_DEFAULTCLASS)

#ifdef BSD_KERNEL_PRIVATE
#define	PRCF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT" \
	"\35LAZY"
#else
#define	PRCF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT"
#endif 

struct priq_classstats {
	u_int32_t		class_handle;
	u_int32_t		priority;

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
struct priq_class {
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
	int32_t		cl_pri;		
	u_int32_t	cl_flags;	
	struct priq_if	*cl_pif;	

	
	u_int32_t	cl_period;	
	struct pktcntr  cl_xmitcnt;	
	struct pktcntr  cl_dropcnt;	
};

#define	cl_red	cl_qalg.red
#define	cl_rio	cl_qalg.rio
#define	cl_blue	cl_qalg.blue
#define	cl_sfb	cl_qalg.sfb

#define	PRIQIFF_ALTQ		0x1	

struct priq_if {
	struct ifclassq		*pif_ifq;	
	int			pif_maxpri;	
	u_int32_t		pif_flags;	
	u_int32_t		pif_throttle;	
	pktsched_bitmap_t	pif_bitmap;	
	struct priq_class	*pif_default;	
	struct priq_class	*pif_classes[PRIQ_MAXPRI]; 
};

#define	PRIQIF_IFP(_pif)	((_pif)->pif_ifq->ifcq_ifp)

struct if_ifclassq_stats;

extern void priq_init(void);
extern struct priq_if *priq_alloc(struct ifnet *, int, boolean_t);
extern int priq_destroy(struct priq_if *);
extern void priq_purge(struct priq_if *);
extern void priq_event(struct priq_if *, cqev_t);
extern int priq_add_queue(struct priq_if *, int, u_int32_t, int, u_int32_t,
    struct priq_class **);
extern int priq_remove_queue(struct priq_if *, u_int32_t);
extern int priq_get_class_stats(struct priq_if *, u_int32_t,
    struct priq_classstats *);
extern int priq_enqueue(struct priq_if *, struct priq_class *, struct mbuf *,
    struct pf_mtag *);
extern struct mbuf *priq_dequeue(struct priq_if *, cqdq_op_t);
extern int priq_setup_ifclassq(struct ifclassq *, u_int32_t);
extern int priq_teardown_ifclassq(struct ifclassq *ifq);
extern int priq_getqstats_ifclassq(struct ifclassq *, u_int32_t,
    struct if_ifclassq_stats *);
extern int priq_set_throttle(struct ifclassq *, u_int32_t);
extern int priq_get_throttle(struct ifclassq *, u_int32_t *);
#endif 
#ifdef __cplusplus
}
#endif
#endif 
#endif 
