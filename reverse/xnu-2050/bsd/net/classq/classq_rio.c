

#include <sys/cdefs.h>

#if CLASSQ_RIO

#include <sys/param.h>
#include <sys/malloc.h>
#include <sys/mbuf.h>
#include <sys/socket.h>
#include <sys/systm.h>
#include <sys/errno.h>
#include <sys/kauth.h>
#include <sys/kauth.h>

#include <kern/zalloc.h>

#include <net/if.h>

#include <netinet/in.h>
#include <netinet/in_systm.h>
#include <netinet/ip.h>
#if INET6
#include <netinet/ip6.h>
#endif

#include <net/classq/classq_red.h>
#include <net/classq/classq_rio.h>

#define	W_WEIGHT	512	
				

#define	W_WEIGHT_1	128	
				

#define	W_WEIGHT_2	64	
				

#define	FP_SHIFT	12	

#define	INV_P_MAX	10	
#define	TH_MIN		 5	
#define	TH_MAX		15	

#define	RIO_LIMIT	60	

static struct redparams default_rio_params[RIO_NDROPPREC] = {
  
  { TH_MAX * 2 + TH_MIN, TH_MAX * 3, INV_P_MAX }, 
  { TH_MAX + TH_MIN,	 TH_MAX * 2, INV_P_MAX }, 
  { TH_MIN,		 TH_MAX,     INV_P_MAX }  
};

#define	RIO_ZONE_MAX	32		
#define	RIO_ZONE_NAME	"classq_rio"	

static unsigned int rio_size;		
static struct zone *rio_zone;		

static struct mbuf *rio_getq_flow(struct rio *, class_queue_t *,
    u_int32_t, boolean_t);
static int dscp2index(u_int8_t);

void
rio_init(void)
{
	_CASSERT(RIOF_ECN4 == CLASSQF_ECN4);
	_CASSERT(RIOF_ECN6 == CLASSQF_ECN6);

	rio_size = sizeof (rio_t);
	rio_zone = zinit(rio_size, RIO_ZONE_MAX * rio_size,
	    0, RIO_ZONE_NAME);
	if (rio_zone == NULL) {
		panic("%s: failed allocating %s", __func__, RIO_ZONE_NAME);
		
	}
	zone_change(rio_zone, Z_EXPAND, TRUE);
	zone_change(rio_zone, Z_CALLERACCT, TRUE);
}

rio_t *
rio_alloc(struct ifnet *ifp, int weight, struct redparams *params,
    int flags, int pkttime)
{
	rio_t	*rp;
	int	 w, i;
	int	 npkts_per_sec;

	VERIFY(ifp != NULL);

	rp = zalloc(rio_zone);
	if (rp == NULL)
		return (NULL);

	bzero(rp, rio_size);
	rp->rio_flags = (flags & RIOF_USERFLAGS);
	rp->rio_ifp = ifp;

	if (pkttime == 0)
		
		rp->rio_pkttime = 800;
	else
		rp->rio_pkttime = pkttime;

	if (weight != 0)
		rp->rio_weight = weight;
	else {
		
		rp->rio_weight = W_WEIGHT;

		
		npkts_per_sec = 1000000 / rp->rio_pkttime;
		if (npkts_per_sec < 50) {
			
			rp->rio_weight = W_WEIGHT_2;
		} else if (npkts_per_sec < 300) {
			
			rp->rio_weight = W_WEIGHT_1;
		}
	}

	
	w = rp->rio_weight;
	for (i = 0; w > 1; i++)
		w = w >> 1;
	rp->rio_wshift = i;
	w = 1 << rp->rio_wshift;
	if (w != rp->rio_weight) {
		printf("invalid weight value %d for red! use %d\n",
		    rp->rio_weight, w);
		rp->rio_weight = w;
	}

	
	rp->rio_wtab = wtab_alloc(rp->rio_weight);
	if (rp->rio_wtab == NULL) {
		rio_destroy(rp);
		return (NULL);
	}

	for (i = 0; i < RIO_NDROPPREC; i++) {
		struct dropprec_state *prec = &rp->rio_precstate[i];

		prec->avg = 0;
		prec->idle = 1;

		if (params == NULL || params[i].inv_pmax == 0)
			prec->inv_pmax = default_rio_params[i].inv_pmax;
		else
			prec->inv_pmax = params[i].inv_pmax;
		if (params == NULL || params[i].th_min == 0)
			prec->th_min = default_rio_params[i].th_min;
		else
			prec->th_min = params[i].th_min;
		if (params == NULL || params[i].th_max == 0)
			prec->th_max = default_rio_params[i].th_max;
		else
			prec->th_max = params[i].th_max;

		

		prec->th_min_s = prec->th_min << (rp->rio_wshift + FP_SHIFT);
		prec->th_max_s = prec->th_max << (rp->rio_wshift + FP_SHIFT);

		

		prec->probd = (2 * (prec->th_max - prec->th_min) *
		    prec->inv_pmax) << FP_SHIFT;

		microuptime(&prec->last);
	}

	return (rp);
}

void
rio_destroy(rio_t *rp)
{
	if (rp->rio_wtab != NULL) {
		wtab_destroy(rp->rio_wtab);
		rp->rio_wtab = NULL;
	}
	zfree(rio_zone, rp);
}

void
rio_getstats(rio_t *rp, struct red_stats *sp)
{
	int	i;

	for (i = 0; i < RIO_NDROPPREC; i++) {
		bcopy(&rp->q_stats[i], sp, sizeof (struct red_stats));
		sp->q_avg = rp->rio_precstate[i].avg >> rp->rio_wshift;
		sp++;
	}
}

