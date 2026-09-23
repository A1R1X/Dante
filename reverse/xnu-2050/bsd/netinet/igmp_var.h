

#ifndef _NETINET_IGMP_VAR_H_
#define _NETINET_IGMP_VAR_H_
#include <sys/appleapiopts.h>

struct igmpstat_v3 {
	

	uint32_t igps_version;		
	uint32_t igps_len;		
	

	uint64_t igps_rcv_total;	
	uint64_t igps_rcv_tooshort;	
	uint64_t igps_rcv_badttl;	
	uint64_t igps_rcv_badsum;	
	

	uint64_t igps_rcv_v1v2_queries;	
	uint64_t igps_rcv_v3_queries;	
	uint64_t igps_rcv_badqueries;	
	uint64_t igps_rcv_gen_queries;	
	uint64_t igps_rcv_group_queries;
	uint64_t igps_rcv_gsr_queries;	
	uint64_t igps_drop_gsr_queries;	
	

	uint64_t igps_rcv_reports;	
	uint64_t igps_rcv_badreports;	
	uint64_t igps_rcv_ourreports;	
	uint64_t igps_rcv_nora;		
	uint64_t igps_snd_reports;	
	

	uint64_t __igps_pad[4];
} __attribute__((aligned(8)));

struct igmpstat {
	u_int	igps_rcv_total;		
	u_int	igps_rcv_tooshort;	
	u_int	igps_rcv_badsum;	
	u_int	igps_rcv_queries;	
	u_int	igps_rcv_badqueries;	
	u_int	igps_rcv_reports;	
	u_int	igps_rcv_badreports;	
	u_int	igps_rcv_ourreports;	
	u_int	igps_snd_reports;	
};

#define IGPS_VERSION_3	3
#define IGPS_VERSION3_LEN		168

#ifdef PRIVATE

