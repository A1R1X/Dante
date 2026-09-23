

#ifndef _NET_IF_H_
#define	_NET_IF_H_

#include <sys/cdefs.h>

#define	IF_NAMESIZE	16

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#include <sys/appleapiopts.h>
#ifdef __APPLE__

#define KEV_DL_SUBCLASS 2

#define KEV_DL_SIFFLAGS				1
#define KEV_DL_SIFMETRICS			2
#define KEV_DL_SIFMTU				3
#define KEV_DL_SIFPHYS				4
#define KEV_DL_SIFMEDIA				5
#define KEV_DL_SIFGENERIC			6
#define KEV_DL_ADDMULTI				7
#define KEV_DL_DELMULTI				8
#define KEV_DL_IF_ATTACHED			9
#define KEV_DL_IF_DETACHING			10
#define KEV_DL_IF_DETACHED			11
#define KEV_DL_LINK_OFF				12
#define KEV_DL_LINK_ON				13
#define KEV_DL_PROTO_ATTACHED			14
#define KEV_DL_PROTO_DETACHED			15
#define KEV_DL_LINK_ADDRESS_CHANGED		16
#define KEV_DL_WAKEFLAGS_CHANGED		17
#define KEV_DL_IF_IDLE_ROUTE_REFCNT		18
#define KEV_DL_IFCAP_CHANGED			19
#define KEV_DL_LINK_QUALITY_METRIC_CHANGED	20
#define KEV_DL_NODE_PRESENCE			21
#define KEV_DL_NODE_ABSENCE			22
#define KEV_DL_MASTER_ELECTED			23

#include <net/if_var.h>
#include <sys/types.h>

#ifdef PRIVATE
#include <net/if_dl.h>
#include <netinet/in.h>
#endif
#endif

#ifdef KERNEL_PRIVATE
#define         IF_MAXUNIT      0x7fff  

struct if_clonereq {
	int	ifcr_total;		
	int	ifcr_count;		
	char	*ifcr_buffer;		
};

struct if_clonereq64 {
	int	ifcr_total;		
	int	ifcr_count;		
	user64_addr_t ifcru_buffer	__attribute__((aligned(8)));
};

struct if_clonereq32 {
	int	ifcr_total;		
	int	ifcr_count;		
	user32_addr_t ifcru_buffer;
};
#endif 

#define	IFF_UP		0x1		
#define	IFF_BROADCAST	0x2		
#define	IFF_DEBUG	0x4		
#define	IFF_LOOPBACK	0x8		
#define	IFF_POINTOPOINT	0x10		
#define IFF_NOTRAILERS 0x20		
#define	IFF_RUNNING	0x40		
#define	IFF_NOARP	0x80		
#define	IFF_PROMISC	0x100		
#define	IFF_ALLMULTI	0x200		
#define	IFF_OACTIVE	0x400		
#define	IFF_SIMPLEX	0x800		
#define	IFF_LINK0	0x1000		
#define	IFF_LINK1	0x2000		
#define	IFF_LINK2	0x4000		
#define	IFF_ALTPHYS	IFF_LINK2	
#define	IFF_MULTICAST	0x8000		

#ifdef PRIVATE

#define IFEF_AUTOCONFIGURING	0x1	
#define _IFEF_DVR_REENTRY_OK	0x20	
#define IFEF_ACCEPT_RTADV	0x40	
#define IFEF_TXSTART		0x80	
#define IFEF_RXPOLL		0x100	
#define IFEF_VLAN		0x200	
#define IFEF_BOND		0x400	
#define	IFEF_ARPLL		0x800	
#define	IFEF_NOWINDOWSCALE	0x1000	
#define	IFEF_NOAUTOIPV6LL	0x2000	
#define	IFEF_IPV4_ROUTER	0x8000	
#define	IFEF_IPV6_ROUTER	0x10000	
#define IFEF_LOCALNET_PRIVATE	0x20000	
#define IFEF_IPV6_ND6ALT	0x40000	
#define IFEF_SERVICE_TRIGGERED	IFEF_LOCALNET_PRIVATE
#define	IFEF_RESTRICTED_RECV	0x80000 
#define	IFEF_AWDL		0x100000   
#define	IFEF_NOACKPRI		0x200000   
#define	IFEF_SENDLIST		0x10000000 
#define _IFEF_REUSE		0x20000000 
#define _IFEF_INUSE		0x40000000 
#define IFEF_UPDOWNCHANGE	0x80000000 
#ifdef XNU_KERNEL_PRIVATE