#if (RIO_NDROPPREC == 3)

static int
dscp2index(u_int8_t dscp)
{
#define	AF_DROPPRECMASK	0x18

	int	dpindex = dscp & AF_DROPPRECMASK;

	if (dpindex == 0)
		return (0);
	return ((dpindex >> 3) - 1);
}
#endif

#define	RIOM_SET_PRECINDEX(t, idx) do {			\
	(t)->pftag_qpriv32 = (idx);			\
} while (0)

#define	RIOM_GET_PRECINDEX(t)				\
	({ u_int32_t idx; idx = (t)->pftag_qpriv32;	\
	RIOM_SET_PRECINDEX(t, 0); idx; })

int
rio_addq(rio_t *rp, class_queue_t *q, struct mbuf *m, struct pf_mtag *tag)
{
#define	DSCP_MASK	0xfc
	int			 avg, droptype;
	u_int8_t		 dsfield, odsfield;
	int			 dpindex, i, n, t;
	struct timeval		 now;
	struct dropprec_state	*prec;

	dsfield = odsfield = read_dsfield(m, tag);
	dpindex = dscp2index(dsfield);

	

	now.tv_sec = 0;
	for (i = dpindex; i < RIO_NDROPPREC; i++) {
		prec = &rp->rio_precstate[i];
		avg = prec->avg;
		if (prec->idle) {
			prec->idle = 0;
			if (now.tv_sec == 0)
				microuptime(&now);
			t = (now.tv_sec - prec->last.tv_sec);
			if (t > 60)
				avg = 0;
			else {
				t = t * 1000000 +
				    (now.tv_usec - prec->last.tv_usec);
				n = t / rp->rio_pkttime;
				
				if (n > 0) {
					avg = (avg >> FP_SHIFT) *
					    pow_w(rp->rio_wtab, n);
				}
			}
		}

		
		avg += (prec->qlen << FP_SHIFT) - (avg >> rp->rio_wshift);
		prec->avg = avg;		
		

		prec->count++;
	}

	prec = &rp->rio_precstate[dpindex];
	avg = prec->avg;

	
	droptype = DTYPE_NODROP;
	if (avg >= prec->th_min_s && prec->qlen > 1) {
		if (avg >= prec->th_max_s) {
			
			droptype = DTYPE_FORCED;
		} else if (prec->old == 0) {
			
			prec->count = 1;
			prec->old = 1;
		} else if (drop_early((avg - prec->th_min_s) >> rp->rio_wshift,
		    prec->probd, prec->count)) {
			
			droptype = DTYPE_EARLY;
		}
	} else {
		
		prec->old = 0;
	}

	

	if (droptype == DTYPE_NODROP && qlen(q) >= qlimit(q))
		droptype = DTYPE_FORCED;

	if (droptype != DTYPE_NODROP) {
		
		for (i = dpindex; i < RIO_NDROPPREC; i++)
			rp->rio_precstate[i].count = 0;

		if (droptype == DTYPE_EARLY)
			rp->q_stats[dpindex].drop_unforced++;
		else
			rp->q_stats[dpindex].drop_forced++;

		IFCQ_CONVERT_LOCK(&rp->rio_ifp->if_snd);
		m_freem(m);
		return (CLASSQEQ_DROPPED);
	}

	for (i = dpindex; i < RIO_NDROPPREC; i++)
		rp->rio_precstate[i].qlen++;

	
	RIOM_SET_PRECINDEX(tag, dpindex);

	if (rp->rio_flags & RIOF_CLEARDSCP)
		dsfield &= ~DSCP_MASK;

	if (dsfield != odsfield)
		write_dsfield(m, tag, dsfield);

	_addq(q, m);

	return (CLASSQEQ_SUCCESS);
}

static struct mbuf *
rio_getq_flow(struct rio *rp, class_queue_t *q, u_int32_t flow, boolean_t purge)
{
#pragma unused(purge)
	struct mbuf *m;
	int dpindex, i;

	
	if ((m = ((flow == 0) ? _getq(q) : _getq_flow(q, flow))) == NULL)
		return (NULL);

	VERIFY(m->m_flags & M_PKTHDR);

	dpindex = RIOM_GET_PRECINDEX(m_pftag(m));
	for (i = dpindex; i < RIO_NDROPPREC; i++) {
		if (--rp->rio_precstate[i].qlen == 0) {
			if (rp->rio_precstate[i].idle == 0) {
				rp->rio_precstate[i].idle = 1;
				microuptime(&rp->rio_precstate[i].last);
			}
		}
	}
	return (m);
}

struct mbuf *
rio_getq(rio_t *rp, class_queue_t *q)
{
	return (rio_getq_flow(rp, q, 0, FALSE));
}

void
rio_purgeq(struct rio *rp, class_queue_t *q, u_int32_t flow, u_int32_t *packets,
    u_int32_t *bytes)
{
	u_int32_t cnt = 0, len = 0;
	struct mbuf *m;

	IFCQ_CONVERT_LOCK(&rp->rio_ifp->if_snd);

	while ((m = rio_getq_flow(rp, q, flow, TRUE)) != NULL) {
		cnt++;
		len += m_pktlen(m);
		m_freem(m);
	}

	if (packets != NULL)
		*packets = cnt;
	if (bytes != NULL)
		*bytes = len;
}

void
rio_updateq(rio_t *rp, cqev_t ev)
{
#pragma unused(rp, ev)
	
}

int
rio_suspendq(rio_t *rp, class_queue_t *q, boolean_t on)
{
#pragma unused(rp, q, on)
	return (ENOTSUP);
}
#endif 
