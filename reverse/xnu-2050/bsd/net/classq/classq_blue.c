

#include <sys/cdefs.h>

#if CLASSQ_BLUE

#include <sys/param.h>
#include <sys/malloc.h>
#include <sys/mbuf.h>
#include <sys/socket.h>
#include <sys/sockio.h>
#include <sys/systm.h>
#include <sys/proc.h>
#include <sys/errno.h>
#include <sys/kernel.h>
#include <sys/kauth.h>

#include <kern/zalloc.h>

#include <net/if.h>
#include <net/if_var.h>
#include <net/if_types.h>

#include <netinet/in.h>
#include <netinet/in_systm.h>
#include <netinet/ip.h>
#if INET6
#include <netinet/ip6.h>
#endif

#include <net/classq/classq_blue.h>
#include <net/net_osdep.h>

#define	BLUE_LIMIT	200		

#define	BLUE_ZONE_MAX	32		
#define	BLUE_ZONE_NAME	"classq_blue"	

static unsigned int blue_size;		
static struct zone *blue_zone;		

static struct mbuf *blue_getq_flow(struct blue *, class_queue_t *,
    u_int32_t, boolean_t);
static int blue_drop_early(struct blue *);

void
blue_init(void)
{
	_CASSERT(BLUEF_ECN4 == CLASSQF_ECN4);
	_CASSERT(BLUEF_ECN6 == CLASSQF_ECN6);

	blue_size = sizeof (struct blue);
	blue_zone = zinit(blue_size, BLUE_ZONE_MAX * blue_size,
	    0, BLUE_ZONE_NAME);
	if (blue_zone == NULL) {
		panic("%s: failed allocating %s", __func__, BLUE_ZONE_NAME);
		
	}
	zone_change(blue_zone, Z_EXPAND, TRUE);
	zone_change(blue_zone, Z_CALLERACCT, TRUE);
}

struct blue *
blue_alloc(struct ifnet *ifp, u_int32_t max_pmark, u_int32_t hold_time,
    u_int32_t flags)
{
	struct blue *bp;

	VERIFY(ifp != NULL);

	bp = zalloc(blue_zone);
	if (bp == NULL)
		return (NULL);

	bzero(bp, blue_size);
	bp->blue_idle = 1;
	bp->blue_flags = (flags & BLUEF_USERFLAGS);
	bp->blue_ifp = ifp;

	if (max_pmark == 0)
		bp->blue_max_pmark = 1000;
	else
		bp->blue_max_pmark = max_pmark;

	if (hold_time == 0)
		bp->blue_hold_time = 50000;
	else
		bp->blue_hold_time = hold_time;

	microuptime(&bp->blue_last);

	return (bp);
}

void
blue_destroy(struct blue *bp)
{
	zfree(blue_zone, bp);
}

void
blue_getstats(struct blue *bp, struct blue_stats *sp)
{
	sp->q_pmark		= bp->blue_pmark;
	sp->drop_forced		= bp->blue_stats.drop_forced;
	sp->drop_unforced	= bp->blue_stats.drop_unforced;
	sp->marked_packets	= bp->blue_stats.marked_packets;
}

#define	DTYPE_NODROP	0	
#define	DTYPE_FORCED	1	
#define	DTYPE_EARLY	2	

int
blue_addq(struct blue *bp, class_queue_t *q, struct mbuf *m,
    struct pf_mtag *tag)
{
	int droptype;

	

	if (bp->blue_idle) {
		struct timeval now;
		u_int32_t t;

		bp->blue_idle = 0;
		microuptime(&now);
		t = (now.tv_sec - bp->blue_last.tv_sec);
		if (t > 1) {
			bp->blue_pmark = 1;
			microuptime(&bp->blue_last);
		} else {
			t = t * 1000000 + (now.tv_usec - bp->blue_last.tv_usec);
			if (t > bp->blue_hold_time) {
				bp->blue_pmark--;
				if (bp->blue_pmark < 0)
					bp->blue_pmark = 0;
				microuptime(&bp->blue_last);
			}
		}
	}

	
	droptype = DTYPE_NODROP;
	if (blue_drop_early(bp) && qlen(q) > 1) {
		
		if ((bp->blue_flags & BLUEF_ECN) &&
		    (tag->pftag_flags & PF_TAG_TCP) &&	
		    mark_ecn(m, tag, bp->blue_flags)) {
			
			bp->blue_stats.marked_packets++;
		} else {
			
			droptype = DTYPE_EARLY;
		}
	}

	
	if (droptype == DTYPE_NODROP && qlen(q) >= qlimit(q))
		droptype = DTYPE_FORCED;

	
	if (droptype != DTYPE_EARLY)
		_addq(q, m);

	if (droptype != DTYPE_NODROP) {
		if (droptype == DTYPE_EARLY) {
			
			bp->blue_stats.drop_unforced++;
		} else {
			struct timeval now;
			u_int32_t t;
			
			m = _getq_random(q);
			microuptime(&now);
			t = (now.tv_sec - bp->blue_last.tv_sec);
			t = t * 1000000 + (now.tv_usec - bp->blue_last.tv_usec);
			if (t > bp->blue_hold_time) {
				bp->blue_pmark += bp->blue_max_pmark >> 3;
				if (bp->blue_pmark > bp->blue_max_pmark)
					bp->blue_pmark = bp->blue_max_pmark;
				microuptime(&bp->blue_last);
			}
			bp->blue_stats.drop_forced++;
		}
		IFCQ_CONVERT_LOCK(&bp->blue_ifp->if_snd);
		m_freem(m);
		return (CLASSQEQ_DROPPED);
	}
	
	return (CLASSQEQ_SUCCESS);
}

static struct mbuf *
blue_getq_flow(struct blue *bp, class_queue_t *q, u_int32_t flow,
    boolean_t purge)
{
#pragma unused(purge)
	struct mbuf *m;

	
	if ((m = ((flow == 0) ? _getq(q) : _getq_flow(q, flow))) == NULL) {
		if (bp->blue_idle == 0) {
			bp->blue_idle = 1;
			microuptime(&bp->blue_last);
		}
		return (NULL);
	}

	bp->blue_idle = 0;
	return (m);
}

struct mbuf *
blue_getq(struct blue *bp, class_queue_t *q)
{
	return (blue_getq_flow(bp, q, 0, FALSE));
}

void
blue_purgeq(struct blue *bp, class_queue_t *q, u_int32_t flow,
    u_int32_t *packets, u_int32_t *bytes)
{
	u_int32_t cnt = 0, len = 0;
	struct mbuf *m;

	IFCQ_CONVERT_LOCK(&bp->blue_ifp->if_snd);

	while ((m = blue_getq_flow(bp, q, flow, TRUE)) != NULL) {
		cnt++;
		len += m_pktlen(m);
		m_freem(m);
	}

	if (packets != NULL)
		*packets = cnt;
	if (bytes != NULL)
		*bytes = len;
}

static int
blue_drop_early(struct blue *bp)
{
	if ((random() % (unsigned)bp->blue_max_pmark) <
	    (unsigned)bp->blue_pmark) {
		
		return (1);
	}
	
	return (0);
}

void
blue_updateq(struct blue *bp, cqev_t ev)
{
#pragma unused(bp, ev)
	
}

int
blue_suspendq(struct blue *bp, class_queue_t *q, boolean_t on)
{
#pragma unused(bp, q, on)
	return (ENOTSUP);
}
#endif 
