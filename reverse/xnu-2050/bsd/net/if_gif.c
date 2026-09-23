

#include <sys/param.h>
#include <sys/systm.h>
#include <sys/kernel.h>
#include <sys/malloc.h>
#include <sys/mbuf.h>
#include <sys/socket.h>
#include <sys/sockio.h>
#include <sys/errno.h>
#include <sys/time.h>
#include <sys/syslog.h>
#include <sys/protosw.h>
#include <kern/cpu_number.h>

#include <net/if.h>
#include <net/if_types.h>
#include <net/route.h>
#include <net/bpf.h>
#include <net/kpi_protocol.h>
#include <net/kpi_interface.h>

#include <netinet/in.h>
#include <netinet/in_systm.h>
#include <netinet/ip.h>
#if	INET
#include <netinet/in_var.h>
#include <netinet/in_gif.h>
#include <netinet/ip_var.h>
#endif	

#if INET6
#include <netinet6/in6_var.h>
#include <netinet/ip6.h>
#include <netinet6/ip6_var.h>
#include <netinet6/in6_gif.h>
#include <netinet6/ip6protosw.h>
#endif 

#include <netinet/ip_encap.h>
#include <net/dlil.h>
#include <net/if_gif.h>

#include <net/net_osdep.h>

#if CONFIG_MACF_NET
#include <security/mac_framework.h>
#endif

#define GIFNAME		"gif"
#define GIFDEV		"if_gif"
#define GIF_MAXUNIT	0x7fff	

#ifndef __APPLE__
static MALLOC_DEFINE(M_GIF, "gif", "Generic Tunnel Interface");
#endif

TAILQ_HEAD(gifhead, gif_softc) gifs = TAILQ_HEAD_INITIALIZER(gifs);

#ifdef __APPLE__
void gifattach(void);
static int gif_encapcheck(const struct mbuf*, int, int, void*);
static errno_t gif_output(ifnet_t ifp, mbuf_t m);
static errno_t gif_input(ifnet_t ifp, protocol_family_t protocol_family,
						 mbuf_t m, char *frame_header);
static errno_t gif_ioctl(ifnet_t ifp, u_long cmd, void *data);

int ngif = 0;		
#endif

#if INET
struct protosw in_gif_protosw =
{ SOCK_RAW,	0,	0,	PR_ATOMIC|PR_ADDR,
  in_gif_input,	0,	0,		0,
  0,
  0,		0,	0,	0,	
  0,
  &rip_usrreqs,
  0,		rip_unlock,	0, {0, 0}, 0, {0}
};
#endif
#if INET6
struct ip6protosw in6_gif_protosw =
{ SOCK_RAW,	0,	0,	PR_ATOMIC|PR_ADDR,
  in6_gif_input, 0,		0,		0,
  0,
  0,		0,		0,		0,
  0,  
  &rip6_usrreqs,
  0,		rip_unlock,		0, {0, 0}, 0, {0}

};
#endif

static if_clone_t gif_cloner = NULL;
static int gif_clone_create(struct if_clone *, uint32_t, void *);
static int gif_clone_destroy(struct ifnet *);
static void gif_delete_tunnel(struct gif_softc *);

#ifdef __APPLE__

static int gif_demux(
    ifnet_t					ifp,
    __unused mbuf_t			m,
    __unused char			*frame_header,
    protocol_family_t		*protocol_family)
{
	
	*protocol_family = ((struct gif_softc*)ifnet_softc(ifp))->gif_proto;
	
	return 0;
}

static errno_t
gif_add_proto(
	ifnet_t									ifp,
	protocol_family_t						protocol_family,
	__unused const struct ifnet_demux_desc	*demux_array,
	__unused u_int32_t						demux_count)
{
	
	struct gif_softc* gif = ifnet_softc(ifp);

	if (gif->gif_proto != 0)
		printf("gif_add_proto: request add_proto for gif%d\n", ifnet_unit(ifp));

	gif->gif_proto = protocol_family;

	return 0;
}

static errno_t
gif_del_proto(
	ifnet_t				ifp,
	protocol_family_t	protocol_family)
{
	if (((struct gif_softc*)ifnet_softc(ifp))->gif_proto == protocol_family)
		((struct gif_softc*)ifnet_softc(ifp))->gif_proto = 0;
	
	return 0;
}

