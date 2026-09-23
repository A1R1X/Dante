

#ifndef _NET_CLASSQ_CLASSQ_SFB_H_
#define	_NET_CLASSQ_CLASSQ_SFB_H_

#ifdef PRIVATE
#ifdef BSD_KERNEL_PRIVATE
#include <net/classq/if_classq.h>
#include <stdbool.h>
#include <sys/time.h>
#endif 

#ifdef __cplusplus
extern "C" {
#endif

#define	SFB_FP_SHIFT	14			
#define	SFB_LEVELS	2			
#define	SFB_BINS_SHIFT	5
#define	SFB_BINS	(1 << SFB_BINS_SHIFT)	

struct sfbstats {
	u_int64_t		drop_early;
	u_int64_t		drop_pbox;
	u_int64_t		drop_queue;
	u_int64_t		marked_packets;
	u_int64_t		pbox_packets;
	u_int64_t		pbox_time;
	u_int64_t		hold_time;
	u_int64_t		dequeue_avg;
	u_int64_t		rehash_intval;
	u_int64_t		num_rehash;
	u_int64_t		null_flowhash;
	u_int64_t		flow_controlled;
	u_int64_t		flow_feedback;
};

struct sfbbinstats {
	int16_t		pmark;		
	u_int16_t	pkts;		
};

struct sfb_stats {
	u_int32_t		allocation;
	u_int32_t		dropthresh;
	u_int32_t		clearpkts;
	u_int32_t		current;
	struct sfbstats		sfbstats;
	struct sfbbins {
		struct sfbbinstats stats[SFB_LEVELS][SFB_BINS];
	} binstats[2] __attribute__((aligned(8)));
};

#ifdef BSD_KERNEL_PRIVATE
struct sfb_bin_fcentry {
	SLIST_ENTRY(sfb_bin_fcentry) fce_link;
	u_int32_t	fce_flowhash;
};

SLIST_HEAD(sfb_fc_list, sfb_bin_fcentry);

struct sfb_bins {
	u_int32_t		fudge;
	struct sfbbinstats	stats[SFB_LEVELS][SFB_BINS];
	struct timespec		freezetime[SFB_LEVELS][SFB_BINS];
};

#define	SFBF_ECN4	0x01	
#define	SFBF_ECN6	0x02	
#define	SFBF_ECN	(SFBF_ECN4 | SFBF_ECN6)
#define	SFBF_FLOWCTL	0x04	
#define	SFBF_SUSPENDED	0x1000	

#define	SFBF_USERFLAGS							\
	(SFBF_ECN4 | SFBF_ECN6 | SFBF_FLOWCTL)

typedef struct sfb {
	
	u_int32_t	sfb_flags;	
	u_int32_t	sfb_qlim;
	u_int32_t	sfb_qid;
	u_int16_t	sfb_allocation;
	u_int16_t	sfb_drop_thresh;
	u_int32_t	sfb_clearpkts;
	u_int64_t	sfb_eff_rate;	
	struct timespec	sfb_getqtime;	
	struct timespec	sfb_holdtime;	
	struct ifnet	*sfb_ifp;	

	
	struct timespec	sfb_hinterval;	
	struct timespec	sfb_nextreset;	

	
	struct timespec	sfb_pboxtime;	
	struct timespec	sfb_pboxfreeze;

	
	u_int32_t	sfb_current;	
	struct sfb_bins	(*sfb_bins)[2];

	
	struct sfb_fc_list (*sfb_fc_lists)[SFB_BINS];

	
	struct sfbstats	sfb_stats __attribute__((aligned(8)));
} sfb_t;

extern void sfb_init(void);
extern struct sfb *sfb_alloc(struct ifnet *, u_int32_t, u_int32_t, u_int32_t);
extern void sfb_destroy(struct sfb *);
extern int sfb_addq(struct sfb *, class_queue_t *, struct mbuf *,
    struct pf_mtag *);
extern struct mbuf *sfb_getq(struct sfb *, class_queue_t *);
extern void sfb_purgeq(struct sfb *, class_queue_t *, u_int32_t,
    u_int32_t *, u_int32_t *);
extern void sfb_getstats(struct sfb *, struct sfb_stats *);
extern void sfb_updateq(struct sfb *, cqev_t);
extern int sfb_suspendq(struct sfb *, class_queue_t *, boolean_t);
#endif 

#ifdef __cplusplus
}
#endif
#endif 
#endif 
