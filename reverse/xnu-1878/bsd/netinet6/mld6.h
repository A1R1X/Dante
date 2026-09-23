

#ifndef _NETINET6_MLD6_H_
#define _NETINET6_MLD6_H_

#define MLD_MINLEN	sizeof(struct icmp6_hdr)

struct mldv2_query {
	struct icmp6_hdr	mld_icmp6_hdr;	
	struct in6_addr		mld_addr;	
	uint8_t		mld_misc;	
	uint8_t		mld_qqi;	
	uint16_t	mld_numsrc;	
	
} __attribute__((__packed__));
#define MLD_V2_QUERY_MINLEN		sizeof(struct mldv2_query)
#define MLD_MRC_EXP(x)			((ntohs((x)) >> 12) & 0x0007)
#define MLD_MRC_MANT(x)			(ntohs((x)) & 0x0fff)
#define MLD_QQIC_EXP(x)			(((x) >> 4) & 0x07)
#define MLD_QQIC_MANT(x)		((x) & 0x0f)
#define MLD_QRESV(x)			(((x) >> 4) & 0x0f)
#define MLD_SFLAG(x)			(((x) >> 3) & 0x01)
#define MLD_QRV(x)			((x) & 0x07)

struct mldv2_report {
	struct icmp6_hdr	mld_icmp6_hdr;
	
} __attribute__((__packed__));

#define mld_numrecs	mld_icmp6_hdr.icmp6_data16[1]

struct mldv2_record {
	uint8_t			mr_type;	
	uint8_t			mr_datalen;	
	uint16_t		mr_numsrc;	
	struct in6_addr		mr_addr;	
	
} __attribute__((__packed__));
#define MLD_V2_REPORT_MAXRECS		65535

#define MLD_DO_NOTHING			0	
#define MLD_MODE_IS_INCLUDE		1	
#define MLD_MODE_IS_EXCLUDE		2	
#define MLD_CHANGE_TO_INCLUDE_MODE	3	
#define MLD_CHANGE_TO_EXCLUDE_MODE	4	
#define MLD_ALLOW_NEW_SOURCES		5	
#define MLD_BLOCK_OLD_SOURCES		6	

#define MLD_V2_GENERAL_QUERY		1
#define MLD_V2_GROUP_QUERY		2
#define MLD_V2_GROUP_SOURCE_QUERY	3

#define MLD_V1_MAX_RI			10

#define MLD_TIMER_SCALE			1000

#endif 
