

#include <sys/param.h>
#include <sys/socket.h>
#include <sys/protosw.h>
#include <sys/domain.h>
#include <sys/mcache.h>
#include <sys/mbuf.h>
#include <sys/time.h>
#include <sys/kernel.h>
#include <sys/systm.h>
#include <sys/proc_internal.h>
#include <sys/sysctl.h>
#include <sys/syslog.h>
#include <sys/queue.h>

#include <net/dlil.h>

#include <pexpert/pexpert.h>

void init_domain(struct domain *dp) __attribute__((section("__TEXT, initcode")));
void prepend_domain(struct domain *dp) __attribute__((section("__TEXT, initcode")));

void	pfslowtimo(void *);

struct protosw *pffindprotonotype(int, int);
struct protosw *pffindprotonotype_locked(int , int , int);
struct domain *pffinddomain(int);
static void net_update_uptime(void);

lck_grp_t		*domain_proto_mtx_grp;
lck_attr_t	*domain_proto_mtx_attr;
static lck_grp_attr_t	*domain_proto_mtx_grp_attr;
decl_lck_mtx_data(static, domain_proto_mtx);
extern int		do_reclaim;

extern sysctlfn net_sysctl;

static u_int64_t _net_uptime;

static void
init_proto(struct protosw *pr)
{
	TAILQ_INIT(&pr->pr_filter_head);
	if (pr->pr_init)
		(*pr->pr_init)();

	
	pr->pr_init = 0;
}

void
init_domain(struct domain *dp)
{
	struct protosw  *pr;
	
	if ((dp->dom_mtx = lck_mtx_alloc_init(domain_proto_mtx_grp, domain_proto_mtx_attr)) == NULL) {
		printf("init_domain: can't init domain mtx for domain=%s\n", dp->dom_name);
		return;	
	}

	if (dp->dom_init)
		(*dp->dom_init)();

	

	for (pr = dp->dom_protosw; pr; pr = pr->pr_next) {
		if (pr->pr_usrreqs == 0)
			panic("domaininit: %ssw[%d] has no usrreqs!",
			      dp->dom_name, 
			      (int)(pr - dp->dom_protosw));

#if __APPLE__
	

		if (pr->pr_unused != NULL) {
			printf("init_domain: warning %s, proto %d: pr_fasttimo is deprecated and won't be called\n", 
				dp->dom_name, pr->pr_protocol);
		}
#endif

		init_proto(pr);

	}

	
	if (_max_linkhdr < 16)		
		_max_linkhdr = 16;
	_max_linkhdr = max_linkhdr;	

	if (dp->dom_protohdrlen > _max_protohdr)
		_max_protohdr = dp->dom_protohdrlen;
	_max_protohdr = max_protohdr;	

	max_hdr = max_linkhdr + max_protohdr;
	max_datalen = MHLEN - max_hdr;
}

void
prepend_domain(struct domain *dp) 
{	
	lck_mtx_assert(&domain_proto_mtx, LCK_MTX_ASSERT_OWNED);
	dp->dom_next = domains; 
	domains = dp; 
}

void
net_add_domain(struct domain *dp)
{
	int do_unlock;

	kprintf("Adding domain %s (family %d)\n", dp->dom_name,
		dp->dom_family);
	

	do_unlock = domain_proto_mtx_lock();
	prepend_domain(dp);

	init_domain(dp);
	domain_proto_mtx_unlock(do_unlock);

}

int
net_del_domain(struct domain *dp)
{	register struct domain *dp1, *dp2;
	register int retval = 0;
	int do_unlock;

	do_unlock = domain_proto_mtx_lock();
 
	if (dp->dom_refs) {
		domain_proto_mtx_unlock(do_unlock);
		return(EBUSY);
     }

	for (dp2 = NULL, dp1 = domains; dp1; dp2 = dp1, dp1 = dp1->dom_next)
	{	if (dp == dp1)
			break;
	}
	if (dp1)
	{	if (dp2)
			dp2->dom_next = dp1->dom_next;
		else
			domains = dp1->dom_next;
	} else
		retval = EPFNOSUPPORT;
	domain_proto_mtx_unlock(do_unlock);

	return(retval);
}

int
net_add_proto(struct protosw *pp, struct domain *dp)
{	register struct protosw *pp1, *pp2;

	for (pp2 = NULL, pp1 = dp->dom_protosw; pp1; pp1 = pp1->pr_next)
	{	if (pp1->pr_type == pp->pr_type &&
		    pp1->pr_protocol == pp->pr_protocol) {
			return(EEXIST);
		}
		pp2 = pp1;
	}
	if (pp2 == NULL)
		dp->dom_protosw = pp;
	else
		pp2->pr_next = pp;

	init_proto(pp);

	return(0);
}