#define	IFEF_AWDL_MASK \
	(IFEF_LOCALNET_PRIVATE | IFEF_IPV6_ND6ALT | IFEF_RESTRICTED_RECV | \
	IFEF_AWDL)
#endif 
#endif 

#ifdef KERNEL_PRIVATE

#define IFRF_IDLE_NOTIFY	0x1	

#define	IFF_CANTCHANGE \
	(IFF_BROADCAST|IFF_POINTOPOINT|IFF_RUNNING|IFF_OACTIVE|\
	    IFF_SIMPLEX|IFF_MULTICAST|IFF_ALLMULTI)
#endif 

         
#define IFCAP_RXCSUM            0x00001 
#define IFCAP_TXCSUM            0x00002 
#define IFCAP_VLAN_MTU          0x00004 
#define IFCAP_VLAN_HWTAGGING    0x00008 
#define IFCAP_JUMBO_MTU         0x00010 
#define IFCAP_TSO4              0x00020 
#define IFCAP_TSO6              0x00040 
#define IFCAP_LRO               0x00080 
#define IFCAP_AV		0x00100 

#define IFCAP_HWCSUM    (IFCAP_RXCSUM | IFCAP_TXCSUM)
#define IFCAP_TSO       (IFCAP_TSO4 | IFCAP_TSO6)

#define IFCAP_VALID (IFCAP_HWCSUM | IFCAP_TSO | IFCAP_LRO | IFCAP_VLAN_MTU | \
	IFCAP_VLAN_HWTAGGING | IFCAP_JUMBO_MTU | IFCAP_AV)

#define	IFQ_MAXLEN	128
#define	IFNET_SLOWHZ	1		

struct if_msghdr {
	unsigned short	ifm_msglen;	
	unsigned char	ifm_version;	
	unsigned char	ifm_type;	
	int		ifm_addrs;	
	int		ifm_flags;	
	unsigned short	ifm_index;	
	struct	if_data ifm_data;	
};

struct ifa_msghdr {
	unsigned short	ifam_msglen;	
	unsigned char	ifam_version;	
	unsigned char	ifam_type;	
	int		ifam_addrs;	
	int		ifam_flags;	
	unsigned short	ifam_index;	
	int		ifam_metric;	
};

struct ifma_msghdr {
	unsigned short	ifmam_msglen;	
	unsigned char	ifmam_version;	
	unsigned char	ifmam_type;	
	int		ifmam_addrs;	
	int		ifmam_flags;	
	unsigned short	ifmam_index;	
};

struct if_msghdr2 {
	u_short	ifm_msglen;	
	u_char	ifm_version;	
	u_char	ifm_type;	
	int	ifm_addrs;	
	int	ifm_flags;	
	u_short	ifm_index;	
	int	ifm_snd_len;	
	int	ifm_snd_maxlen;	
	int	ifm_snd_drops;	
	int	ifm_timer;	
	struct if_data64	ifm_data;	
};

struct ifma_msghdr2 {
	u_short	ifmam_msglen;	
	u_char	ifmam_version;	
	u_char	ifmam_type;	
	int	ifmam_addrs;	
	int	ifmam_flags;	
	u_short	ifmam_index;	
	int32_t ifmam_refcount;
};

