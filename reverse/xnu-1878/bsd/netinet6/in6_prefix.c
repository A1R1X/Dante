

#include <sys/param.h>
#include <sys/malloc.h>
#include <sys/kernel.h>
#include <sys/socket.h>
#include <sys/socketvar.h>
#include <sys/sockio.h>
#include <sys/systm.h>
#include <sys/syslog.h>
#include <sys/proc.h>

#include <net/if.h>

#include <netinet/in.h>
#include <netinet/in_var.h>
#include <netinet/ip6.h>
#include <netinet6/in6_prefix.h>
#include <netinet6/ip6_var.h>

#ifdef __APPLE__
#define M_IP6RR 	M_IP6MISC
#define M_RR_ADDR 	M_IP6MISC
#else
static MALLOC_DEFINE(M_IP6RR, "ip6rr", "IPv6 Router Renumbering Prefix");
static MALLOC_DEFINE(M_RR_ADDR, "rp_addr", "IPv6 Router Renumbering Ifid");
#endif

struct rr_prhead rr_prefix;

#include <net/net_osdep.h>

static void	add_each_addr(struct socket *so, struct rr_prefix *rpp,
				   struct rp_addr *rap);
static int create_ra_entry(struct rp_addr **rapp);
static int add_each_prefix(struct socket *so, struct rr_prefix *rpp);
static void free_rp_entries(struct rr_prefix *rpp);
static int link_stray_ia6s(struct rr_prefix *rpp);
static void	rp_remove(struct rr_prefix *rpp);
extern lck_mtx_t *prefix6_mutex;

static void
bit_copy(char *tgt, u_int tgtsize, char *src, u_int srcsize,
	 u_int off, u_int len)
{
	char *sp, *tp;

	
	if (srcsize < off || srcsize < (off + len) ||
	    tgtsize < off || tgtsize < (off + len)) {
		log(LOG_ERR,
		    "in6_prefix.c: bit_copy: invalid args: srcsize %d,\n"
		    "tgtsize %d, off %d, len %d\n", srcsize, tgtsize, off,
		    len);
		return;
	}

	
	for (sp = src, tp = tgt; off >= 8; sp++, tp++)
		off-=8;
	
	if (off) {
		char setbit;
		int startbits;

		startbits = min((8 - off), len);

		for (setbit = (0x80 >> off); startbits;
		     setbit >>= 1, startbits--, len--)
				*tp  |= (setbit & *sp);
		tp++;
		sp++;
	}
	
	for (; len >= 8; sp++, tp++) {
		*tp = *sp;
		len-=8;
	}
	
	if (len) {
		char setbit;

		for (setbit = 0x80; len; setbit >>= 1, len--)
			*tp  |= (setbit & *sp);
	}
}

static struct ifprefix *
in6_prefixwithifp(struct ifnet *ifp, int plen, struct in6_addr *dst)
{
	struct ifprefix *ifpr;

	
	ifnet_lock_shared(ifp);
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr;
	     ifpr = TAILQ_NEXT(ifpr, ifpr_list))
	{
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
 			continue;
		if (plen <= in6_matchlen(dst, IFPR_IN6(ifpr)))
			break;
	}
	ifnet_lock_done(ifp);
	return (ifpr);
}

#if 0

static struct rr_prefix *
search_matched_prefix(struct ifnet *ifp, struct in6_prefixreq *ipr)
{
	struct ifprefix *ifpr;
	struct ifaddr *ifa;
	struct rr_prefix *rpp;

	
	ifpr = in6_prefixwithifp(ifp, ipr->ipr_plen,
				 &ipr->ipr_prefix.sin6_addr);
	if (ifpr != NULL)
		return ifpr2rp(ifpr);

	

	ifnet_lock_shared(ifp);
	TAILQ_FOREACH(ifa, &ifp->if_addrlist, ifa_list)
	{
		IFA_LOCK(ifa);
		if (ifa->ifa_addr->sa_family != AF_INET6) {
			IFA_UNLOCK(ifa);
			continue;
		}
		if (ipr->ipr_plen <=
		    in6_matchlen(&ipr->ipr_prefix.sin6_addr, IFA_IN6(ifa))) {
			
			break;
		}
		IFA_UNLOCK(ifa);
	}
	if (ifa == NULL) {
		ifnet_lock_done(ifp);
		return NULL;
	}
	IFA_LOCK_ASSERT_HELD(ifa);
	rpp = ifpr2rp(((struct in6_ifaddr *)ifa)->ia6_ifpr);
	IFA_UNLOCK(ifa);
	if (rpp != 0) {
		ifnet_lock_done(ifp);
		return rpp;
	}
	
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr;
	     ifpr = TAILQ_NEXT(ifpr, ifpr_list))
	{
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
			continue;
		if (ifpr->ifpr_plen <= in6_matchlen(IFA_IN6(ifa),
						    IFPR_IN6(ifpr)))
			break;
	}
	ifnet_lock_done(ifp);
	if (ifpr != NULL)
		log(LOG_ERR,  "in6_prefix.c: search_matched_prefix: addr %s"
		    "has no pointer to prefix %s\n", ip6_sprintf(IFA_IN6(ifa)),
		    ip6_sprintf(IFPR_IN6(ifpr)));
	return ifpr2rp(ifpr);
}

