

#ifndef _NET_PKTSCHED_PKTSCHED_RMCLASS_H_
#define	_NET_PKTSCHED_PKTSCHED_RMCLASS_H_

#ifdef PRIVATE
#include <net/classq/classq.h>
#include <net/pktsched/pktsched.h>

#ifdef __cplusplus
extern "C" {
#endif

#define	RM_MAXPRIO	8	

#define	RMCF_RED		0x0001	
#define	RMCF_ECN		0x0002	
#define	RMCF_RIO		0x0004	
#define	RMCF_FLOWVALVE		0x0008	
#define	RMCF_CLEARDSCP		0x0010  

#define	RMCF_WRR		0x0100
#define	RMCF_EFFICIENT		0x0200

#define	RMCF_BLUE		0x10000	
#define	RMCF_SFB		0x20000	
#define	RMCF_FLOWCTL		0x40000	
#ifdef BSD_KERNEL_PRIVATE
#define	RMCF_LAZY		0x10000000 

typedef struct rm_ifdat		rm_ifdat_t;
typedef struct rm_class		rm_class_t;

struct red;
struct rio;
struct blue;
struct sfb;

#define	RM_GETTIME(now) microuptime(&now)

#define	TV_LT(a, b) (((a)->tv_sec < (b)->tv_sec) ||  \
	(((a)->tv_usec < (b)->tv_usec) && ((a)->tv_sec <= (b)->tv_sec)))

#define	TV_DELTA(a, b, delta) {						\
	int	xxs;							\
									\
	delta = (a)->tv_usec - (b)->tv_usec;				\
	if ((xxs = (a)->tv_sec - (b)->tv_sec)) {			\
		switch (xxs) {						\
		default:						\
			

						\
			delta = 0;					\
							\
		case 2:							\
			delta += 1000000;				\
							\
		case 1:							\
			delta += 1000000;				\
			break;						\
		}							\
	}								\
}

#define	TV_ADD_DELTA(a, delta, res) {					\
	int xxus = (a)->tv_usec + (delta);				\
									\
	(res)->tv_sec = (a)->tv_sec;					\
	while (xxus >= 1000000) {					\
		++((res)->tv_sec);					\
		xxus -= 1000000;					\
	}								\
	(res)->tv_usec = xxus;						\
}

#define	RM_TIMEOUT	2	

#if 1
#define	RM_MAXQUEUED	1	
#else
#define	RM_MAXQUEUED	16	
#endif
#define	RM_MAXQUEUE	64	
#define	RM_FILTER_GAIN	5	
#define	RM_POWER	(1 << RM_FILTER_GAIN)
#define	RM_MAXDEPTH	32
#define	RM_NS_PER_SEC	(1000000000)

typedef struct _rm_class_stats_ {
	u_int32_t	handle;
	u_int32_t	depth;

	struct pktcntr	xmit_cnt;	
	struct pktcntr	drop_cnt;	
	u_int32_t	over;		
	u_int32_t	borrows;	
	u_int32_t	overactions;	
	u_int32_t	delays;		
} rm_class_stats_t;

struct rm_class {
	class_queue_t	q_;		
	rm_ifdat_t	*ifdat_;
	int		pri_;		
	int		depth_;		
	u_int32_t	ns_per_byte_;	
	u_int32_t	maxrate_;	
	u_int32_t	allotment_;	
	u_int32_t	w_allotment_;	
	int		bytes_alloc_;	

	int		avgidle_;
	int		maxidle_;
	int		minidle_;
	int		offtime_;
	int		sleeping_;	
	u_int32_t	qthresh_;	
	int		leaf_;		

	rm_class_t	*children_;	
	rm_class_t	*next_;		

	rm_class_t	*peer_;		
	rm_class_t	*borrow_;	
	rm_class_t	*parent_;	

	void	(*overlimit)(struct rm_class *, struct rm_class *);
	void	(*drop)(struct rm_class *); 

	union {
		void		*ptr;
		struct red	*red;	
		struct rio	*rio;	
		struct blue	*blue;	
		struct sfb	*sfb;	
	} qalg_;
	int		flags_;
	u_int32_t	qflags_;

	int		last_pkttime_;	
	struct timeval	undertime_;	
	struct timeval	last_;		
	struct timeval	overtime_;
	struct callout	callout_;	

	rm_class_stats_t stats_;	
};

#define	red_	qalg_.red
#define	rio_	qalg_.rio
#define	blue_	qalg_.blue
#define	sfb_	qalg_.sfb

struct rm_ifdat {
	int		queued_;	
	int		efficient_;	
	int		wrr_;		
	u_long		ns_per_byte_;	
	int		maxqueued_;	
	int		maxpkt_;	
	int		qi_;		
	int		qo_;		

	

	rm_class_t	*active_[RM_MAXPRIO];	
	int		na_[RM_MAXPRIO];	
	int		num_[RM_MAXPRIO];	
	int		alloc_[RM_MAXPRIO];	
	u_long		M_[RM_MAXPRIO];		

	

	struct ifclassq	*ifq_;
	rm_class_t	*default_;	
	rm_class_t	*root_;		
	rm_class_t	*ctl_;		
	void		(*restart)(struct ifclassq *);	

	

	rm_class_t	*borrowed_[RM_MAXQUEUED]; 
	rm_class_t	*class_[RM_MAXQUEUED];	
	int		curlen_[RM_MAXQUEUED];	
	struct timeval	now_[RM_MAXQUEUED];	
	int		is_overlimit_[RM_MAXQUEUED]; 

	int		cutoff_;	

	struct timeval	ifnow_;		
#if 1 
	int		maxiftime_;	
#endif
	rm_class_t	*pollcache_;	
};

#define	RMC_IS_A_PARENT_CLASS(cl)	((cl)->children_ != NULL)

extern void rmclass_init(void);
extern rm_class_t *rmc_newclass(int, struct rm_ifdat *, u_int32_t,
    void (*)(struct rm_class *, struct rm_class *), u_int32_t,
    u_int32_t, struct rm_class *, struct rm_class *,
    u_int32_t, int, u_int32_t, int, int);
extern void rmc_delete_class(struct rm_ifdat *, struct rm_class *);
extern int rmc_modclass(struct rm_class *, u_int32_t, int, u_int32_t,
    int, u_int32_t, int);
extern int rmc_init(struct ifclassq *, struct rm_ifdat *, u_int32_t,
    void (*)(struct ifclassq *), u_int32_t, int, int, u_int32_t,
    int, u_int32_t, int);
extern int rmc_queue_packet(struct rm_class *, struct mbuf *, struct pf_mtag *);
extern struct mbuf *rmc_dequeue_next(struct rm_ifdat *, cqdq_op_t);
extern void rmc_update_class_util(struct rm_ifdat *);
extern void rmc_delay_action(struct rm_class *, struct rm_class *);
extern void rmc_drop(struct rm_class *, u_int32_t, u_int32_t *, u_int32_t *);
extern void rmc_dropall(struct rm_class *);
extern int rmc_get_weight(struct rm_ifdat *, int);
extern void rmc_updateq(struct rm_class *, cqev_t);

#endif 

#ifdef __cplusplus
}
#endif
#endif 
#endif 
