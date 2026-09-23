

#ifndef _NET_IF_MIB_H
#define	_NET_IF_MIB_H	1
#include <sys/appleapiopts.h>

struct ifmibdata {
	char				ifmd_name[IFNAMSIZ]; 
	unsigned int		ifmd_pcount;	
	unsigned int		ifmd_flags;	
	unsigned int		ifmd_snd_len;	
	unsigned int		ifmd_snd_maxlen; 
	unsigned int		ifmd_snd_drops;	
	unsigned int		ifmd_filler[4];	
	struct if_data64	ifmd_data; 
};

#ifdef PRIVATE
struct ifmibdata_supplemental {
	struct if_traffic_class	ifmd_traffic_class;
	struct if_data_extended	ifmd_data_extended;
	struct if_packet_stats	ifmd_packet_stats;
	struct if_rxpoll_stats	ifmd_rxpoll_stats;
};
#endif 

#define	IFMIB_SYSTEM	1	
#define	IFMIB_IFDATA	2	
#define IFMIB_IFALLDATA	3	

#define	IFDATA_GENERAL		1	
#define	IFDATA_LINKSPECIFIC	2	
#define	IFDATA_ADDRS		3	
#define	IFDATA_MULTIADDRS	4	
#ifdef PRIVATE
#define IFDATA_SUPPLEMENTAL	5	
#endif 

#define	IFMIB_IFCOUNT	1	

#define	NETLINK_GENERIC	0	

struct ifs_iso_8802_3 {
	u_int32_t	dot3StatsAlignmentErrors;
	u_int32_t	dot3StatsFCSErrors;
	u_int32_t	dot3StatsSingleCollisionFrames;
	u_int32_t	dot3StatsMultipleCollisionFrames;
	u_int32_t	dot3StatsSQETestErrors;
	u_int32_t	dot3StatsDeferredTransmissions;
	u_int32_t	dot3StatsLateCollisions;
	u_int32_t	dot3StatsExcessiveCollisions;
	u_int32_t	dot3StatsInternalMacTransmitErrors;
	u_int32_t	dot3StatsCarrierSenseErrors;
	u_int32_t	dot3StatsFrameTooLongs;
	u_int32_t	dot3StatsInternalMacReceiveErrors;
	u_int32_t	dot3StatsEtherChipSet;
	
	u_int32_t	dot3StatsMissedFrames;

	u_int32_t	dot3StatsCollFrequencies[16]; 

	u_int32_t	dot3Compliance;
#define	DOT3COMPLIANCE_STATS	1
#define	DOT3COMPLIANCE_COLLS	2
};

#define	DOT3CHIPSET_VENDOR(x)	((x) >> 16)
#define	DOT3CHIPSET_PART(x)	((x) & 0xffff)
#define	DOT3CHIPSET(v,p)	(((v) << 16) + ((p) & 0xffff))

enum dot3Vendors {
	dot3VendorAMD = 1,
	dot3VendorIntel = 2,
	dot3VendorNational = 4,
	dot3VendorFujitsu = 5,
	dot3VendorDigital = 6,
	dot3VendorWesternDigital = 7
};

enum {
	dot3ChipSetAMD7990 = 1,
	dot3ChipSetAMD79900 = 2,
	dot3ChipSetAMD79C940 = 3
};

enum {
	dot3ChipSetIntel82586 = 1,
	dot3ChipSetIntel82596 = 2,
	dot3ChipSetIntel82557 = 3
};

enum {
	dot3ChipSetNational8390 = 1,
	dot3ChipSetNationalSonic = 2
};

enum {
	dot3ChipSetFujitsu86950 = 1
};

enum {
	dot3ChipSetDigitalDC21040 = 1,
	dot3ChipSetDigitalDC21140 = 2,
	dot3ChipSetDigitalDC21041 = 3,
	dot3ChipSetDigitalDC21140A = 4,
	dot3ChipSetDigitalDC21142 = 5
};

enum {
	dot3ChipSetWesternDigital83C690 = 1,
	dot3ChipSetWesternDigital83C790 = 2
};

struct if_family_id {
	u_int32_t		iffmid_len;
	u_int32_t		iffmid_id;
	char			iffmid_str[1];	
};

#endif 