static errno_t
gif_attach_proto_family(
	ifnet_t				ifp,
	protocol_family_t	protocol_family)
{
    struct ifnet_attach_proto_param	reg;
    errno_t							stat;

	bzero(&reg, sizeof(reg));
    reg.input            = gif_input;

    stat = ifnet_attach_protocol(ifp, protocol_family, &reg);
    if (stat && stat != EEXIST) {
        printf("gif_attach_proto_family can't attach interface fam=%d\n",
        	   protocol_family);
    }

    return stat;
}

#endif

__private_extern__ void
gifattach(void)
{
	errno_t result;
	struct ifnet_clone_params ifnet_clone_params;
	struct if_clone *ifc = NULL; 

	
	TAILQ_INIT(&gifs);

	
	result = proto_register_plumber(PF_INET, APPLE_IF_FAM_GIF,
									gif_attach_proto_family, NULL);
	if (result != 0)
		printf("proto_register_plumber failed for AF_INET error=%d\n", result);
	
	result = proto_register_plumber(PF_INET6, APPLE_IF_FAM_GIF,
									gif_attach_proto_family, NULL);
	if (result != 0)
		printf("proto_register_plumber failed for AF_INET6 error=%d\n", result);

	ifnet_clone_params.ifc_name = "gif";
	ifnet_clone_params.ifc_create = gif_clone_create;
	ifnet_clone_params.ifc_destroy = gif_clone_destroy;

	result = ifnet_clone_attach(&ifnet_clone_params, &gif_cloner);
	if (result != 0)
		printf("gifattach: ifnet_clone_attach failed %d\n", result);

	
	ifc = if_clone_lookup("gif", NULL);
	gif_clone_create(ifc, 0, NULL);
}

static errno_t
gif_set_bpf_tap(
	ifnet_t			ifp,
	bpf_tap_mode	mode,
	bpf_packet_func	callback)
{
	struct gif_softc	*sc = ifnet_softc(ifp);
	
	sc->tap_mode = mode;
	sc->tap_callback = callback;
	
	return 0;
}

static int
gif_clone_create(struct if_clone *ifc, uint32_t unit, __unused void *params)
{
	struct gif_softc	*sc = NULL;
	struct ifnet_init_params gif_init;
	errno_t result = 0;

	
	if (ngif >= GIF_MAXUNIT)
		return (ENXIO);

	sc = _MALLOC(sizeof(struct gif_softc), M_DEVBUF, M_WAITOK);
	if (sc == NULL) {
		log(LOG_ERR, "gif_clone_create: failed to allocate gif%d\n", unit);
		return ENOBUFS;
	}
	bzero(sc, sizeof(struct gif_softc));

	
	snprintf(sc->gif_ifname, sizeof(sc->gif_ifname), "%s%d",
			ifc->ifc_name, unit);

	bzero(&gif_init, sizeof(gif_init));
	gif_init.uniqueid = sc->gif_ifname;
	gif_init.uniqueid_len = strlen(sc->gif_ifname);
	gif_init.name = GIFNAME;
	gif_init.unit = unit;
	gif_init.type = IFT_GIF;
	gif_init.family = IFNET_FAMILY_GIF;
	gif_init.output = gif_output;
	gif_init.demux = gif_demux;
	gif_init.add_proto = gif_add_proto;
	gif_init.del_proto = gif_del_proto;
	gif_init.softc = sc;
	gif_init.ioctl = gif_ioctl;
	gif_init.set_bpf_tap = gif_set_bpf_tap;

	result = ifnet_allocate(&gif_init, &sc->gif_if);
	if (result != 0) {
		printf("gif_clone_create, ifnet_allocate failed - %d\n", result);
		_FREE(sc, M_DEVBUF);
		return ENOBUFS;
	}

	sc->encap_cookie4 = sc->encap_cookie6 = NULL;
#if INET
	sc->encap_cookie4 = encap_attach_func(AF_INET, -1,
			gif_encapcheck, &in_gif_protosw, sc);
	if (sc->encap_cookie4 == NULL) {
		printf("%s: unable to attach encap4\n", if_name(sc->gif_if));
		ifnet_release(sc->gif_if);
		FREE(sc, M_DEVBUF);
		return ENOBUFS;
	}
#endif
#if INET6
	sc->encap_cookie6 = encap_attach_func(AF_INET6, -1,
	    gif_encapcheck, (struct protosw*)&in6_gif_protosw, sc);
	if (sc->encap_cookie6 == NULL) {
		if (sc->encap_cookie4) {
			encap_detach(sc->encap_cookie4);
			sc->encap_cookie4 = NULL;
		}
		printf("%s: unable to attach encap6\n", if_name(sc->gif_if));
		ifnet_release(sc->gif_if);
		FREE(sc, M_DEVBUF);
		return ENOBUFS;
	}
#endif
	sc->gif_called = 0;
	ifnet_set_mtu(sc->gif_if, GIF_MTU);
	ifnet_set_flags(sc->gif_if, IFF_POINTOPOINT | IFF_MULTICAST, 0xffff);
#if 0
	
	sc->gif_if.if_flags  |= IFF_LINK2;
#endif
	result = ifnet_attach(sc->gif_if, NULL);
	if (result != 0) {
		printf("gif_clone_create - ifnet_attach failed - %d\n", result);
		ifnet_release(sc->gif_if);
		if (sc->encap_cookie4) {
			encap_detach(sc->encap_cookie4);
			sc->encap_cookie4 = NULL;
		}
		if (sc->encap_cookie6) {
			encap_detach(sc->encap_cookie6);
			sc->encap_cookie6 = NULL;
		}
		FREE(sc, M_DEVBUF);
		return result;
	}
#if CONFIG_MACF_NET
	mac_ifnet_label_init(&sc->gif_if);
#endif
	bpfattach(sc->gif_if, DLT_NULL, sizeof(u_int));
	TAILQ_INSERT_TAIL(&gifs, sc, gif_link);
	ngif++;
	return 0;
}