struct ifdevmtu {
	int	ifdm_current;
	int	ifdm_min;
	int	ifdm_max;
};

#pragma pack(4)

struct ifkpi {
	unsigned int	ifk_module_id;
	unsigned int	ifk_type;
	union {
		void		*ifk_ptr;
		int		ifk_value;
#ifdef KERNEL
		u_int64_t	ifk_ptr64;
#endif 
	} ifk_data;
};

 
#define IF_WAKE_ON_MAGIC_PACKET 	0x01
#ifdef KERNEL_PRIVATE
#define IF_WAKE_VALID_FLAGS IF_WAKE_ON_MAGIC_PACKET
#endif 

#pragma pack()

struct	ifreq {
#ifndef IFNAMSIZ
#define	IFNAMSIZ	IF_NAMESIZE
#endif
	char	ifr_name[IFNAMSIZ];		
	union {
		struct	sockaddr ifru_addr;
		struct	sockaddr ifru_dstaddr;
		struct	sockaddr ifru_broadaddr;
		short	ifru_flags;
		int	ifru_metric;
		int	ifru_mtu;
		int	ifru_phys;
		int	ifru_media;
		int	ifru_intval;
		caddr_t	ifru_data;
#ifdef KERNEL_PRIVATE
		u_int64_t ifru_data64;	
#endif 
		struct	ifdevmtu ifru_devmtu;
		struct	ifkpi	ifru_kpi;
		u_int32_t ifru_wake_flags;
		u_int32_t ifru_route_refcnt;
#ifdef PRIVATE
		int	ifru_link_quality_metric;
#endif 
		int     ifru_cap[2];
#ifdef PRIVATE
		struct {
			uint32_t	ifo_flags;
#define IFRIFOF_BLOCK_OPPORTUNISTIC	0x00000001
			uint32_t	ifo_inuse;
		} ifru_opportunistic;
		u_int64_t ifru_eflags;
#endif 
	} ifr_ifru;
#define	ifr_addr	ifr_ifru.ifru_addr	
#define	ifr_dstaddr	ifr_ifru.ifru_dstaddr	
#define	ifr_broadaddr	ifr_ifru.ifru_broadaddr	
#ifdef __APPLE__
#define	ifr_flags	ifr_ifru.ifru_flags	
#else
#define	ifr_flags	ifr_ifru.ifru_flags[0]	
#define	ifr_prevflags	ifr_ifru.ifru_flags[1]	
#endif 
#define	ifr_metric	ifr_ifru.ifru_metric	
#define	ifr_mtu		ifr_ifru.ifru_mtu	
#define ifr_phys	ifr_ifru.ifru_phys	
#define ifr_media	ifr_ifru.ifru_media	
#define	ifr_data	ifr_ifru.ifru_data	
#define ifr_devmtu	ifr_ifru.ifru_devmtu	
#define ifr_intval	ifr_ifru.ifru_intval	
#ifdef KERNEL_PRIVATE
#define ifr_data64	ifr_ifru.ifru_data64	
#endif 
#define ifr_kpi		ifr_ifru.ifru_kpi
#define ifr_wake_flags	ifr_ifru.ifru_wake_flags 
#define ifr_route_refcnt ifr_ifru.ifru_route_refcnt 
#ifdef PRIVATE
#define ifr_link_quality_metric ifr_ifru.ifru_link_quality_metric 
#endif 
#define ifr_reqcap      ifr_ifru.ifru_cap[0]    
#define ifr_curcap      ifr_ifru.ifru_cap[1]    
#ifdef PRIVATE
#define ifr_opportunistic	ifr_ifru.ifru_opportunistic    
#define	ifr_eflags	ifr_ifru.ifru_eflags	
#endif
};

#define	_SIZEOF_ADDR_IFREQ(ifr) \
	((ifr).ifr_addr.sa_len > sizeof(struct sockaddr) ? \
	 (sizeof(struct ifreq) - sizeof(struct sockaddr) + \
	  (ifr).ifr_addr.sa_len) : sizeof(struct ifreq))