static int
mark_matched_prefixes(u_int32_t cmd, struct ifnet *ifp, struct in6_rrenumreq *irr)
{
	struct ifprefix *ifpr;
	struct ifaddr *ifa;
	int matchlen, matched = 0;

	
	ifnet_lock_exclusive(ifp);	
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr;
	     ifpr = TAILQ_NEXT(ifpr, ifpr_list))
	{
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
			continue;
		matchlen = in6_matchlen(&irr->irr_matchprefix.sin6_addr,
					IFPR_IN6(ifpr));
		if (irr->irr_m_minlen > ifpr->ifpr_plen ||
		    irr->irr_m_maxlen < ifpr->ifpr_plen ||
		    irr->irr_m_len > matchlen)
 			continue;
		matched = 1;
		ifpr2rp(ifpr)->rp_statef_addmark = 1;
		if (cmd == SIOCCIFPREFIX_IN6)
			ifpr2rp(ifpr)->rp_statef_delmark = 1;
	}

	

	TAILQ_FOREACH(ifa, &ifp->if_addrlist, ifa_list)
	{
		struct rr_prefix *rpp;

		IFA_LOCK(ifa);
		if (ifa->ifa_addr->sa_family != AF_INET6) {
			IFA_UNLOCK(ifa);
			continue;
		}
		matchlen = in6_matchlen(&irr->irr_matchprefix.sin6_addr,
					IFA_IN6(ifa));
		if (irr->irr_m_minlen > matchlen ||
		    irr->irr_m_maxlen < matchlen || irr->irr_m_len > matchlen) {
			IFA_UNLOCK(ifa);
			continue;
		}
		rpp = ifpr2rp(((struct in6_ifaddr *)ifa)->ia6_ifpr);
		if (rpp != 0) {
			matched = 1;
			rpp->rp_statef_addmark = 1;
			if (cmd == SIOCCIFPREFIX_IN6)
				rpp->rp_statef_delmark = 1;
		} else {
			log(LOG_WARNING, "in6_prefix.c: mark_matched_prefixes:"
			    "no back pointer to ifprefix for %s. "
			    "ND autoconfigured addr?\n",
			    ip6_sprintf(IFA_IN6(ifa)));
		}
		IFA_UNLOCK(ifa);
	}
	ifnet_lock_done(ifp);
	return matched;
}

static void
delmark_global_prefixes(struct ifnet *ifp, __unused struct in6_rrenumreq *irr)
{
	struct ifprefix *ifpr;

	
	ifnet_lock_exclusive(ifp);
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr;
	     ifpr = TAILQ_NEXT(ifpr, ifpr_list))
	{
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
			continue;
		
		if (in6_addrscope(RP_IN6(ifpr2rp(ifpr))) ==
		    IPV6_ADDR_SCOPE_GLOBAL)
			ifpr2rp(ifpr)->rp_statef_delmark = 1;
	}
	ifnet_lock_done(ifp);
}

static void
unmark_prefixes(struct ifnet *ifp)
{
	struct ifprefix *ifpr;

	
	ifnet_lock_exclusive(ifp);
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr;
	     ifpr = TAILQ_NEXT(ifpr, ifpr_list))
	{
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
 			continue;
		
		ifpr2rp(ifpr)->rp_statef_addmark = 0;
		ifpr2rp(ifpr)->rp_statef_delmark = 0;
	}
	ifnet_lock_done(ifp);
}
#endif

static void
init_prefix_ltimes(struct rr_prefix *rpp)
{
	struct timeval timenow;

	getmicrotime(&timenow);

	if (rpp->rp_pltime == RR_INFINITE_LIFETIME ||
	    rpp->rp_rrf_decrprefd == 0)
		rpp->rp_preferred = 0;
	else
		rpp->rp_preferred = timenow.tv_sec + rpp->rp_pltime;
	if (rpp->rp_vltime == RR_INFINITE_LIFETIME ||
	    rpp->rp_rrf_decrvalid == 0)
		rpp->rp_expire = 0;
	else
		rpp->rp_expire = timenow.tv_sec + rpp->rp_vltime;
}

static int
rr_are_ifid_equal(struct in6_addr *ii1, struct in6_addr *ii2, int ii_len)
{
	int ii_bytelen, ii_bitlen;
	int p_bytelen, p_bitlen;

	
	if (1 > ii_len ||
	    ii_len > 124) { 
		log(LOG_ERR, "rr_are_ifid_equal: invalid ifid length(%d)\n",
		    ii_len);
		return(0);
	}

	ii_bytelen = ii_len / 8;
	ii_bitlen = ii_len % 8;

	p_bytelen = sizeof(struct in6_addr) - ii_bytelen - 1;
	p_bitlen = 8 - ii_bitlen;

	if (bcmp(ii1->s6_addr + p_bytelen + 1, ii2->s6_addr + p_bytelen + 1,
		 ii_bytelen))
		return(0);
	if (((ii1->s6_addr[p_bytelen] << p_bitlen) & 0xff) !=
	    ((ii2->s6_addr[p_bytelen] << p_bitlen) & 0xff))
		return(0);

	return(1);
}

static struct rp_addr *
search_ifidwithprefix(struct rr_prefix *rpp, struct in6_addr *ifid)
{
	struct rp_addr *rap;

	lck_mtx_lock(prefix6_mutex);
	LIST_FOREACH(rap, &rpp->rp_addrhead, ra_entry)
	{
		if (rr_are_ifid_equal(ifid, &rap->ra_ifid,
				      (sizeof(struct in6_addr) << 3) -
				      rpp->rp_plen))
			break;
	}
	lck_mtx_unlock(prefix6_mutex);
	return rap;
}

