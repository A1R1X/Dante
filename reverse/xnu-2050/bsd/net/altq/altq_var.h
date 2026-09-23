

#ifndef _NET_ALTQ_ALTQ_VAR_H_
#define	_NET_ALTQ_ALTQ_VAR_H_

#ifdef BSD_KERNEL_PRIVATE
#if PF_ALTQ
#include <sys/param.h>
#include <sys/kernel.h>
#include <sys/queue.h>
#include <net/pktsched/pktsched.h>
#include <net/classq/classq.h>
#include <net/altq/if_altq.h>
#if PKTSCHED_HFSC
#include <net/altq/altq_hfsc.h>
#endif 
#if PKTSCHED_FAIRQ
#include <net/altq/altq_fairq.h>
#endif 
#if PKTSCHED_CBQ
#include <net/altq/altq_cbq.h>
#endif 
#if PKTSCHED_PRIQ
#include <net/altq/altq_priq.h>
#endif 
#include <net/altq/altq_qfq.h>

struct pf_altq;

extern void	*altq_lookup(char *, u_int32_t);
extern int	altq_pfattach(struct pf_altq *);
extern int	altq_pfdetach(struct pf_altq *);
extern int	altq_add(struct pf_altq *);
extern int	altq_remove(struct pf_altq *);
extern int	altq_add_queue(struct pf_altq *);
extern int	altq_remove_queue(struct pf_altq *);
extern int	altq_getqstats(struct pf_altq *, void *, int *);

#endif 
#endif 
#endif 
