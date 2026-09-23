

#ifndef _NETAT_LAP_H_
#define _NETAT_LAP_H_
#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define	AT_MID_ELAP	202

 

#define	ELAP_IOC_MYIOCTL(i)	((i>>8) == AT_MID_ELAP)
#define	ELAP_IOC_GET_STATS	((AT_MID_ELAP<<8) | 2)

#define	AT_MID_LAP	214

#define	LAP_IOC_MYIOCTL(i)	  	((i>>8) == AT_MID_LAP)
#define	LAP_IOC_ADD_ROUTE	   	((AT_MID_LAP<<8) | 9)
#define	LAP_IOC_GET_ZONE		((AT_MID_LAP<<8) | 12)
#define	LAP_IOC_GET_ROUTE		((AT_MID_LAP<<8) | 13)
#define LAP_IOC_SNMP_GET_CFG		((AT_MID_LAP<<8) | 21)
#define LAP_IOC_SNMP_GET_AARP  		((AT_MID_LAP<<8) | 22)
#define LAP_IOC_SNMP_GET_RTMP		((AT_MID_LAP<<8) | 23)
#define LAP_IOC_SNMP_GET_ZIP		((AT_MID_LAP<<8) | 24)
#define LAP_IOC_SNMP_GET_DDP		((AT_MID_LAP<<8) | 25)
#define LAP_IOC_SNMP_GET_NBP		((AT_MID_LAP<<8) | 26)
#define LAP_IOC_SNMP_GET_PORTS		((AT_MID_LAP<<8) | 27)

#ifdef NOT_USED

#define	ELAP_IOC_GET_CFG	((AT_MID_ELAP<<8) | 1)	
#define	ELAP_IOC_SET_CFG	((AT_MID_ELAP<<8) | 3)	
#define	ELAP_IOC_SET_ZONE	((AT_MID_ELAP<<8) | 4)	
#define	ELAP_IOC_SWITCHZONE	((AT_MID_ELAP<<8) | 5)	

#define	LAP_IOC_ONLINE		  	((AT_MID_LAP<<8) | 1) 
#define	LAP_IOC_OFFLINE		  	((AT_MID_LAP<<8) | 2) 
#define	LAP_IOC_GET_IFS_STAT	  	((AT_MID_LAP<<8) | 3) 
#define	LAP_IOC_ADD_ZONE  	  	((AT_MID_LAP<<8) | 4) 
#define	LAP_IOC_ROUTER_START 		((AT_MID_LAP<<8) | 5) 
#define	LAP_IOC_ROUTER_SHUTDOWN 	((AT_MID_LAP<<8) | 6) 
#define	LAP_IOC_ROUTER_INIT     	((AT_MID_LAP<<8) | 7) 
#define	LAP_IOC_GET_IFID		((AT_MID_LAP<<8) | 8) 
#define	LAP_IOC_GET_DBG			((AT_MID_LAP<<8) | 10) 
#define	LAP_IOC_SET_DBG			((AT_MID_LAP<<8) | 11) 
#define	LAP_IOC_ADD_IFNAME		((AT_MID_LAP<<8) | 14) 
#define	LAP_IOC_DO_DEFER		((AT_MID_LAP<<8) | 15) 
#define	LAP_IOC_DO_DELAY		((AT_MID_LAP<<8) | 16) 
#define	LAP_IOC_SHUT_DOWN		((AT_MID_LAP<<8) | 17) 
#define	LAP_IOC_CHECK_STATE		((AT_MID_LAP<<8) | 18) 
#define	LAP_IOC_DEL_IFNAME		((AT_MID_LAP<<8) | 19) 
#define	LAP_IOC_SET_MIX			((AT_MID_LAP<<8) | 20) 
#define LAP_IOC_SET_LOCAL_ZONES		((AT_MID_LAP<<8) | 28) 
#define LAP_IOC_GET_LOCAL_ZONE		((AT_MID_LAP<<8) | 29) 
#define LAP_IOC_IS_ZONE_LOCAL		((AT_MID_LAP<<8) | 30) 
#define LAP_IOC_GET_MODE		((AT_MID_LAP<<8) | 31) 
#define LAP_IOC_GET_IF_NAMES		((AT_MID_LAP<<8) | 32) 
#define LAP_IOC_GET_DEFAULT_ZONE	((AT_MID_LAP<<8) | 33) 
#define LAP_IOC_SET_DEFAULT_ZONES	((AT_MID_LAP<<8) | 34) 

#endif 

#endif 
#endif 