static int
assign_ra_entry(struct rr_prefix *rpp, int iilen, struct in6_ifaddr *ia)
{
	int error = 0;
	struct rp_addr *rap;

	if ((error = create_ra_entry(&rap)) != 0)
		return error;

	
	IFA_LOCK(&ia->ia_ifa);
	bit_copy((caddr_t)&rap->ra_ifid, sizeof(rap->ra_ifid) << 3,
	    (caddr_t)IA6_IN6(ia), sizeof(*IA6_IN6(ia)) << 3,
	    rpp->rp_plen, iilen);
	
	rap->ra_addr = ia;
	IFA_ADDREF_LOCKED(&rap->ra_addr->ia_ifa);
#if 0 
	ia->ia6_ifpr = rp2ifpr(rpp);
#endif
	IFA_UNLOCK(&ia->ia_ifa);
	lck_mtx_lock(prefix6_mutex);
	LIST_INSERT_HEAD(&rpp->rp_addrhead, rap, ra_entry);
	lck_mtx_unlock(prefix6_mutex);

	return 0;
}

static int
in6_prefix_add_llifid(__unused int iilen, struct in6_ifaddr *ia)
{
	struct rr_prefix *rpp;
	struct rp_addr *rap;
	struct socket so;
	int error;

	if ((error = create_ra_entry(&rap)) != 0)
		return(error);
	
	IFA_LOCK(&ia->ia_ifa);
	bit_copy((caddr_t)&rap->ra_ifid, sizeof(rap->ra_ifid) << 3,
		 (caddr_t)IA6_IN6(ia), sizeof(*IA6_IN6(ia)) << 3,
		 64, (sizeof(rap->ra_ifid) << 3) - 64);
	IFA_UNLOCK(&ia->ia_ifa);
	
	bzero(&so, sizeof(so));
	
	lck_mtx_lock(prefix6_mutex);
	LIST_FOREACH(rpp, &rr_prefix, rp_entry)
	{
		

		if (rpp->rp_ifp != ia->ia_ifp)
			continue;

		LIST_INSERT_HEAD(&rpp->rp_addrhead, rap, ra_entry);
		add_each_addr(&so, rpp, rap);
	}
	lck_mtx_unlock(prefix6_mutex);
	return 0;
}

#if 0

int
in6_prefix_add_ifid(int iilen, struct in6_ifaddr *ia)
{
	struct in6_addr addr;
	int plen;
	struct ifprefix *ifpr;
	struct rp_addr *rap;
	int error = 0;

	IFA_LOCK_SPIN(&ia->ia_ifa);
	addr = *IA6_IN6(ia);
	plen = (sizeof(*IA6_IN6(ia)) << 3) - iilen;
	IFA_UNLOCK(&ia->ia_ifa);

	if (IN6_IS_ADDR_LINKLOCAL(&addr))
		return(in6_prefix_add_llifid(iilen, ia));
	ifpr = in6_prefixwithifp(ia->ia_ifp, plen, &addr);
	if (ifpr == NULL) {
		struct rr_prefix rp;
		struct socket so;
		struct ifnet *ifp;
		int pplen = (plen == 128) ? 64 : plen; 

		

		
		bzero(&rp, sizeof(rp));
		rp.rp_type = IN6_PREFIX_RR;
		rp.rp_ifp = ifp = ia->ia_ifp;
		rp.rp_plen = pplen;
		rp.rp_prefix.sin6_len = sizeof(rp.rp_prefix);
		rp.rp_prefix.sin6_family = AF_INET6;
		bit_copy((char *)RP_IN6(&rp), sizeof(*RP_IN6(&rp)) << 3,
			 (char *)&addr, sizeof (addr) << 3, 0, pplen);
		rp.rp_vltime = rp.rp_pltime = RR_INFINITE_LIFETIME;
		rp.rp_raf_onlink = 1;
		rp.rp_raf_auto = 1;
		
		rp.rp_rrf_decrvalid = rp.rp_rrf_decrprefd = 0;
		rp.rp_origin = PR_ORIG_RR; 

		
		ifnet_lock_shared(ifp);
		error = link_stray_ia6s(&rp);
		ifnet_lock_done(ifp);
		if (error != 0) {
			free_rp_entries(&rp);
			return error;
		}

		
		bzero(&so, sizeof(so));

		error = add_each_prefix(&so, &rp);

		
		free_rp_entries(&rp);

		if (error != 0)
			return error;

		
		ifpr = in6_prefixwithifp(ia->ia_ifp, pplen, &addr);
		if (ifpr == NULL)
			return 0;
	}
	rap = search_ifidwithprefix(ifpr2rp(ifpr), &addr);
	if (rap != NULL) {
		if (rap->ra_addr == NULL) {
			rap->ra_addr = ia;
			IFA_ADDREF(&rap->ra_addr->ia_ifa);
		} else if (rap->ra_addr != ia) {
			
			log(LOG_ERR, "ip6_prefix.c: addr %s/%d matched prefix"
			    " already has another ia %p(%s) on its ifid list\n",
			    ip6_sprintf(&addr), plen, rap->ra_addr,
			    ip6_sprintf(IA6_IN6(rap->ra_addr)));
			return EADDRINUSE ;
		}
		IFA_LOCK_SPIN(&ia->ia_ifa);
		ia->ia6_ifpr = ifpr;
		IFA_UNLOCK(&ia->ia_ifa);
		return 0;
	}
	error = assign_ra_entry(ifpr2rp(ifpr), iilen, ia);
	if (error == 0) {
		IFA_LOCK_SPIN(&ia->ia_ifa);
		ia->ia6_ifpr = ifpr;
		IFA_UNLOCK(&ia->ia_ifa);
	}
	return (error);
}
#endif

