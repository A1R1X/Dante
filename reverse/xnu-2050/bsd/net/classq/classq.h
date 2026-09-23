

#ifndef _NET_CLASSQ_CLASSQ_H_
#define	_NET_CLASSQ_CLASSQ_H_

#ifdef PRIVATE
#ifdef __cplusplus
extern "C" {
#endif

typedef enum classq_type {
	Q_DROPHEAD,
	Q_DROPTAIL,
	Q_RED,
	Q_RIO,
	Q_BLUE,
	Q_SFB
} classq_type_t;

typedef enum classq_state {
	QS_RUNNING,
	QS_SUSPENDED
} classq_state_t;

#define	DEFAULT_QLIMIT	128 

struct pktcntr {
	u_int64_t	packets;
	u_int64_t	bytes;
};

#ifdef BSD_KERNEL_PRIVATE
#include <sys/mcache.h>
#include <sys/mbuf.h>
#include <sys/sysctl.h>

typedef struct _class_queue_ {
	MBUFQ_HEAD(mq_head) mbufq;	
	u_int32_t	qlen;	
	u_int32_t	qsize;	
	u_int32_t	qlim;	
	classq_type_t	qtype;	
	classq_state_t	qstate;	
} class_queue_t;

#define	qtype(q)	(q)->qtype		
#define	qstate(q)	(q)->qstate		
#define	qlimit(q)	(q)->qlim		
#define	qlen(q)		(q)->qlen		
#define	qsize(q)	(q)->qsize		

#define	qhead(q)	MBUFQ_FIRST(&(q)->mbufq)

#define	qempty(q)	(qlen(q) == 0)	
#define	q_is_red(q)	(qtype(q) == Q_RED)	
#define	q_is_rio(q)	(qtype(q) == Q_RIO)	
#define	q_is_blue(q)	(qtype(q) == Q_BLUE)	
#define	q_is_sfb(q)	(qtype(q) == Q_SFB)	
#define	q_is_red_or_rio(q) (qtype(q) == Q_RED || qtype(q) == Q_RIO)
#define	q_is_suspended(q) (qstate(q) == QS_SUSPENDED)

#define	PKTCNTR_ADD(_cntr, _pkt, _len) do {				\
	(_cntr)->packets += (_pkt);					\
	(_cntr)->bytes += (_len);					\
} while (0)

#define	PKTCNTR_CLEAR(_cntr) do {					\
	(_cntr)->packets = 0;						\
	(_cntr)->bytes = 0;						\
} while (0)

#define	CLASSQF_ECN4	0x01	
#define	CLASSQF_ECN6	0x02	
#define	CLASSQF_ECN	(CLASSQF_ECN4 | CLASSQF_ECN6)

extern u_int32_t classq_verbose;

SYSCTL_DECL(_net_classq);

extern void _qinit(class_queue_t *, int, int);
extern void _addq(class_queue_t *, struct mbuf *);
extern void _addq_multi(class_queue_t *, struct mbuf *, struct mbuf *,
    u_int32_t, u_int32_t);
extern struct mbuf *_getq(class_queue_t *);
extern struct mbuf *_getq_all(class_queue_t *);
extern struct mbuf *_getq_tail(class_queue_t *);
extern struct mbuf *_getq_random(class_queue_t *);
extern struct mbuf *_getq_flow(class_queue_t *, u_int32_t);
extern void _removeq(class_queue_t *, struct mbuf *);
extern void _flushq(class_queue_t *);
extern void _flushq_flow(class_queue_t *, u_int32_t, u_int32_t *, u_int32_t *);

extern void classq_init(void);

extern u_int8_t read_dsfield(struct mbuf *, struct pf_mtag *);
extern void	write_dsfield(struct mbuf *, struct pf_mtag *, u_int8_t);
extern int	mark_ecn(struct mbuf *, struct pf_mtag *, int);
#endif 

#ifdef __cplusplus
}
#endif
#endif 
#endif 