static int
gif_clone_destroy(struct ifnet *ifp)
{
#if defined(INET) || defined(INET6)
	int err = 0;
#endif
	struct gif_softc *sc = ifp->if_softc;

	TAILQ_REMOVE(&gifs, sc, gif_link);

	gif_delete_tunnel(sc);
#ifdef INET6
	if (sc->encap_cookie6 != NULL) {
		err = encap_detach(sc->encap_cookie6);
		KASSERT(err == 0, ("gif_clone_destroy: Unexpected error detaching encap_cookie6"));
	}
#endif
#ifdef INET
	if (sc->encap_cookie4 != NULL) {
		err = encap_detach(sc->encap_cookie4);
		KASSERT(err == 0, ("gif_clone_destroy: Unexpected error detaching encap_cookie4"));
	}
#endif
	err = ifnet_set_flags(ifp, 0, IFF_UP);
	if (err != 0) {
		printf("gif_clone_destroy: ifnet_set_flags failed %d\n", err);
	}

	err = ifnet_detach(ifp);
	if (err != 0)
		panic("gif_clone_destroy: ifnet_detach(%p) failed %d\n", ifp, err);
	FREE(sc, M_DEVBUF);
	ngif--;
	return 0;
}

static int
gif_encapcheck(
	const struct mbuf *m,
	int off,
	int proto,
	void *arg)
{
	struct ip ip;
	struct gif_softc *sc;

	sc = (struct gif_softc *)arg;
	if (sc == NULL)
		return 0;

	if ((ifnet_flags(sc->gif_if) & IFF_UP) == 0)
		return 0;

	
	if (!sc->gif_psrc || !sc->gif_pdst)
		return 0;

	switch (proto) {
#if INET
	case IPPROTO_IPV4:
		break;
#endif
#if INET6
	case IPPROTO_IPV6:
		break;
#endif
	default:
		return 0;
	}

	mbuf_copydata((struct mbuf *)(size_t)m, 0, sizeof(ip), &ip);

	switch (ip.ip_v) {
#if INET
	case 4:
		if (sc->gif_psrc->sa_family != AF_INET ||
		    sc->gif_pdst->sa_family != AF_INET)
			return 0;
		return gif_encapcheck4(m, off, proto, arg);
#endif
#if INET6
	case 6:
		if (sc->gif_psrc->sa_family != AF_INET6 ||
		    sc->gif_pdst->sa_family != AF_INET6)
			return 0;
		return gif_encapcheck6(m, off, proto, arg);
#endif
	default:
		return 0;
	}
}