#if 0
void
in6_prefix_remove_ifid(__unused int iilen, struct in6_ifaddr *ia)
{
	struct rp_addr *rap;
	struct in6_addr addr;
	struct ifprefix *ifpr;

	IFA_LOCK_SPIN(&ia->ia_ifa);
	if ((ifpr = ia->ia6_ifpr) == NULL) {
		IFA_UNLOCK(&ia->ia_ifa);
		return;
	}
	addr = *IA6_IN6(ia);
	IFA_UNLOCK(&ia->ia_ifa);
	rap = search_ifidwithprefix(ifpr2rp(ifpr), &addr);
	if (rap != NULL) {
		lck_mtx_lock(prefix6_mutex);
		LIST_REMOVE(rap, ra_entry);
		lck_mtx_unlock(prefix6_mutex);
		if (rap->ra_addr) {
			IFA_REMREF(&rap->ra_addr->ia_ifa);
			rap->ra_addr = NULL;
		}
		FREE(rap, M_RR_ADDR);
	}

	if (LIST_EMPTY(&ifpr2rp(ifpr)->rp_addrhead))
		rp_remove(ifpr2rp(ifpr));
}
#endif

void
in6_purgeprefix(
	struct ifnet *ifp)
{
	struct ifprefix *ifpr, *nextifpr;

	
	ifnet_lock_exclusive(ifp);
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr;
	     ifpr = nextifpr)
	{
		nextifpr = TAILQ_NEXT(ifpr, ifpr_list);
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
 			continue;
		(void)delete_each_prefix(ifpr2rp(ifpr), PR_ORIG_KERNEL);
	}
	ifnet_lock_done(ifp);
}

static void
add_each_addr(struct socket *so, struct rr_prefix *rpp, struct rp_addr *rap)
{
	struct in6_ifaddr *ia6;
	struct in6_aliasreq ifra;
	struct proc *p = current_proc();
	int error, p64 = proc_is64bit(p);

	
	bzero(&ifra, sizeof(ifra));
	strncpy(ifra.ifra_name, if_name(rpp->rp_ifp), sizeof(ifra.ifra_name));
	ifra.ifra_addr.sin6_family = ifra.ifra_prefixmask.sin6_family =
		AF_INET6;
	ifra.ifra_addr.sin6_len = ifra.ifra_prefixmask.sin6_len =
		sizeof(ifra.ifra_addr);
	
	bit_copy((char *)&ifra.ifra_addr.sin6_addr,
		 sizeof(ifra.ifra_addr.sin6_addr) << 3,
		 (char *)RP_IN6(rpp), sizeof(*RP_IN6(rpp)) << 3,
		 0, rpp->rp_plen);
	
	bit_copy((char *)&ifra.ifra_addr.sin6_addr,
		 sizeof(ifra.ifra_addr.sin6_addr) << 3,
		 (char *)&rap->ra_ifid, sizeof(rap->ra_ifid) << 3,
		 rpp->rp_plen, (sizeof(rap->ra_ifid) << 3) - rpp->rp_plen);
	in6_prefixlen2mask(&ifra.ifra_prefixmask.sin6_addr, rpp->rp_plen);
	

	

	ifra.ifra_lifetime.ia6t_vltime = rpp->rp_vltime;
	ifra.ifra_lifetime.ia6t_pltime = rpp->rp_pltime;

	ia6 = in6ifa_ifpwithaddr(rpp->rp_ifp, &ifra.ifra_addr.sin6_addr);
	if (ia6 != NULL) {
		struct in6_ifaddr *ria6 = NULL;

		IFA_LOCK(&ia6->ia_ifa);
		if (ia6->ia6_ifpr == NULL) {
			
			if (rap->ra_addr != NULL)
				ria6 = rap->ra_addr;
			
			rap->ra_addr = ia6;
			ia6->ia6_ifpr = rp2ifpr(rpp);
			IFA_UNLOCK(&ia6->ia_ifa);
			if (ria6 != NULL)
				IFA_REMREF(&ria6->ia_ifa);
			return;
		}
		if (ia6->ia6_ifpr == rp2ifpr(rpp)) {
			if (rap->ra_addr != NULL)
				ria6 = rap->ra_addr;
			
			rap->ra_addr = ia6;
			IFA_UNLOCK(&ia6->ia_ifa);
			if (ria6 != NULL)
				IFA_REMREF(&ria6->ia_ifa);
			return;
		}
		

		log(LOG_ERR,
		    "in6_prefix.c: add_each_addr: addition of an addr %s/%d "
		    "failed because there is already another addr %s/%d\n",
		    ip6_sprintf(&ifra.ifra_addr.sin6_addr), rpp->rp_plen,
		    ip6_sprintf(IA6_IN6(ia6)),
		    in6_mask2len(&ia6->ia_prefixmask.sin6_addr, NULL));
		IFA_UNLOCK(&ia6->ia_ifa);
		IFA_REMREF(&ia6->ia_ifa);
		return;
	}
	
	if (rap->ra_flags.anycast != 0)
		ifra.ifra_flags |= IN6_IFF_ANYCAST;

	if (!p64) {
#if defined(__LP64__)
		struct in6_aliasreq_32 ifra_32;
		

		in6_aliasreq_64_to_32((struct in6_aliasreq_64 *)&ifra,
		    &ifra_32);
		error = in6_control(so, SIOCAIFADDR_IN6_32, (caddr_t)&ifra_32,
		    rpp->rp_ifp, p);
#else
		error = in6_control(so, SIOCAIFADDR_IN6, (caddr_t)&ifra,
		    rpp->rp_ifp, p);
#endif 
	} else {
#if defined(__LP64__)
		error = in6_control(so, SIOCAIFADDR_IN6, (caddr_t)&ifra,
		    rpp->rp_ifp, p);
#else
		struct in6_aliasreq_64 ifra_64;
		

		in6_aliasreq_32_to_64((struct in6_aliasreq_32 *)&ifra,
		    &ifra_64);
		error = in6_control(so, SIOCAIFADDR_IN6_64, (caddr_t)&ifra_64,
		    rpp->rp_ifp, p);
#endif 
	}

	if (error != 0) {
		log(LOG_ERR, "in6_prefix.c: add_each_addr: addition of an addr"
		    "%s/%d failed because in6_control failed for error %d\n",
		    ip6_sprintf(&ifra.ifra_addr.sin6_addr), rpp->rp_plen,
		    error);
		return;
	}

	

}