struct ifaliasreq {
	char	ifra_name[IFNAMSIZ];		
	struct	sockaddr ifra_addr;
	struct	sockaddr ifra_broadaddr;
	struct	sockaddr ifra_mask;
};

struct rslvmulti_req {
     struct sockaddr *sa;
     struct sockaddr **llsa;
};

#if !defined(KERNEL) || defined(KERNEL_PRIVATE)
#pragma pack(4)

struct ifmediareq {
	char	ifm_name[IFNAMSIZ];	
	int	ifm_current;		
	int	ifm_mask;		
	int	ifm_status;		
	int	ifm_active;		
	int	ifm_count;		
	int	*ifm_ulist;		
};

#pragma pack()
#endif 

#ifdef KERNEL_PRIVATE
#pragma pack(4)
struct ifmediareq64 {
	char	ifm_name[IFNAMSIZ];	
	int	ifm_current;		
	int	ifm_mask;		
	int	ifm_status;		
	int	ifm_active;		
	int	ifm_count;		
	user64_addr_t ifmu_ulist __attribute__((aligned(8)));
};

struct ifmediareq32 {
	char	ifm_name[IFNAMSIZ];	
	int	ifm_current;		
	int	ifm_mask;		
	int	ifm_status;		
	int	ifm_active;		
	int	ifm_count;		
	user32_addr_t ifmu_ulist;	
};
#pragma pack()
#endif 

#pragma pack(4)
struct  ifdrv {
	char		ifd_name[IFNAMSIZ];     
	unsigned long	ifd_cmd;
	size_t		ifd_len;
	void		*ifd_data;
};
#pragma pack()

#ifdef KERNEL_PRIVATE
#pragma pack(4)
struct ifdrv32 {
	char		ifd_name[IFNAMSIZ];     
	u_int32_t	ifd_cmd;
	u_int32_t	ifd_len;
	user32_addr_t	ifd_data;
};

struct  ifdrv64 {
	char		ifd_name[IFNAMSIZ];     
	u_int64_t	ifd_cmd;
	u_int64_t	ifd_len;
	user64_addr_t	ifd_data;
};
#pragma pack()
#endif 

#define	IFSTATMAX	800		
struct ifstat {
	char	ifs_name[IFNAMSIZ];	
	char	ascii[IFSTATMAX + 1];
};

#if !defined(KERNEL) || defined(KERNEL_PRIVATE)

#pragma pack(4)
struct	ifconf {
	int	ifc_len;		
	union {
		caddr_t	ifcu_buf;
		struct	ifreq *ifcu_req;
	} ifc_ifcu;
};
#pragma pack()
#define	ifc_buf	ifc_ifcu.ifcu_buf	
#define	ifc_req	ifc_ifcu.ifcu_req	
#endif 

#if defined(KERNEL_PRIVATE)
#pragma pack(4)
struct ifconf32 {
	int     ifc_len;		
	struct {
		user32_addr_t ifcu_req;
	} ifc_ifcu;
};

struct ifconf64 {
	int     ifc_len;		
	struct {
		user64_addr_t ifcu_req	__attribute__((aligned(8)));
	} ifc_ifcu;
};
#pragma pack()
#endif 

struct kev_dl_proto_data {
     struct net_event_data   	link_data;
     u_int32_t			proto_family;
     u_int32_t			proto_remaining_count;
};

struct if_laddrreq {
	char			iflr_name[IFNAMSIZ];
	unsigned int		flags;
#define	IFLR_PREFIX	0x8000  
	unsigned int		prefixlen;         
	struct sockaddr_storage	addr;   
	struct sockaddr_storage	dstaddr; 
};

#ifdef PRIVATE

