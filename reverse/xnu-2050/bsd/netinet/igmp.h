

#ifndef _NETINET_IGMP_H_
#define _NETINET_IGMP_H_
#include <sys/appleapiopts.h>

#define IGMP_MINLEN			8

struct igmp {
	u_char		igmp_type;	
	u_char		igmp_code;	
	u_short		igmp_cksum;	
	struct in_addr	igmp_group;	
};					

struct igmpv3 {
	u_char		igmp_type;	
	u_char		igmp_code;	
	u_short		igmp_cksum;	
	struct in_addr	igmp_group;	
					
	u_char		igmp_misc;	
	u_char		igmp_qqi;	
	u_short		igmp_numsrc;	
	 
};
#define IGMP_V3_QUERY_MINLEN		12
#define IGMP_EXP(x)			(((x) >> 4) & 0x07)
#define IGMP_MANT(x)			((x) & 0x0f)
#define IGMP_QRESV(x)			(((x) >> 4) & 0x0f)
#define IGMP_SFLAG(x)			(((x) >> 3) & 0x01)
#define IGMP_QRV(x)			((x) & 0x07)

struct igmp_grouprec {
	u_char		ig_type;	
	u_char		ig_datalen;	
	u_short		ig_numsrc;	
	struct in_addr	ig_group;	
	 
};
#define IGMP_GRPREC_HDRLEN		8

struct igmp_report {
	u_char		ir_type;	
	u_char		ir_rsv1;	
	u_short		ir_cksum;	
	u_short		ir_rsv2;	
	u_short		ir_numgrps;	
		
};
#define IGMP_V3_REPORT_MINLEN		8
#define IGMP_V3_REPORT_MAXRECS		65535

#define IGMP_HOST_MEMBERSHIP_QUERY	0x11	
#define IGMP_v1_HOST_MEMBERSHIP_REPORT	0x12	
#define IGMP_DVMRP			0x13	
#define IGMP_PIM			0x14	
#define IGMP_v2_HOST_MEMBERSHIP_REPORT	0x16	
#define IGMP_HOST_LEAVE_MESSAGE		0x17	
#define IGMP_MTRACE_REPLY		0x1e	
#define IGMP_MTRACE_QUERY		0x1f	
#define IGMP_v3_HOST_MEMBERSHIP_REPORT	0x22	

#define IGMP_DO_NOTHING			0	
#define IGMP_MODE_IS_INCLUDE		1	
#define IGMP_MODE_IS_EXCLUDE		2	
#define IGMP_CHANGE_TO_INCLUDE_MODE	3	
#define IGMP_CHANGE_TO_EXCLUDE_MODE	4	
#define IGMP_ALLOW_NEW_SOURCES		5	
#define IGMP_BLOCK_OLD_SOURCES		6	

#define IGMP_V3_GENERAL_QUERY		1
#define IGMP_V3_GROUP_QUERY		2
#define IGMP_V3_GROUP_SOURCE_QUERY	3

#define IGMP_V1V2_MAX_RI		10
#define IGMP_MAX_HOST_REPORT_DELAY	IGMP_V1V2_MAX_RI

#define IGMP_TIMER_SCALE		10

#endif 
