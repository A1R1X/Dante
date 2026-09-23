

#ifndef _NET_CLASSQ_CLASSQ_RED_H_
#define	_NET_CLASSQ_CLASSQ_RED_H_

#ifdef PRIVATE
#ifdef BSD_KERNEL_PRIVATE
#include <net/classq/if_classq.h>
#endif 

#ifdef __cplusplus
extern "C" {
#endif

struct redparams {
	int th_min;		
	int th_max;		
	int inv_pmax;		
};

struct red_stats {
	int32_t		q_avg;
	u_int32_t	_pad;
	u_int32_t	drop_forced;
	u_int32_t	drop_unforced;
	u_int32_t	marked_packets;
};

#ifdef BSD_KERNEL_PRIVATE

struct wtab {
	struct wtab	*w_next;
	int		 w_weight;
	int		 w_param_max;
	int		 w_refcount;
	int32_t		 w_tab[32];
};

#define	REDF_ECN4	0x01	
#define	REDF_ECN6	0x02	
#define	REDF_ECN	(REDF_ECN4 | REDF_ECN6)
#define	REDF_FLOWVALVE	0x04	

#define	REDF_USERFLAGS							\
	(REDF_ECN4 | REDF_ECN6 | REDF_FLOWVALVE)

typedef struct red {
	int		red_pkttime;	
					
	int		red_flags;	
	struct ifnet	*red_ifp;	

	
	int		red_weight;	
	int		red_inv_pmax;	
	int		red_thmin;	
	int		red_thmax;	

	
	int		red_wshift;	
	int		red_thmin_s;	
	int		red_thmax_s;	
	int		red_probd;	

	int		red_avg;	
	int		red_count;	
					
	int		red_idle;	
	int		red_old;	
	struct wtab	*red_wtab;	
	struct timeval	 red_last;	

	struct {
		struct pktcntr	xmit_cnt;
		struct pktcntr	drop_cnt;
		u_int32_t	drop_forced;
		u_int32_t	drop_unforced;
		u_int32_t	marked_packets;
	} red_stats;
} red_t;

#define	DTYPE_NODROP	0	
#define	DTYPE_FORCED	1	
#define	DTYPE_EARLY	2	

extern void red_init(void);
extern red_t *red_alloc(struct ifnet *, int, int, int, int, int, int);
extern void red_destroy(red_t *);
extern void red_getstats(red_t *, struct red_stats *);
extern int red_addq(red_t *, class_queue_t *, struct mbuf *, struct pf_mtag *);
extern struct mbuf *red_getq(red_t *, class_queue_t *);
extern void red_purgeq(struct red *, class_queue_t *, u_int32_t,
    u_int32_t *, u_int32_t *);
extern void red_updateq(red_t *, cqev_t);
extern int red_suspendq(red_t *, class_queue_t *, boolean_t);

extern int drop_early(int, int, int);
extern struct wtab *wtab_alloc(int);
extern void wtab_destroy(struct wtab *);
extern int32_t pow_w(struct wtab *, int);
#endif 

#ifdef __cplusplus
}
#endif
#endif 
#endif 