int
net_del_proto(int type, int protocol, struct domain *dp)
{
	register struct protosw *pp1, *pp2;

	for (pp2 = NULL, pp1 = dp->dom_protosw; pp1; pp1 = pp1->pr_next)
	{	if (pp1->pr_type == type &&
		    pp1->pr_protocol == protocol)
			break;
		pp2 = pp1;
	}
        if (pp1 == NULL) {
			return(ENXIO);
		}
	if (pp2)
		pp2->pr_next = pp1->pr_next;
	else
		dp->dom_protosw = pp1->pr_next;
	return(0);
}

#if NS
extern struct domain nsdomain;
#endif
#if ISO
extern struct domain isodomain;
#endif
#if CCITT
extern struct domain ccittdomain;
#endif

#if NETAT
extern struct domain atalkdomain;
#endif
#if INET6
extern struct domain inet6domain;
#endif
#if IPSEC
extern struct domain keydomain;
#endif

extern struct domain routedomain, ndrvdomain, inetdomain;
extern struct domain systemdomain;

void
domaininit(void)
{
	register struct domain *dp;
	int do_unlock;

	

	domain_proto_mtx_grp_attr = lck_grp_attr_alloc_init();

	domain_proto_mtx_grp = lck_grp_alloc_init("domain", domain_proto_mtx_grp_attr);
		
	

	domain_proto_mtx_attr = lck_attr_alloc_init();

	lck_mtx_init(&domain_proto_mtx, domain_proto_mtx_grp,
	             domain_proto_mtx_attr);
	

	do_unlock = domain_proto_mtx_lock();

	prepend_domain(&localdomain);
	prepend_domain(&inetdomain);
#if NETAT
	prepend_domain(&atalkdomain);
#endif
#if INET6
	prepend_domain(&inet6domain);
#endif
        prepend_domain(&routedomain);

#if IPSEC
	prepend_domain(&keydomain);
#endif

#if NS
	prepend_domain(&nsdomain);
#endif
#if ISO
	prepend_domain(&isodomain);
#endif
#if CCITT
	prepend_domain(&ccittdomain);
#endif
	prepend_domain(&ndrvdomain);

	prepend_domain(&systemdomain);

	

	for (dp = domains; dp; dp = dp->dom_next)
		init_domain(dp);

	domain_proto_mtx_unlock(do_unlock);
	timeout(pfslowtimo, NULL, 1);
}

static __inline__ struct domain *
pffinddomain_locked(int pf)
{
	struct domain *dp;

	dp = domains;
	while (dp != NULL)
	{	if (dp->dom_family == pf) {
			break;
		}
		dp = dp->dom_next;
	}
	return (dp);
}

struct protosw *
pffindtype(int family, int type)
{
	register struct domain *dp;
	register struct protosw *pr;
	int do_unlock;

	do_unlock = domain_proto_mtx_lock();
	dp = pffinddomain_locked(family);
	if (dp == NULL) {
		domain_proto_mtx_unlock(do_unlock);
		return (NULL);
	}
	for (pr = dp->dom_protosw; pr; pr = pr->pr_next)
		if (pr->pr_type && pr->pr_type == type) {
			domain_proto_mtx_unlock(do_unlock);
			return (pr);
		}
	domain_proto_mtx_unlock(do_unlock);
	return (0);
}

struct domain *
pffinddomain(int pf)
{
	struct domain *dp;
	int do_unlock;

	do_unlock = domain_proto_mtx_lock();
	dp = pffinddomain_locked(pf);
	domain_proto_mtx_unlock(do_unlock);
	return(dp);
}

struct protosw *
pffindproto(int family, int protocol, int type)
{
	register struct protosw *pr;
	int do_unlock;
	do_unlock = domain_proto_mtx_lock();
	pr = pffindproto_locked(family, protocol, type);
	domain_proto_mtx_unlock(do_unlock);
	return (pr);
}

struct protosw *
pffindproto_locked(int family, int protocol, int type)
{
	register struct domain *dp;
	register struct protosw *pr;
	struct protosw *maybe = 0;

	if (family == 0)
		return (0);
	dp = pffinddomain_locked(family);
	if (dp == NULL) {
		return (NULL);
	}
	for (pr = dp->dom_protosw; pr; pr = pr->pr_next) {
		if ((pr->pr_protocol == protocol) && (pr->pr_type == type))
			return (pr);

		if (type == SOCK_RAW && pr->pr_type == SOCK_RAW &&
		    pr->pr_protocol == 0 && maybe == (struct protosw *)0)
			maybe = pr;
	}
	return (maybe);
}