enum {
	IFNET_LQM_THRESH_OFF		= (-2),
	IFNET_LQM_THRESH_UNKNOWN	= (-1),
	IFNET_LQM_THRESH_POOR		= 50,
	IFNET_LQM_THRESH_GOOD		= 100
};
#ifdef XNU_KERNEL_PRIVATE
#define	IFNET_LQM_MIN	IFNET_LQM_THRESH_OFF
#define	IFNET_LQM_MAX	IFNET_LQM_THRESH_GOOD
#endif 

struct kev_dl_link_quality_metric_data {
	struct net_event_data	link_data;
	int			link_quality_metric;
};

#define	IF_DESCSIZE	128

struct if_descreq {
	char			ifdr_name[IFNAMSIZ];	
	u_int32_t		ifdr_len;		
	u_int8_t		ifdr_desc[IF_DESCSIZE];	
};

enum {
	IFNET_SCHED_MODEL_NORMAL		= 0,
	IFNET_SCHED_MODEL_DRIVER_MANAGED	= 1,
#ifdef XNU_KERNEL_PRIVATE
	IFNET_SCHED_MODEL_MAX			= 2,
#endif 
};

#define	IFLPRF_ALTQ		0x1	
#define	IFLPRF_DRVMANAGED	0x2	

struct if_linkparamsreq {
	char		iflpr_name[IFNAMSIZ];	
	u_int32_t	iflpr_flags;
	u_int32_t	iflpr_output_sched;
	u_int64_t	iflpr_output_tbr_rate;
	u_int32_t	iflpr_output_tbr_percent;
	struct if_bandwidths iflpr_output_bw;
	struct if_bandwidths iflpr_input_bw;
};

struct if_qstatsreq {
	char		ifqr_name[IFNAMSIZ];	
	u_int32_t	ifqr_slot;
	void		*ifqr_buf		__attribute__((aligned(8)));
	int		 ifqr_len		__attribute__((aligned(8)));
};

enum {
	IFNET_NPM_THRESH_UNKNOWN	= (-1),
	IFNET_NPM_THRESH_NEAR		= 30,
	IFNET_NPM_THRESH_GENERAL	= 70,
	IFNET_NPM_THRESH_FAR		= 100,
};

enum {
	IFNET_RSSI_UNKNOWN	= ((-2147483647)-1),	
};

struct kev_dl_node_presence {
	struct net_event_data   link_data;
	struct sockaddr_in6	sin6_node_address;
	struct sockaddr_dl	sdl_node_address;
	int32_t			rssi;
	int			link_quality_metric;
	int			node_proximity_metric;
	u_int8_t		node_service_info[48];
};

struct kev_dl_node_absence {
	struct net_event_data   link_data;
	struct sockaddr_in6	sin6_node_address;
	struct sockaddr_dl	sdl_node_address;
};

struct if_throttlereq {
	char		ifthr_name[IFNAMSIZ];	
	u_int32_t	ifthr_level;
};

enum {
	IFNET_THROTTLE_OFF			= 0,
	IFNET_THROTTLE_OPPORTUNISTIC		= 1,
#ifdef XNU_KERNEL_PRIVATE
	IFNET_THROTTLE_MAX			= 2,
#endif 
};
#endif 

#ifdef KERNEL
#ifdef MALLOC_DECLARE
MALLOC_DECLARE(M_IFADDR);
MALLOC_DECLARE(M_IFMADDR);
#endif
#endif
#endif 

#ifndef KERNEL
struct if_nameindex {
	unsigned int	 if_index;	
	char		*if_name;	
};

__BEGIN_DECLS
unsigned int	 if_nametoindex(const char *);
char		*if_indextoname(unsigned int, char *);
struct		 if_nameindex *if_nameindex(void);
void		 if_freenameindex(struct if_nameindex *);
__END_DECLS
#endif

#ifdef KERNEL
#include <net/kpi_interface.h>
#endif

#endif 