static errno_t
gif_output(
	ifnet_t		ifp,
	mbuf_t		m)
{
	struct gif_softc *sc = ifnet_softc(ifp);
	int error = 0;
	
	

	
	m->m_flags &= ~(M_BCAST|M_MCAST);
	if (!(ifnet_flags(ifp) & IFF_UP) ||
	    sc->gif_psrc == NULL || sc->gif_pdst == NULL) {
		ifnet_touch_lastchange(ifp);
		m_freem(m);	
		error = ENETDOWN;
		goto end;
	}

	bpf_tap_out(ifp, 0, m, &sc->gif_proto, sizeof(sc->gif_proto));
	
	

	

	
	switch (sc->gif_psrc->sa_family) {
#if INET
	case AF_INET:
		error = in_gif_output(ifp, sc->gif_proto, m, NULL);
		break;
#endif
#if INET6
	case AF_INET6:
		error = in6_gif_output(ifp, sc->gif_proto, m, NULL);
		break;
#endif
	default:
		error = ENETDOWN;
		goto end;
	}

  end:
	if (error) {
		
		ifnet_stat_increment_out(ifp, 0, 0, 1);
	}
	else {
		ifnet_stat_increment_out(ifp, 1, m->m_pkthdr.len, 0);
	}
	if (error == 0) 
		error = EJUSTRETURN; 
	return error;
}

static errno_t
gif_input(
	ifnet_t				ifp,
	protocol_family_t	protocol_family,
	mbuf_t				m,
	__unused char		*frame_header)
{
	struct gif_softc *sc = ifnet_softc(ifp);
	
	bpf_tap_in(ifp, 0, m, &sc->gif_proto, sizeof(sc->gif_proto));

	

	if (proto_input(protocol_family, m) != 0) {
		ifnet_stat_increment_in(ifp, 0, 0, 1);
		m_freem(m);
	} else
		ifnet_stat_increment_in(ifp, 1, m->m_pkthdr.len, 0);

	return (0);
}

