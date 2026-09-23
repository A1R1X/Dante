

#ifndef _NET_ALTQ_ALTQ_QFQ_H_
#define	_NET_ALTQ_ALTQ_QFQ_H_

#include <net/pfvar.h>
#include <net/altq/altq.h>
#include <net/pktsched/pktsched_qfq.h>

#ifdef BSD_KERNEL_PRIVATE
#ifdef __cplusplus
extern "C" {
#endif

extern int	altq_qfq_pfattach(struct pf_altq *);
extern int	altq_qfq_add(struct pf_altq *);
extern int	altq_qfq_remove(struct pf_altq *);
extern int	altq_qfq_add_queue(struct pf_altq *);
extern int	altq_qfq_remove_queue(struct pf_altq *);
extern int	altq_qfq_getqstats(struct pf_altq *, void *, int *);

#ifdef __cplusplus
}
#endif
#endif 
#endif 
