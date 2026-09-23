

#ifndef _NET_CLASSQ_CLASSQ_RIO_H_
#define	_NET_CLASSQ_CLASSQ_RIO_H_

#ifdef PRIVATE
#ifdef BSD_KERNEL_PRIVATE
#include <net/classq/if_classq.h>
#endif 

#ifdef __cplusplus
extern "C" {
#endif

#define	RIO_NDROPPREC	3	

#ifdef BSD_KERNEL_PRIVATE

#define	RIOF_ECN4	0x01	
#define	RIOF_ECN6	0x02	
#define	RIOF_ECN	(RIOF_ECN4 | RIOF_ECN6)
#define	RIOF_CLEARDSCP	0x200	

#define	RIOF_USERFLAGS							\
	(RIOF_ECN4 | RIOF_ECN6 | RIOF_CLEARDSCP)

typedef struct rio {
	
	struct dropprec_state {
		
		int	inv_pmax;	
		int	th_min;		
		int	th_max;		

		
		int	th_min_s;	
		int	th_max_s;	
		int	probd;		

		int	qlen;		
		int	avg;		
		int	count;		
					
		int	idle;		
		int	old;		
		struct timeval	last;	
	} rio_precstate[RIO_NDROPPREC];

	int		 rio_wshift;	
	int		 rio_weight;	
	struct wtab	*rio_wtab;	

	int		 rio_pkttime;	
					
	int		 rio_flags;	
	struct ifnet	*rio_ifp;	

	u_int8_t	 rio_codepoint;	
	u_int8_t	 rio_codepointmask;	

	struct red_stats q_stats[RIO_NDROPPREC];	
} rio_t;

extern void rio_init(void);
extern rio_t *rio_alloc(struct ifnet *, int, struct redparams *, int, int);
extern void rio_destroy(rio_t *);
extern void rio_getstats(rio_t *, struct red_stats *);
extern int rio_addq(rio_t *, class_queue_t *, struct mbuf *, struct pf_mtag *);
extern struct mbuf *rio_getq(rio_t *, class_queue_t *);
extern void rio_purgeq(struct rio *, class_queue_t *, u_int32_t,
    u_int32_t *, u_int32_t *);
extern void rio_updateq(rio_t *, cqev_t);
extern int rio_suspendq(rio_t *, class_queue_t *, boolean_t);
#endif 

#ifdef __cplusplus
}
#endif
#endif 
#endif 
