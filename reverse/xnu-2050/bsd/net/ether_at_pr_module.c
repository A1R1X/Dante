

#include <sys/param.h>
#include <sys/systm.h>
#include <sys/kernel.h>
#include <sys/malloc.h>
#include <sys/mbuf.h>
#include <sys/socket.h>
#include <sys/sockio.h>
#include <sys/sysctl.h>

#include <net/if.h>
#include <net/route.h>
#include <net/if_llc.h>
#include <net/if_dl.h>
#include <net/if_types.h>
#include <netinet/if_ether.h>
#include <net/kpi_interface.h>
#include <net/kpi_protocol.h>

#include <sys/socketvar.h>

#include <net/dlil.h>
#include <netat/at_pat.h>
#if NETAT
extern struct ifqueue atalkintrq;
#endif

#if NVLAN > 0
#include <net/if_vlan_var.h>
#endif 

#include <net/ether_if_module.h>

static errno_t
ether_at_input(
	__unused ifnet_t			ifp,
	__unused protocol_family_t	protocol_family,
	mbuf_t				m,
	__unused char			*frame_header)
{
	errno_t error;
	

	m->m_data -= sizeof(struct ether_header);
	m->m_len += sizeof(struct ether_header);
	m->m_pkthdr.len += sizeof(struct ether_header);

	error = proto_input(PF_APPLETALK, m);
	
	if (error)
		m_freem(m);

	return error;
}

static errno_t
ether_at_pre_output(
	ifnet_t						ifp,
	__unused protocol_family_t	protocol_family,
	mbuf_t						*m0,
	const struct sockaddr		*dst_netaddr,
	__unused void				*route,
	char						*type,
	char						*edst)
{
    struct mbuf *m = *m0;
    const struct ether_header *eh;
    int hlen;	

	if ((ifp->if_flags & (IFF_UP|IFF_RUNNING)) != (IFF_UP|IFF_RUNNING)) 
		return ENETDOWN;

	hlen = ETHER_HDR_LEN;

	

	m->m_flags |= M_LOOP;

	switch (dst_netaddr->sa_family) {
		case AF_UNSPEC:
			m->m_flags &= ~M_LOOP;
			eh = (const struct ether_header *)dst_netaddr->sa_data;
			(void)memcpy(edst, eh->ether_dhost, 6);
			*(u_short *)type = eh->ether_type;
			break;
	
		case AF_APPLETALK:
			eh = (const struct ether_header *)dst_netaddr->sa_data;
			(void)memcpy(edst, eh->ether_dhost, 6);
			*(u_short *)type = htons(m->m_pkthdr.len);
			break;
		
		default:
			printf("%s%d: can't handle af%d\n", ifp->if_name, ifp->if_unit,
				   dst_netaddr->sa_family);
			return EAFNOSUPPORT;
	}
	
	return (0);
}

static errno_t
ether_at_prmod_ioctl(
    ifnet_t						ifp,
    __unused protocol_family_t	protocol_family,
    u_int32_t					command,
    void						*data)
{
    int error = 0;

    switch (command) {

    case SIOCSIFADDR:		
	

	 if ((ifp->if_flags & IFF_RUNNING) == 0) {
	      ifnet_set_flags(ifp, IFF_UP, IFF_UP);
	      ifnet_ioctl(ifp, 0, SIOCSIFFLAGS, NULL);
	 }

	break;

    case SIOCGIFADDR: {		
	struct ifreq *ifr = data;

	ifnet_lladdr_copy_bytes(ifp, ifr->ifr_addr.sa_data, ETHER_ADDR_LEN);
	break;
    }

    default:
	error = EOPNOTSUPP;
	break;
    }
    return (error);
}

__private_extern__ errno_t
ether_attach_at(
	ifnet_t	ifp,
	__unused protocol_family_t proto_family)
{
	struct ifnet_attach_proto_param proto;
	struct ifnet_demux_desc demux[2];
    u_int8_t	atalk_snap[5] = {0x08, 0x00, 0x07, 0x80, 0x9b};
    u_int8_t	aarp_snap[5] = {0x00, 0x00, 0x00, 0x80, 0xf3};
	int 		error;

	bzero(demux, sizeof(demux));
	demux[0].type = DLIL_DESC_SNAP;
	demux[0].data = atalk_snap;
	demux[0].datalen = sizeof(atalk_snap);
	demux[1].type = DLIL_DESC_SNAP;
	demux[1].data = aarp_snap;
	demux[1].datalen = sizeof(aarp_snap);

	bzero(&proto, sizeof(proto));
	proto.demux_list	= demux;
	proto.demux_count	= sizeof(demux) / sizeof(demux[0]);
	proto.input			= ether_at_input;
	proto.pre_output	= ether_at_pre_output;
	proto.ioctl			= ether_at_prmod_ioctl;
	
	error = ifnet_attach_protocol(ifp, PF_APPLETALK, &proto);
	if (error && error != EEXIST) {
		printf("WARNING: ether_attach_at failed to attach"
		       " AppleTalk to %s%d\n", ifp->if_name, ifp->if_unit);
	}
	return (error);
}

__private_extern__ void
ether_detach_at(
	ifnet_t ifp,
	__unused protocol_family_t proto_family)
{
	(void)ifnet_detach_protocol(ifp, PF_APPLETALK);
}