static int
rrpr_update(struct socket *so, struct rr_prefix *new)
{
	struct rr_prefix *rpp;
	struct ifprefix *ifpr;
	struct rp_addr *rap;

	
	ifnet_lock_exclusive(new->rp_ifp);
	for (ifpr = TAILQ_FIRST(&new->rp_ifp->if_prefixhead); ifpr;
	     ifpr = TAILQ_NEXT(ifpr, ifpr_list))
	{
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
 			continue;
		if (ifpr->ifpr_plen == new->rp_plen &&
		    in6_are_prefix_equal(IFPR_IN6(ifpr), RP_IN6(new),
					 ifpr->ifpr_plen))
			break;
	}
	rpp = ifpr2rp(ifpr);
	if (rpp != NULL) {
		

		

		if (rpp->rp_origin > new->rp_origin) {
			ifnet_lock_done(new->rp_ifp);
			return(EPERM);
		}

		
		rpp->rp_flags.prf_ra = new->rp_flags.prf_ra;
		if (rpp->rp_origin >= PR_ORIG_RR)
			rpp->rp_flags.prf_rr = new->rp_flags.prf_rr;
		rpp->rp_vltime = new->rp_vltime;
		rpp->rp_pltime = new->rp_pltime;
		rpp->rp_expire = new->rp_expire;
		rpp->rp_preferred = new->rp_preferred;
		rpp->rp_statef_delmark = 0; 
		

		lck_mtx_lock(prefix6_mutex);
		while (!LIST_EMPTY(&new->rp_addrhead))
		{
			rap = LIST_FIRST(&new->rp_addrhead);
			LIST_REMOVE(rap, ra_entry);
			if (search_ifidwithprefix(rpp, &rap->ra_ifid)
			    != NULL) {
				if (rap->ra_addr) {
					IFA_REMREF(&rap->ra_addr->ia_ifa);
					rap->ra_addr = NULL;
				}
				FREE(rap, M_RR_ADDR);
				continue;
			}
			LIST_INSERT_HEAD(&rpp->rp_addrhead, rap, ra_entry);
		}
		lck_mtx_unlock(prefix6_mutex);
	} else {
		

		
		rpp = (struct rr_prefix *)_MALLOC(sizeof(*rpp), M_IP6RR,
						 M_NOWAIT);
		if (rpp == NULL) {
			log(LOG_ERR, "in6_prefix.c: rrpr_update:%d"
			    ": ENOBUFS for rr_prefix\n", __LINE__);
			ifnet_lock_done(new->rp_ifp);
			return(ENOBUFS);
		}
		
		lck_mtx_lock(prefix6_mutex);
		*rpp = *new;
		LIST_INIT(&rpp->rp_addrhead);
		
		while (!LIST_EMPTY(&new->rp_addrhead))
		{
			rap = LIST_FIRST(&new->rp_addrhead);
			LIST_REMOVE(rap, ra_entry);
			LIST_INSERT_HEAD(&rpp->rp_addrhead, rap, ra_entry);
		}
		lck_mtx_unlock(prefix6_mutex);

		
		rpp->rp_ifpr.ifpr_prefix = (struct sockaddr *)&rpp->rp_prefix;
		
		{
			struct ifnet *ifp = rpp->rp_ifp;

			if ((ifpr = TAILQ_FIRST(&ifp->if_prefixhead))
			    != NULL) {
				for ( ; TAILQ_NEXT(ifpr, ifpr_list);
				      ifpr = TAILQ_NEXT(ifpr, ifpr_list))
					continue;
				TAILQ_NEXT(ifpr, ifpr_list) = rp2ifpr(rpp);
			} else
				TAILQ_FIRST(&ifp->if_prefixhead) =
					rp2ifpr(rpp);
			rp2ifpr(rpp)->ifpr_type = IN6_PREFIX_RR;
		}
		
		lck_mtx_lock(prefix6_mutex);
		LIST_INSERT_HEAD(&rr_prefix, rpp, rp_entry);
		lck_mtx_unlock(prefix6_mutex);
	}
	ifnet_lock_done(new->rp_ifp);

	if (!new->rp_raf_auto)
		return 0;

	

	lck_mtx_lock(prefix6_mutex);
	LIST_FOREACH(rap, &rpp->rp_addrhead, ra_entry) {
		struct in6_ifaddr *ia6;

		if ((ia6 = rap->ra_addr) != NULL) {
			IFA_LOCK(&ia6->ia_ifa);
			if (ia6->ia6_ifpr == NULL)
				ia6->ia6_ifpr = rp2ifpr(rpp);
			IFA_UNLOCK(&ia6->ia_ifa);
			continue;
		}
		add_each_addr(so, rpp, rap);
	}
	lck_mtx_unlock(prefix6_mutex);
	return 0;
}

