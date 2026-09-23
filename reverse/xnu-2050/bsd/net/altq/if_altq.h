

#ifndef _NET_ALTQ_IF_ALTQ_H_
#define	_NET_ALTQ_IF_ALTQ_H_

#ifdef BSD_KERNEL_PRIVATE
#if PF_ALTQ
#include <net/classq/if_classq.h>

typedef enum altrq {
	ALTRQ_PURGE =		CLASSQRQ_PURGE,		
	ALTRQ_PURGE_SC =	CLASSQRQ_PURGE_SC,	
	ALTRQ_EVENT =		CLASSQRQ_EVENT,		
	ALTRQ_THROTTLE =	CLASSQRQ_THROTTLE,	
} altrq_t;

struct ifaltq;
enum altdq_op;

typedef	int (*altq_enq_func)(struct ifaltq *, struct mbuf *);
typedef	struct mbuf *(*altq_deq_func)(struct ifaltq *, enum altdq_op);
typedef	struct mbuf *(*altq_deq_sc_func)(struct ifaltq *,
    mbuf_svc_class_t, enum altdq_op);
typedef	int (*altq_req_func)(struct ifaltq *, enum altrq, void *);

struct ifaltq {
	struct ifclassq	*altq_ifcq;	

	
	u_int32_t	altq_type;	
	u_int32_t	altq_flags;	
	void		*altq_disc;	

	altq_enq_func	altq_enqueue;
	altq_deq_func	altq_dequeue;
	altq_deq_sc_func altq_dequeue_sc;
	altq_req_func	altq_request;
};

#define	ALTQF_READY	 0x01	
#define	ALTQF_ENABLED	 0x02	
#define	ALTQF_DRIVER1	 0x40	

#define	ALTQF_CANTCHANGE	(ALTQF_READY)

typedef enum altdq_op {
	ALTDQ_REMOVE = CLASSQDQ_REMOVE,	
	ALTDQ_POLL = CLASSQDQ_POLL,	
} altdq_op_t;

#define	ALTQ_IS_READY(_altq)		((_altq)->altq_flags & ALTQF_READY)
#define	ALTQ_IS_ENABLED(_altq)		((_altq)->altq_flags & ALTQF_ENABLED)
#define	ALTQ_IS_ATTACHED(_altq)		((_altq)->altq_disc != NULL)

#define	ALTQ_ENQUEUE(_altq, _m, _err) do {				\
	(_err) = (*(_altq)->altq_enqueue)(_altq, _m);			\
} while (0)

#define	ALTQ_DEQUEUE(_altq, _m) do {					\
	(_m) = (*(_altq)->altq_dequeue)(_altq, ALTDQ_REMOVE);		\
} while (0)

#define	ALTQ_DEQUEUE_SC(_altq, _sc, _m) do {				\
	(_m) = (*(_altq)->altq_dequeue_sc)(_altq, _sc, ALTDQ_REMOVE);	\
} while (0)

#define	ALTQ_POLL(_altq, _m) do {					\
	(_m) = (*(_altq)->altq_dequeue)(_altq, ALTDQ_POLL);		\
} while (0)

#define	ALTQ_POLL_SC(_altq, _sc, _m) do {				\
	(_m) = (*(_altq)->altq_dequeue_sc)(_altq, _sc, ALTDQ_POLL);	\
} while (0)

#define	ALTQ_PURGE(_altq) do {						\
	(void) (*(_altq)->altq_request)(_altq, ALTRQ_PURGE, NULL);	\
} while (0)

#define	ALTQ_PURGE_SC(_altq, _sc, _flow, _packets, _bytes) do {		\
	cqrq_purge_sc_t _req = { _sc, _flow, 0, 0 };			\
	(void) (*(_altq)->altq_request)(_altq, ALTRQ_PURGE_SC, &_req);	\
	(_packets) = _req.packets;					\
	(_bytes) = _req.bytes;						\
} while (0)

#define	ALTQ_UPDATE(_altq, _ev) do {					\
	(void) (*(_altq)->altq_request)(_altq, ALTRQ_EVENT,		\
	    (void *)(_ev));						\
} while (0)

#define	ALTQ_SET_READY(_altq) do {					\
	IFCQ_LOCK_ASSERT_HELD((_altq)->altq_ifcq);			\
	(_altq)->altq_flags |= ALTQF_READY;				\
} while (0)

#define	ALTQ_CLEAR_READY(_altq) do {					\
	IFCQ_LOCK_ASSERT_HELD((_altq)->altq_ifcq);			\
	(_altq)->altq_flags &= ~ALTQF_READY;				\
} while (0)

extern int altq_attach(struct ifaltq *, u_int32_t, void *,
    altq_enq_func, altq_deq_func, altq_deq_sc_func, altq_req_func);
extern int altq_detach(struct ifaltq *);
extern int altq_enable(struct ifaltq *);
extern int altq_disable(struct ifaltq *);
#endif 
#endif 
#endif 