#ifndef XNU_KERNEL_PRIVATE
struct igmp_ifinfo {
#else
struct igmp_ifinfo_u {
#endif 
	uint32_t igi_ifindex;	
	uint32_t igi_version;	
	uint32_t igi_v1_timer;	
	uint32_t igi_v2_timer;	
	uint32_t igi_v3_timer;	
	uint32_t igi_flags;	
	uint32_t igi_rv;	
	uint32_t igi_qi;	
	uint32_t igi_qri;	
	uint32_t igi_uri;	
};

#define IGIF_SILENT	0x00000001	
#define IGIF_LOOPBACK	0x00000002	

#define IGMP_VERSION_NONE		0 
#define IGMP_VERSION_1			1
#define IGMP_VERSION_2			2
#define IGMP_VERSION_3			3 
#endif 

#ifdef XNU_KERNEL_PRIVATE
#include <libkern/libkern.h>
#define IGMP_DEBUG 1
#ifdef IGMP_DEBUG
extern char * inet_ntoa(struct in_addr);
extern int igmp_debug;

#define IGMP_PRINTF(x)	do { if (igmp_debug) printf x; } while (0)
#else
#define	IGMP_PRINTF(x)
#endif

#define	OIGMPSTAT_ADD(name, val)	atomic_add_32(&igmpstat.name , (val))
#define	OIGMPSTAT_INC(name)		OIGMPSTAT_ADD(name, 1)

#define	IGMPSTAT_ADD(name, val)		atomic_add_64(&igmpstat_v3.name , (val))
#define	IGMPSTAT_INC(name)		IGMPSTAT_ADD(name, 1)

#define IGMP_RANDOM_DELAY(X) (random() % (X) + 1)

#define IGMP_MAX_STATE_CHANGES		24 

#define IGMP_NOT_MEMBER			0 
#define IGMP_SILENT_MEMBER		1 
#define IGMP_REPORTING_MEMBER		2 
#define IGMP_IDLE_MEMBER		3 
#define IGMP_LAZY_MEMBER		4 
#define IGMP_SLEEPING_MEMBER		5 
#define IGMP_AWAKENING_MEMBER		6 
#define IGMP_G_QUERY_PENDING_MEMBER	7 
#define IGMP_SG_QUERY_PENDING_MEMBER	8 
#define IGMP_LEAVING_MEMBER		9 
					  

#define IGMP_RV_INIT		2	
#define IGMP_RV_MIN		1
#define IGMP_RV_MAX		7

#define IGMP_QI_INIT		125	
#define IGMP_QI_MIN		1
#define IGMP_QI_MAX		255

#define IGMP_QRI_INIT		10	
#define IGMP_QRI_MIN		1
#define IGMP_QRI_MAX		255

#define IGMP_URI_INIT		3	
#define IGMP_URI_MIN		0
#define IGMP_URI_MAX		10

#define IGMP_MAX_G_GS_PACKETS		8 
#define IGMP_MAX_STATE_CHANGE_PACKETS	8 
#define IGMP_MAX_RESPONSE_PACKETS	16 
#define IGMP_MAX_RESPONSE_BURST		4 
#define IGMP_RESPONSE_BURST_INTERVAL	(PR_SLOWHZ)	

#define M_IGMPV2	M_PROTO1	
#define M_IGMPV3_HDR	M_PROTO2	
#define M_GROUPREC	M_PROTO3	
#define M_IGMP_LOOP	M_LOOP		

#define RAOPT_LEN	4		
#define	IGMP_LEADINGSPACE		\
	(sizeof(struct ip) + RAOPT_LEN + sizeof(struct igmp_report))

struct igmp_ifinfo {
	decl_lck_mtx_data(, igi_lock);
	uint32_t igi_refcnt;	
	uint32_t igi_debug;	
	LIST_ENTRY(igmp_ifinfo) igi_link;
	struct ifnet *igi_ifp;	
	uint32_t igi_version;	
	uint32_t igi_v1_timer;	
	uint32_t igi_v2_timer;	
	uint32_t igi_v3_timer;	
	uint32_t igi_flags;	
	uint32_t igi_rv;	
	uint32_t igi_qi;	
	uint32_t igi_qri;	
	uint32_t igi_uri;	
	SLIST_HEAD(,in_multi)	igi_relinmhead; 
	struct ifqueue	 igi_gq;	
	struct ifqueue   igi_v2q; 
};

#define	IGI_LOCK_ASSERT_HELD(_igi)					\
	lck_mtx_assert(&(_igi)->igi_lock, LCK_MTX_ASSERT_OWNED)

#define	IGI_LOCK_ASSERT_NOTHELD(_igi)					\
	lck_mtx_assert(&(_igi)->igi_lock, LCK_MTX_ASSERT_NOTOWNED)

#define	IGI_LOCK(_igi)							\
	lck_mtx_lock(&(_igi)->igi_lock)

#define	IGI_LOCK_SPIN(_igi)						\
	lck_mtx_lock_spin(&(_igi)->igi_lock)

#define	IGI_CONVERT_LOCK(_igi) do {					\
	IGI_LOCK_ASSERT_HELD(_igi);					\
	lck_mtx_convert_spin(&(_igi)->igi_lock);			\
} while (0)

#define	IGI_UNLOCK(_igi)						\
	lck_mtx_unlock(&(_igi)->igi_lock)

#define	IGI_ADDREF(_igi)						\
	igi_addref(_igi, 0)

#define	IGI_ADDREF_LOCKED(_igi)						\
	igi_addref(_igi, 1)

#define	IGI_REMREF(_igi)						\
	igi_remref(_igi)

#define IGMP_IFINFO(ifp)	((ifp)->if_igi)

extern void igmp_init(void) __attribute__((section("__TEXT, initcode")));
extern int igmp_change_state(struct in_multi *);
extern struct igmp_ifinfo *igmp_domifattach(struct ifnet *, int);
extern void igmp_domifreattach(struct igmp_ifinfo *);
extern void igmp_domifdetach(struct ifnet *);
extern void igmp_input(struct mbuf *, int);
extern int igmp_joingroup(struct in_multi *);
extern void igmp_leavegroup(struct in_multi *);
extern void igmp_slowtimo(void);
extern void igi_addref(struct igmp_ifinfo *, int);
extern void igi_remref(struct igmp_ifinfo *);
__private_extern__ void igmp_initsilent(struct ifnet *, struct igmp_ifinfo *);

SYSCTL_DECL(_net_inet_igmp);

#endif 

#define IGMPCTL_STATS		1	
#define IGMPCTL_MAXID		2

#ifdef XNU_KERNEL_PRIVATE
#define IGMPCTL_NAMES { \
	{ 0, 0 }, \
	{ "stats", CTLTYPE_STRUCT }, \
}

#endif 
#endif