static int
add_each_prefix(struct socket *so, struct rr_prefix *rpp)
{
	init_prefix_ltimes(rpp);
	return(rrpr_update(so, rpp));
}

static void
rp_remove(struct rr_prefix *rpp)
{

	
	lck_mtx_lock(prefix6_mutex);
	{
		struct ifnet *ifp = rpp->rp_ifp;
		struct ifprefix *ifpr;

		ifnet_lock_exclusive(ifp);
		if ((ifpr = TAILQ_FIRST(&ifp->if_prefixhead)) == rp2ifpr(rpp))
			TAILQ_FIRST(&ifp->if_prefixhead) =
				TAILQ_NEXT(ifpr, ifpr_list);
		else {
			while (TAILQ_NEXT(ifpr, ifpr_list) != NULL &&
			       (TAILQ_NEXT(ifpr, ifpr_list) != rp2ifpr(rpp)))
				ifpr = TAILQ_NEXT(ifpr, ifpr_list);
			if (TAILQ_NEXT(ifpr, ifpr_list))
				TAILQ_NEXT(ifpr, ifpr_list) =
					TAILQ_NEXT(rp2ifpr(rpp), ifpr_list);
 			else
 				printf("Couldn't unlink rr_prefix from ifp\n");
		}
		ifnet_lock_done(ifp);
	}
	
	LIST_REMOVE(rpp, rp_entry);
	lck_mtx_unlock(prefix6_mutex);
	FREE(rpp, M_IP6RR);
}

static int
create_ra_entry(struct rp_addr **rapp)
{
	*rapp = (struct rp_addr *)_MALLOC(sizeof(struct rp_addr), M_RR_ADDR,
					 M_NOWAIT);
	if (*rapp == NULL) {
		log(LOG_ERR, "in6_prefix.c:%d: ENOBUFS"
		    "for rp_addr\n", __LINE__);
		return ENOBUFS;
	}
	bzero(*rapp, sizeof(*(*rapp)));

	return 0;
}

#if 0
static int
init_newprefix(struct in6_rrenumreq *irr, struct ifprefix *ifpr,
	       struct rr_prefix *rpp)
{
	struct rp_addr *orap;

	
	bzero(rpp, sizeof(*rpp));
	rpp->rp_type = IN6_PREFIX_RR;
	rpp->rp_ifp = ifpr->ifpr_ifp;
	rpp->rp_plen = ifpr->ifpr_plen;
	rpp->rp_prefix.sin6_len = sizeof(rpp->rp_prefix);
	rpp->rp_prefix.sin6_family = AF_INET6;
	bit_copy((char *)RP_IN6(rpp), sizeof(*RP_IN6(rpp)) << 3,
		 (char *)&irr->irr_useprefix.sin6_addr,
		 sizeof(irr->irr_useprefix.sin6_addr) << 3,
		 0, irr->irr_u_uselen);
	
	if (irr->irr_u_uselen < ifpr->ifpr_plen)
		bit_copy((char *)RP_IN6(rpp), sizeof(*RP_IN6(rpp)) << 3,
			 (char *)IFPR_IN6(ifpr), sizeof(*IFPR_IN6(ifpr)) << 3,
			 irr->irr_u_uselen,
			 min(ifpr->ifpr_plen - irr->irr_u_uselen,
			     irr->irr_u_keeplen));
	lck_mtx_lock(prefix6_mutex);
	LIST_FOREACH(orap, &(ifpr2rp(ifpr)->rp_addrhead), ra_entry)
	{
		struct rp_addr *rap;
		int error = 0;
		struct in6_ifaddr *ia6;

		if ((error = create_ra_entry(&rap)) != 0)
			return error;
		rap->ra_ifid = orap->ra_ifid;
		ia6 = orap->ra_addr->ia_ifa;
		if (ia6 != NULL) {
			IFA_LOCK(&ia6->ia_ifa);
			rap->ra_flags.anycast =
			    ((ia6->ia6_flags & IN6_IFF_ANYCAST) != 0) ? 1 : 0;
			IFA_UNLOCK(&ia6->ia_ifa);
		} else {
			rap->ra_flags.anycast = 0;
		}
		LIST_INSERT_HEAD(&rpp->rp_addrhead, rap, ra_entry);
	}
	rpp->rp_vltime = irr->irr_vltime;
	rpp->rp_pltime = irr->irr_pltime;
	rpp->rp_raf_onlink = irr->irr_raf_mask_onlink ? irr->irr_raf_onlink :
		ifpr2rp(ifpr)->rp_raf_onlink;
	rpp->rp_raf_auto = irr->irr_raf_mask_auto ? irr->irr_raf_auto :
		ifpr2rp(ifpr)->rp_raf_auto;
	
	rpp->rp_rrf = irr->irr_rrf;
	rpp->rp_origin = irr->irr_origin;
	lck_mtx_unlock(prefix6_mutex);

	return 0;
}
#endif

