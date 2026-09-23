

#ifndef _NET_CLASSQ_CLASSQ_BLUE_H_
#define	_NET_CLASSQ_CLASSQ_BLUE_H_

#ifdef PRIVATE
#ifdef BSD_KERNEL_PRIVATE
#include <net/classq/if_classq.h>
#endif 

#ifdef __cplusplus
extern "C" {
#endif

struct blue_stats {
	int32_t			q_pmark;
	u_int32_t		_pad;
	u_int64_t		drop_forced;
	u_int64_t		drop_unforced;
	u_int64_t		marked_packets;
};

#ifdef BSD_KERNEL_PRIVATE

#define	BLUEF_ECN4	0x01	
#define	BLUEF_ECN6	0x02	
#define	BLUEF_ECN	(BLUEF_ECN4 | BLUEF_ECN6)

#define	BLUEF_USERFLAGS							\
	(BLUEF_ECN4 | BLUEF_ECN6)

typedef struct blue {
	u_int32_t blue_flags;	

	
	int32_t	  blue_pmark;	  
	int32_t   blue_max_pmark; 
	u_int32_t blue_hold_time; 
	struct ifnet *blue_ifp;	  

	
	u_int32_t blue_idle;	  
	struct timeval blue_last; 

	
	struct {
		struct pktcntr	xmit_cnt;
		struct pktcntr	drop_cnt;
		u_int64_t	drop_forced;
		u_int64_t	drop_unforced;
		u_int64_t	marked_packets;
	} blue_stats;
} blue_t;

extern void blue_init(void);
extern struct blue *blue_alloc(struct ifnet *, u_int32_t, u_int32_t, u_int32_t);
extern void blue_destroy(struct blue *);
extern int blue_addq(struct blue *, class_queue_t *, struct mbuf *,
    struct pf_mtag *);
extern struct mbuf *blue_getq(struct blue *, class_queue_t *);
extern void blue_purgeq(struct blue *, class_queue_t *, u_int32_t,
    u_int32_t *, u_int32_t *);
extern void blue_getstats(struct blue *, struct blue_stats *);
extern void blue_updateq(struct blue *, cqev_t);
extern int blue_suspendq(struct blue *, class_queue_t *, boolean_t);
#endif 

#ifdef __cplusplus
}
#endif
#endif 
#endif 
