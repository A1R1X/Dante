

#ifndef _NET_PKTSCHED_PKTSCHED_FAIRQ_H_
#define	_NET_PKTSCHED_PKTSCHED_FAIRQ_H_

#ifdef PRIVATE
#include <net/pktsched/pktsched.h>
#include <net/pktsched/pktsched_rmclass.h>
#include <net/classq/classq.h>
#include <net/classq/classq_red.h>
#include <net/classq/classq_rio.h>
#include <net/classq/classq_blue.h>
#include <net/classq/classq_sfb.h>

#ifdef __cplusplus
extern "C" {
#endif

#define	FAIRQ_MAX_BUCKETS	2048	
#define	FAIRQ_MAXPRI		RM_MAXPRIO
#define	FAIRQ_BITMAP_WIDTH	(sizeof (fairq_bitmap_t) * 8)
#define	FAIRQ_BITMAP_MASK	(FAIRQ_BITMAP_WIDTH - 1)

#define	FARF_RED		0x0001	
#define	FARF_ECN		0x0002  
#define	FARF_RIO		0x0004  
#define	FARF_CLEARDSCP		0x0010  
#define	FARF_BLUE		0x0100	
#define	FARF_SFB		0x0200	
#define	FARF_FLOWCTL		0x0400	
#define	FARF_DEFAULTCLASS	0x1000	
#ifdef BSD_KERNEL_PRIVATE
#define	FARF_HAS_PACKETS	0x2000	
#define	FARF_LAZY		0x10000000 
#endif 

#define	FARF_USERFLAGS							\
	(FARF_RED | FARF_ECN | FARF_RIO | FARF_CLEARDSCP |		\
	FARF_BLUE | FARF_SFB | FARF_FLOWCTL | FARF_DEFAULTCLASS)

#ifdef BSD_KERNEL_PRIVATE
#define	FARF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT" \
	"\16HASPKTS\35LAZY"
#else
#define	FARF_BITS \
	"\020\1RED\2ECN\3RIO\5CLEARDSCP\11BLUE\12SFB\13FLOWCTL\15DEFAULT" \
	"\16HASPKTS"
#endif 

typedef u_int32_t	fairq_bitmap_t;

struct fairq_classstats {
	u_int32_t		class_handle;
	u_int32_t		priority;

	u_int32_t		qlength;
	u_int32_t		qlimit;
	struct pktcntr		xmit_cnt;  
	struct pktcntr		drop_cnt;  

	
	classq_type_t		qtype;
	union {
		
		struct red_stats	red[RIO_NDROPPREC];
		struct blue_stats	blue;
		struct sfb_stats	sfb;
	};
	classq_state_t		qstate;
};

#ifdef BSD_KERNEL_PRIVATE

typedef struct fairq_bucket {
	struct fairq_bucket *next;	
	struct fairq_bucket *prev;	
	class_queue_t	queue;		
	u_int64_t	bw_bytes;	
	u_int64_t	bw_delta;	
	u_int64_t	last_time;
	int		in_use;
} fairq_bucket_t;

struct fairq_class {
	u_int32_t	cl_handle;	
	u_int32_t	cl_nbuckets;	
	u_int32_t	cl_nbucket_mask; 
	u_int32_t	cl_qflags;	
	fairq_bucket_t	*cl_buckets;
	fairq_bucket_t	*cl_head;	
	fairq_bucket_t	*cl_polled;
	union {
		void		*ptr;
		struct red	*red;	
		struct rio	*rio;	
		struct blue	*blue;	
		struct sfb	*sfb;	
	} cl_qalg;
	u_int64_t	cl_hogs_m1;
	u_int64_t	cl_lssc_m1;
	u_int64_t	cl_bandwidth;
	u_int64_t	cl_bw_current;
	u_int64_t	cl_bw_bytes;
	u_int64_t	cl_bw_delta;
	u_int64_t	cl_last_time;
	classq_type_t	cl_qtype;	
	classq_state_t	cl_qstate;	
	int		cl_qlimit;
	int		cl_pri;		
	int		cl_flags;	
	struct fairq_if	*cl_fif;	

	

	
	struct pktcntr  cl_xmitcnt;	
	struct pktcntr  cl_dropcnt;	
};

#define	cl_red	cl_qalg.red
#define	cl_rio	cl_qalg.rio
#define	cl_blue	cl_qalg.blue
#define	cl_sfb	cl_qalg.sfb

#define	FAIRQIFF_ALTQ		0x1	

struct fairq_if {
	struct ifclassq		*fif_ifq;	
	int			fif_maxpri;	
	u_int32_t		fif_flags;	
	struct fairq_class	*fif_poll_cache; 
	struct fairq_class	*fif_default;	
	struct fairq_class	*fif_classes[FAIRQ_MAXPRI]; 
};

#define	FAIRQIF_IFP(_fif)	((_fif)->fif_ifq->ifcq_ifp)

struct if_ifclassq_stats;

extern void fairq_init(void);
extern struct fairq_if *fairq_alloc(struct ifnet *, int, boolean_t);
extern int fairq_destroy(struct fairq_if *);
extern void fairq_purge(struct fairq_if *);
extern void fairq_event(struct fairq_if *, cqev_t);
extern int fairq_add_queue(struct fairq_if *, int, u_int32_t, u_int64_t,
    u_int32_t, int, u_int64_t, u_int64_t, u_int64_t, u_int64_t, u_int32_t,
    struct fairq_class **);
extern int fairq_remove_queue(struct fairq_if *, u_int32_t);
extern int fairq_get_class_stats(struct fairq_if *, u_int32_t,
    struct fairq_classstats *);
extern int fairq_enqueue(struct fairq_if *, struct fairq_class *,
    struct mbuf *, struct pf_mtag *);
extern struct mbuf *fairq_dequeue(struct fairq_if *, cqdq_op_t);
extern int fairq_setup_ifclassq(struct ifclassq *, u_int32_t);
extern int fairq_teardown_ifclassq(struct ifclassq *ifq);
extern int fairq_getqstats_ifclassq(struct ifclassq *, u_int32_t,
    struct if_ifclassq_stats *);
#endif 
#ifdef __cplusplus
}
#endif
#endif 
#endif 