static void
free_rp_entries(struct rr_prefix *rpp)
{
	

	lck_mtx_lock(prefix6_mutex);
	while (!LIST_EMPTY(&rpp->rp_addrhead))
	{
		struct rp_addr *rap;

		rap = LIST_FIRST(&rpp->rp_addrhead);
		LIST_REMOVE(rap, ra_entry);
		if (rap->ra_addr) {
			IFA_REMREF(&rap->ra_addr->ia_ifa);
			rap->ra_addr = NULL;
		}
		FREE(rap, M_RR_ADDR);
	}
	lck_mtx_unlock(prefix6_mutex);
}

#if 0
static int
add_useprefixes(struct socket *so, struct ifnet *ifp,
		struct in6_rrenumreq *irr)
{
	struct ifprefix *ifpr, *nextifpr;
	struct rr_prefix rp;
	int error = 0;

	
	ifnet_lock_exclusive(ifp);
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr; ifpr = nextifpr)
	{
		nextifpr = TAILQ_NEXT(ifpr, ifpr_list);
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
 			continue;
		if (ifpr2rp(ifpr)->rp_statef_addmark) {
			if ((error = init_newprefix(irr, ifpr, &rp)) != 0)
				break;
			error = add_each_prefix(so, &rp);
		}
	}
	ifnet_lock_done(ifp);
	
	free_rp_entries(&rp);

	return error;
}
#endif

static void
unprefer_prefix(struct rr_prefix *rpp)
{
	struct rp_addr *rap;
	struct timeval timenow;

	getmicrotime(&timenow);

	lck_mtx_lock(prefix6_mutex);
	for (rap = rpp->rp_addrhead.lh_first; rap != NULL;
	     rap = rap->ra_entry.le_next) {
		struct in6_ifaddr *ia6;

		if ((ia6 = rap->ra_addr) == NULL)
			continue;
		IFA_LOCK(&ia6->ia_ifa);
		ia6->ia6_lifetime.ia6t_preferred = timenow.tv_sec;
		ia6->ia6_lifetime.ia6t_pltime = 0;
		IFA_UNLOCK(&ia6->ia_ifa);
	}
	lck_mtx_unlock(prefix6_mutex);

}

int
delete_each_prefix(struct rr_prefix *rpp, u_char origin)
{
	int error = 0;

	if (rpp->rp_origin > origin)
		return(EPERM);

	lck_mtx_lock(prefix6_mutex);
	while (rpp->rp_addrhead.lh_first != NULL) {
		struct rp_addr *rap;
		struct in6_ifaddr *ia6;

		rap = LIST_FIRST(&rpp->rp_addrhead);
		if (rap == NULL) {
			break;
		}
		LIST_REMOVE(rap, ra_entry);
		if ((ia6 = rap->ra_addr) == NULL) {
			FREE(rap, M_RR_ADDR);
			continue;
		}
		rap->ra_addr = NULL;
		IFA_LOCK(&ia6->ia_ifa);
		ia6->ia6_ifpr = NULL;
		IFA_UNLOCK(&ia6->ia_ifa);

		in6_purgeaddr(&ia6->ia_ifa, 0);
		IFA_REMREF(&ia6->ia_ifa);
		FREE(rap, M_RR_ADDR);
	}
	rp_remove(rpp);
	lck_mtx_unlock(prefix6_mutex);

	return error;
}

#if 0
static void
delete_prefixes(struct ifnet *ifp, u_char origin)
{
	struct ifprefix *ifpr, *nextifpr;

	
	ifnet_lock_exclusive(ifp);
	for (ifpr = TAILQ_FIRST(&ifp->if_prefixhead); ifpr; ifpr = nextifpr)
	{
		nextifpr = TAILQ_NEXT(ifpr, ifpr_list);
		if (ifpr->ifpr_prefix->sa_family != AF_INET6 ||
		    ifpr->ifpr_type != IN6_PREFIX_RR)
 			continue;
		if (ifpr2rp(ifpr)->rp_statef_delmark)
			(void)delete_each_prefix(ifpr2rp(ifpr), origin);
	}
	ifnet_lock_done(ifp);
}
#endif

static int
link_stray_ia6s(struct rr_prefix *rpp)
{
	struct ifaddr *ifa;

	ifnet_lock_assert(rpp->rp_ifp, IFNET_LCK_ASSERT_OWNED);

	for (ifa = rpp->rp_ifp->if_addrlist.tqh_first; ifa;
	     ifa = ifa->ifa_list.tqe_next)
	{
		struct rp_addr *rap;
		struct rr_prefix *orpp;
		int error = 0;

		IFA_LOCK(ifa);
		if (ifa->ifa_addr->sa_family != AF_INET6) {
			IFA_UNLOCK(ifa);
			continue;
		}
		if (rpp->rp_plen > in6_matchlen(RP_IN6(rpp), IFA_IN6(ifa))) {
			IFA_UNLOCK(ifa);
			continue;
		}
		orpp = ifpr2rp(((struct in6_ifaddr *)ifa)->ia6_ifpr);
		if (orpp != NULL) {
			if (!in6_are_prefix_equal(RP_IN6(orpp), RP_IN6(rpp),
						  rpp->rp_plen))
				log(LOG_ERR, "in6_prefix.c: link_stray_ia6s:"
				    "addr %s/%d already linked to a prefix"
				    "and it matches also %s/%d\n",
				    ip6_sprintf(IFA_IN6(ifa)), orpp->rp_plen,
				    ip6_sprintf(RP_IN6(rpp)),
				    rpp->rp_plen);
			IFA_UNLOCK(ifa);
			continue;
		}
		IFA_UNLOCK(ifa);
		if ((error = assign_ra_entry(rpp,
					      (sizeof(rap->ra_ifid) << 3) -
					      rpp->rp_plen,
					      (struct in6_ifaddr *)ifa)) != 0)
			return error;
	}
	return 0;
}