static errno_t
gif_ioctl(
	ifnet_t			ifp,
	u_long			cmd,
	void			*data)
{
	struct gif_softc *sc  = ifnet_softc(ifp);
	struct ifreq     *ifr = (struct ifreq*)data;
	int error = 0, size;
	struct sockaddr *dst = NULL, *src = NULL;
	struct sockaddr *sa;
	struct ifnet *ifp2;
	struct gif_softc *sc2;

	switch (cmd) {
	case SIOCSIFADDR:
		break;

	case SIOCSIFDSTADDR:
		break;

	case SIOCADDMULTI:
	case SIOCDELMULTI:
		break;

#ifdef	SIOCSIFMTU 
	case SIOCGIFMTU:
		break;

	case SIOCSIFMTU:
		{
			u_int32_t mtu;
			mtu = ifr->ifr_mtu;
			if (mtu < GIF_MTU_MIN || mtu > GIF_MTU_MAX) {
				return (EINVAL);
			}
			ifnet_set_mtu(ifp, mtu);
		}
		break;
#endif 

	case SIOCSIFPHYADDR:
#if INET6
	case SIOCSIFPHYADDR_IN6_32:
	case SIOCSIFPHYADDR_IN6_64:
#endif 
	case SIOCSLIFPHYADDR:
		switch (cmd) {
#if INET
		case SIOCSIFPHYADDR:
			src = (struct sockaddr *)
				&(((struct in_aliasreq *)data)->ifra_addr);
			dst = (struct sockaddr *)
				&(((struct in_aliasreq *)data)->ifra_dstaddr);
			break;
#endif
#if INET6
		case SIOCSIFPHYADDR_IN6_32: {
			struct in6_aliasreq_32 *ifra_32 =
			    (struct in6_aliasreq_32 *)data;

			src = (struct sockaddr *)&ifra_32->ifra_addr;
			dst = (struct sockaddr *)&ifra_32->ifra_dstaddr;
			break;
		}

		case SIOCSIFPHYADDR_IN6_64: {
			struct in6_aliasreq_64 *ifra_64 =
			    (struct in6_aliasreq_64 *)data;

			src = (struct sockaddr *)&ifra_64->ifra_addr;
			dst = (struct sockaddr *)&ifra_64->ifra_dstaddr;
			break;
		}
#endif
		case SIOCSLIFPHYADDR:
			src = (struct sockaddr *)
				&(((struct if_laddrreq *)data)->addr);
			dst = (struct sockaddr *)
				&(((struct if_laddrreq *)data)->dstaddr);
		}

		
		if (src->sa_family != dst->sa_family)
			return EINVAL;

		
		switch (src->sa_family) {
#if INET
		case AF_INET:
			if (src->sa_len != sizeof(struct sockaddr_in))
				return EINVAL;
			break;
#endif
#if INET6
		case AF_INET6:
			if (src->sa_len != sizeof(struct sockaddr_in6))
				return EINVAL;
			break;
#endif
		default:
			return EAFNOSUPPORT;
		}
		switch (dst->sa_family) {
#if INET
		case AF_INET:
			if (dst->sa_len != sizeof(struct sockaddr_in))
				return EINVAL;
			break;
#endif
#if INET6
		case AF_INET6:
			if (dst->sa_len != sizeof(struct sockaddr_in6))
				return EINVAL;
			break;
#endif
		default:
			return EAFNOSUPPORT;
		}

		
		switch (cmd) {
		case SIOCSIFPHYADDR:
			if (src->sa_family == AF_INET)
				break;
			return EAFNOSUPPORT;
#if INET6
		case SIOCSIFPHYADDR_IN6_32:
		case SIOCSIFPHYADDR_IN6_64:
			if (src->sa_family == AF_INET6)
				break;
			return EAFNOSUPPORT;
#endif 
		case SIOCSLIFPHYADDR:
			
			break;
		}

		ifnet_head_lock_shared();
		TAILQ_FOREACH(ifp2, &ifnet_head, if_link) {
			if (strcmp(ifnet_name(ifp2), GIFNAME) != 0)
				continue;
			sc2 = ifnet_softc(ifp2);
			if (sc2 == sc)
				continue;
			if (!sc2->gif_pdst || !sc2->gif_psrc)
				continue;
			if (sc2->gif_pdst->sa_family != dst->sa_family ||
			    sc2->gif_pdst->sa_len != dst->sa_len ||
			    sc2->gif_psrc->sa_family != src->sa_family ||
			    sc2->gif_psrc->sa_len != src->sa_len)
				continue;
#ifndef XBONEHACK
			
			if (bcmp(sc2->gif_pdst, dst, dst->sa_len) == 0 &&
			    bcmp(sc2->gif_psrc, src, src->sa_len) == 0) {
				error = EADDRNOTAVAIL;
				ifnet_head_done();
				goto bad;
			}
#endif

			
#define multidest(x) \
	(((struct sockaddr_in *)(void *)(x))->sin_addr.s_addr == INADDR_ANY)
#if INET6
#define multidest6(x) \
	(IN6_IS_ADDR_UNSPECIFIED(&((struct sockaddr_in6 *)(void *)(x))->sin6_addr))
#endif
			if (dst->sa_family == AF_INET &&
			    multidest(dst) && multidest(sc2->gif_pdst)) {
				error = EADDRNOTAVAIL;
				ifnet_head_done();
				goto bad;
			}
#if INET6
			if (dst->sa_family == AF_INET6 &&
			    multidest6(dst) && multidest6(sc2->gif_pdst)) {
				error = EADDRNOTAVAIL;
				ifnet_head_done();
				goto bad;
			}
#endif
		}
		ifnet_head_done();

		if (sc->gif_psrc)
			FREE((caddr_t)sc->gif_psrc, M_IFADDR);
		sa = (struct sockaddr *)_MALLOC(src->sa_len, M_IFADDR, M_WAITOK);
		if (sa == NULL)
			return ENOBUFS;
		bcopy((caddr_t)src, (caddr_t)sa, src->sa_len);
		sc->gif_psrc = sa;

		if (sc->gif_pdst)
			FREE((caddr_t)sc->gif_pdst, M_IFADDR);
		sa = (struct sockaddr *)_MALLOC(dst->sa_len, M_IFADDR, M_WAITOK);
		if (sa == NULL)
			return ENOBUFS;	
		bcopy((caddr_t)dst, (caddr_t)sa, dst->sa_len);
		sc->gif_pdst = sa;

		ifnet_set_flags(ifp, IFF_RUNNING | IFF_UP, IFF_RUNNING | IFF_UP);
		
		error = 0;
		break;

#ifdef SIOCDIFPHYADDR
	case SIOCDIFPHYADDR:
		if (sc->gif_psrc) {
			FREE((caddr_t)sc->gif_psrc, M_IFADDR);
			sc->gif_psrc = NULL;
		}
		if (sc->gif_pdst) {
			FREE((caddr_t)sc->gif_pdst, M_IFADDR);
			sc->gif_pdst = NULL;
		}
		
		break;
#endif
			
	case SIOCGIFPSRCADDR:
#if INET6
	case SIOCGIFPSRCADDR_IN6:
#endif 
		if (sc->gif_psrc == NULL) {
			error = EADDRNOTAVAIL;
			goto bad;
		}
		src = sc->gif_psrc;
		switch (cmd) {
#if INET
		case SIOCGIFPSRCADDR:
			dst = &ifr->ifr_addr;
			size = sizeof(ifr->ifr_addr);
			break;
#endif 
#if INET6
		case SIOCGIFPSRCADDR_IN6:
			dst = (struct sockaddr *)
				&(((struct in6_ifreq *)data)->ifr_addr);
			size = sizeof(((struct in6_ifreq *)data)->ifr_addr);
			break;
#endif 
		default:
			error = EADDRNOTAVAIL;
			goto bad;
		}
		if (src->sa_len > size)
			return EINVAL;
		bcopy((caddr_t)src, (caddr_t)dst, src->sa_len);
		break;
			
	case SIOCGIFPDSTADDR:
#if INET6
	case SIOCGIFPDSTADDR_IN6:
#endif 
		if (sc->gif_pdst == NULL) {
			error = EADDRNOTAVAIL;
			goto bad;
		}
		src = sc->gif_pdst;
		switch (cmd) {
#if INET
		case SIOCGIFPDSTADDR:
			dst = &ifr->ifr_addr;
			size = sizeof(ifr->ifr_addr);
			break;
#endif 
#if INET6
		case SIOCGIFPDSTADDR_IN6:
			dst = (struct sockaddr *)
				&(((struct in6_ifreq *)data)->ifr_addr);
			size = sizeof(((struct in6_ifreq *)data)->ifr_addr);
			break;
#endif 
		default:
			error = EADDRNOTAVAIL;
			goto bad;
		}
		if (src->sa_len > size)
			return EINVAL;
		bcopy((caddr_t)src, (caddr_t)dst, src->sa_len);
		break;

	case SIOCGLIFPHYADDR:
		if (sc->gif_psrc == NULL || sc->gif_pdst == NULL) {
			error = EADDRNOTAVAIL;
			goto bad;
		}

		
		src = sc->gif_psrc;
		dst = (struct sockaddr *)
			&(((struct if_laddrreq *)data)->addr);
		size = sizeof(((struct if_laddrreq *)data)->addr);
		if (src->sa_len > size)
			return EINVAL;
		bcopy((caddr_t)src, (caddr_t)dst, src->sa_len);

		
		src = sc->gif_pdst;
		dst = (struct sockaddr *)
			&(((struct if_laddrreq *)data)->dstaddr);
		size = sizeof(((struct if_laddrreq *)data)->dstaddr);
		if (src->sa_len > size)
			return EINVAL;
		bcopy((caddr_t)src, (caddr_t)dst, src->sa_len);
		break;

	case SIOCSIFFLAGS:
		
		break;

	default:
		error = EOPNOTSUPP;
		break;
	}
 bad:
	return error;
}

void
gif_delete_tunnel(sc)
	struct gif_softc *sc;
{
	

	if (sc->gif_psrc) {
		FREE((caddr_t)sc->gif_psrc, M_IFADDR);
		sc->gif_psrc = NULL;
	}
	if (sc->gif_pdst) {
		FREE((caddr_t)sc->gif_pdst, M_IFADDR);
		sc->gif_pdst = NULL;
	}
	
}
