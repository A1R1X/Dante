

#if PF_ALTQ && PKTSCHED_FAIRQ

#include <sys/cdefs.h>
#include <sys/param.h>
#include <sys/malloc.h>
#include <sys/mbuf.h>
#include <sys/systm.h>
#include <sys/errno.h>
#include <sys/kernel.h>

#include <net/if.h>
#include <net/pfvar.h>
#include <net/net_osdep.h>
#include <net/altq/altq.h>
#include <net/altq/altq_fairq.h>
#include <netinet/in.h>

static int altq_fairq_enqueue(struct ifaltq *, struct mbuf *);
static struct mbuf *altq_fairq_dequeue(struct ifaltq *, enum altdq_op);
static int altq_fairq_request(struct ifaltq *, enum altrq, void *);

int
altq_fairq_pfattach(struct pf_altq *a)
{
	struct ifnet *ifp;
	int error;

	lck_mtx_assert(pf_lock, LCK_MTX_ASSERT_OWNED);

	if ((ifp = ifunit(a->ifname)) == NULL || a->altq_disc == NULL)
		return (EINVAL);

	IFCQ_LOCK(&ifp->if_snd);
	error = altq_attach(IFCQ_ALTQ(&ifp->if_snd), ALTQT_FAIRQ, a->altq_disc,
	    altq_fairq_enqueue, altq_fairq_dequeue, NULL, altq_fairq_request);
	IFCQ_UNLOCK(&ifp->if_snd);

	return (error);
}

int
altq_fairq_add(struct pf_altq *a)
{
	struct fairq_if *fif;
	struct ifnet *ifp;

	lck_mtx_assert(pf_lock, LCK_MTX_ASSERT_OWNED);

	if ((ifp = ifunit(a->ifname)) == NULL)
		return (EINVAL);
	if (!ALTQ_IS_READY(IFCQ_ALTQ(&ifp->if_snd)))
		return (ENODEV);

	fif = fairq_alloc(ifp, M_WAITOK, TRUE);
	if (fif == NULL)
		return (ENOMEM);

	
	a->altq_disc = fif;

	return (0);
}

int
altq_fairq_remove(struct pf_altq *a)
{
	struct fairq_if *fif;

	lck_mtx_assert(pf_lock, LCK_MTX_ASSERT_OWNED);

	if ((fif = a->altq_disc) == NULL)
		return (EINVAL);
	a->altq_disc = NULL;

	return (fairq_destroy(fif));
}

int
altq_fairq_add_queue(struct pf_altq *a)
{
	struct fairq_if *fif;
	struct fairq_opts *opts = &a->pq_u.fairq_opts;
	int err;

	lck_mtx_assert(pf_lock, LCK_MTX_ASSERT_OWNED);

	if ((fif = a->altq_disc) == NULL)
		return (EINVAL);

	IFCQ_LOCK(fif->fif_ifq);
	err = fairq_add_queue(fif, a->priority, a->qlimit, a->bandwidth,
	    opts->nbuckets, opts->flags, opts->hogs_m1, opts->lssc_m1,
	    opts->lssc_d, opts->lssc_m2, a->qid, NULL);
	IFCQ_UNLOCK(fif->fif_ifq);

	return (err);
}

int
altq_fairq_remove_queue(struct pf_altq *a)
{
	struct fairq_if *fif;
	int err;

	lck_mtx_assert(pf_lock, LCK_MTX_ASSERT_OWNED);

	if ((fif = a->altq_disc) == NULL)
		return (EINVAL);

	IFCQ_LOCK(fif->fif_ifq);
	err = fairq_remove_queue(fif, a->qid);
	IFCQ_UNLOCK(fif->fif_ifq);

	return (err);
}

int
altq_fairq_getqstats(struct pf_altq *a, void *ubuf, int *nbytes)
{
	struct ifclassq *ifq = NULL;
	struct fairq_if *fif;
	struct fairq_classstats stats;
	int error = 0;

	lck_mtx_assert(pf_lock, LCK_MTX_ASSERT_OWNED);

	if ((unsigned)*nbytes < sizeof (stats))
		return (EINVAL);

	if ((fif = altq_lookup(a->ifname, ALTQT_FAIRQ)) == NULL)
		return (EBADF);

	ifq = fif->fif_ifq;
	IFCQ_LOCK_ASSERT_HELD(ifq);	
	error = fairq_get_class_stats(fif, a->qid, &stats);
	IFCQ_UNLOCK(ifq);
	if (error != 0)
		return (error);

	if ((error = copyout((caddr_t)&stats, (user_addr_t)(uintptr_t)ubuf,
	    sizeof (stats))) != 0)
		return (error);

	*nbytes = sizeof (stats);

	return (0);
}

static int
altq_fairq_request(struct ifaltq *altq, enum altrq req, void *arg)
{
	struct fairq_if *fif = (struct fairq_if *)altq->altq_disc;

	switch (req) {
	case ALTRQ_PURGE:
		fairq_purge(fif);
		break;

	case ALTRQ_PURGE_SC:
		
		break;

	case ALTRQ_EVENT:
		fairq_event(fif, (cqev_t)arg);
		break;
	}
	return (0);
}

static int
altq_fairq_enqueue(struct ifaltq *altq, struct mbuf *m)
{
	
	if (!(m->m_flags & M_PKTHDR)) {
		
		printf("%s: packet for %s does not have pkthdr\n", __func__,
		    if_name(altq->altq_ifcq->ifcq_ifp));
		m_freem(m);
		return (ENOBUFS);
	}

	return (fairq_enqueue(altq->altq_disc, NULL, m, m_pftag(m)));
}

static struct mbuf *
altq_fairq_dequeue(struct ifaltq *altq, enum altdq_op op)
{
	return (fairq_dequeue(altq->altq_disc, (cqdq_op_t)op));
}
#endif 