#if 0

int
in6_prefix_ioctl(struct socket *so, u_long cmd, caddr_t data,
		 struct ifnet *ifp)
{
	struct rr_prefix *rpp, rp_tmp;
	struct rp_addr *rap;
	struct in6_prefixreq *ipr = (struct in6_prefixreq *)data;
	struct in6_rrenumreq *irr = (struct in6_rrenumreq *)data;
	struct ifaddr *ifa;
	int error = 0;

	

	if (ipr->ipr_origin <= PR_ORIG_RA)
		ipr->ipr_origin = PR_ORIG_STATIC;

	switch (cmd) {
	case SIOCSGIFPREFIX_IN6:
		delmark_global_prefixes(ifp, irr);
		
	case SIOCAIFPREFIX_IN6:
	case SIOCCIFPREFIX_IN6:
		
		if (irr->irr_pltime > irr->irr_vltime) {
			log(LOG_NOTICE,
			    "in6_prefix_ioctl: preferred lifetime"
			    "(%ld) is greater than valid lifetime(%ld)\n",
			    (u_int32_t)irr->irr_pltime, (u_int32_t)irr->irr_vltime);
			error = EINVAL;
			break;
		}
		if (mark_matched_prefixes(cmd, ifp, irr)) {
			if (irr->irr_u_uselen != 0)
				if ((error = add_useprefixes(so, ifp, irr))
				    != 0)
					goto failed;
			if (cmd != SIOCAIFPREFIX_IN6)
				delete_prefixes(ifp, irr->irr_origin);
		} else
			return (EADDRNOTAVAIL);
	failed:
		unmark_prefixes(ifp);
		break;
	case SIOCGIFPREFIX_IN6:
		rpp = search_matched_prefix(ifp, ipr);
		if (rpp == NULL || ifp != rpp->rp_ifp)
			return (EADDRNOTAVAIL);

		ipr->ipr_origin = rpp->rp_origin;
		ipr->ipr_plen = rpp->rp_plen;
		ipr->ipr_vltime = rpp->rp_vltime;
		ipr->ipr_pltime = rpp->rp_pltime;
		ipr->ipr_flags = rpp->rp_flags;
		ipr->ipr_prefix = rpp->rp_prefix;

		break;
	case SIOCSIFPREFIX_IN6:
		
		if (ipr->ipr_pltime > ipr->ipr_vltime) {
			log(LOG_NOTICE,
			    "in6_prefix_ioctl: preferred lifetime"
			    "(%ld) is greater than valid lifetime(%ld)\n",
			    (u_int32_t)ipr->ipr_pltime, (u_int32_t)ipr->ipr_vltime);
			error = EINVAL;
			break;
		}

		
		bzero((caddr_t)&rp_tmp, sizeof(rp_tmp));
		rp_tmp.rp_ifp = ifp;
		rp_tmp.rp_plen = ipr->ipr_plen;
		rp_tmp.rp_prefix = ipr->ipr_prefix;
		rp_tmp.rp_vltime = ipr->ipr_vltime;
		rp_tmp.rp_pltime = ipr->ipr_pltime;
		rp_tmp.rp_flags = ipr->ipr_flags;
		rp_tmp.rp_origin = ipr->ipr_origin;

		
		ifnet_lock_shared(ifp);
		if ((error = link_stray_ia6s(&rp_tmp)) != 0) {
			ifnet_lock_done(ifp);
			free_rp_entries(&rp_tmp);
			break;
		}
		for (ifa = ifp->if_addrlist.tqh_first;
		     ifa;
		     ifa = ifa->ifa_list.tqe_next)
		{
			IFA_LOCK(ifa);
			if (ifa->ifa_addr->sa_family != AF_INET6) {
				IFA_UNLOCK(ifa);
				continue;
			}
			if (IN6_IS_ADDR_LINKLOCAL(IFA_IN6(ifa)) == 0) {
				IFA_UNLOCK(ifa);
				continue;
			}
			if ((error = create_ra_entry(&rap)) != 0) {
				IFA_UNLOCK(ifa);
				ifnet_lock_done(ifp);
				free_rp_entries(&rp_tmp);
				goto bad;
			}
			
			bit_copy((caddr_t)&rap->ra_ifid,
				 sizeof(rap->ra_ifid) << 3,
				 (caddr_t)IFA_IN6(ifa),
				 sizeof(*IFA_IN6(ifa)) << 3,
				 rp_tmp.rp_plen,
				 (sizeof(rap->ra_ifid) << 3) - rp_tmp.rp_plen);
			IFA_UNLOCK(ifa);
			
			lck_mtx_lock(prefix6_mutex);
			LIST_INSERT_HEAD(&rp_tmp.rp_addrhead, rap, ra_entry);
			lck_mtx_unlock(prefix6_mutex);
		}
		ifnet_lock_done(ifp);

		error = add_each_prefix(so, &rp_tmp);

		
		free_rp_entries(&rp_tmp);

		break;
	case SIOCDIFPREFIX_IN6:
		rpp = search_matched_prefix(ifp, ipr);
		if (rpp == NULL || ifp != rpp->rp_ifp)
			return (EADDRNOTAVAIL);

		ifnet_lock_exclusive(ifp);
		error = delete_each_prefix(rpp, ipr->ipr_origin);
		ifnet_lock_done(ifp);
		break;
	}
 bad:
	return error;
}
#endif