struct protosw *
pffindprotonotype_locked(int family, int protocol, __unused int type)
{
	register struct domain *dp;
	register struct protosw *pr;

	if (family == 0)
		return (0);
	dp = pffinddomain_locked(family);
	if (dp == NULL) {
		return (NULL);
	}
	for (pr = dp->dom_protosw; pr; pr = pr->pr_next) {
		if (pr->pr_protocol == protocol) {
			return (pr);
		}
	}
	return (NULL);
}

struct protosw *
pffindprotonotype(int family, int protocol)
{
	register struct protosw *pr;
	int do_unlock;
	if (protocol == 0) {
		return (NULL);
	}
	do_unlock = domain_proto_mtx_lock();
	pr = pffindprotonotype_locked(family, protocol, 0);
	domain_proto_mtx_unlock(do_unlock);
	return (pr);
}

int
net_sysctl(int *name, u_int namelen, user_addr_t oldp, size_t *oldlenp, 
           user_addr_t newp, size_t newlen, __unused struct proc *p)
{
	register struct domain *dp;
	register struct protosw *pr;
	int family, protocol, error;
	int do_unlock;

	

	if (namelen < 3)
		return (EISDIR);		
	family = name[0];
	protocol = name[1];

	if (family == 0)
		return (0);
	do_unlock = domain_proto_mtx_lock();
	for (dp = domains; dp; dp = dp->dom_next)
		if (dp->dom_family == family)
			goto found;
	domain_proto_mtx_unlock(do_unlock);
	return (ENOPROTOOPT);
found:
	for (pr = dp->dom_protosw; pr; pr = pr->pr_next)
		if (pr->pr_protocol == protocol && pr->pr_sysctl) {
			error = (*pr->pr_sysctl)(name + 2, namelen - 2,
			    (void *)(uintptr_t)oldp, oldlenp, (void *)(uintptr_t)newp, newlen);
			domain_proto_mtx_unlock(do_unlock);
			return (error);
		}
	domain_proto_mtx_unlock(do_unlock);
	return (ENOPROTOOPT);
}

void
pfctlinput(int cmd, struct sockaddr *sa)
{
	pfctlinput2(cmd, sa, (void*)0);
}

void
pfctlinput2(int cmd, struct sockaddr *sa, void *ctlparam)
{
	struct domain *dp;
	struct protosw *pr;
	int do_unlock;

	if (!sa)
		return;

	do_unlock = domain_proto_mtx_lock();
	for (dp = domains; dp; dp = dp->dom_next)
		for (pr = dp->dom_protosw; pr; pr = pr->pr_next)
			if (pr->pr_ctlinput)
				(*pr->pr_ctlinput)(cmd, sa, ctlparam);
	domain_proto_mtx_unlock(do_unlock);
}

void
pfslowtimo(__unused void *arg)
{
	register struct domain *dp;
	register struct protosw *pr;
	int do_unlock;

	

	net_update_uptime();

	do_unlock = domain_proto_mtx_lock();
	for (dp = domains; dp; dp = dp->dom_next) 
		for (pr = dp->dom_protosw; pr; pr = pr->pr_next) {
			if (pr->pr_slowtimo)
				(*pr->pr_slowtimo)();
			if ((do_reclaim || (pr->pr_flags & PR_AGGDRAIN)) &&
			    pr->pr_drain)
				(*pr->pr_drain)();
		}
	do_reclaim = 0;
	domain_proto_mtx_unlock(do_unlock);
	timeout(pfslowtimo, NULL, hz/PR_SLOWHZ);
}

static void
net_update_uptime(void)
{
	struct timeval tv;

	microuptime(&tv);
	_net_uptime = tv.tv_sec;
}

u_int64_t
net_uptime(void)
{
	
	if (_net_uptime == 0)
		net_update_uptime();

	return (_net_uptime);
}

int
domain_proto_mtx_lock(void)
{
	int held = net_thread_check_lock(NET_THREAD_HELD_DOMAIN);
	if (!held) {
		lck_mtx_lock(&domain_proto_mtx);
		net_thread_set_lock(NET_THREAD_HELD_DOMAIN);
	}
	lck_mtx_assert(&domain_proto_mtx, LCK_MTX_ASSERT_OWNED);
	return !held;
}

void
domain_proto_mtx_unlock(int do_unlock)
{
	if (do_unlock) {
		net_thread_unset_lock(NET_THREAD_HELD_DOMAIN);
		lck_mtx_unlock(&domain_proto_mtx);
		lck_mtx_assert(&domain_proto_mtx, LCK_MTX_ASSERT_NOTOWNED);
	}
}
