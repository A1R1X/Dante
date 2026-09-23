

#ifndef _NETAT_AT_CONFIG_H_
#define	_NETAT_AT_CONFIG_H_
#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define IF_TYPENO_CNT	1	
				

#define IF_TOTAL_MAX	17	

typedef struct if_types {
	int 	iftype,
		max_interfaces;
} if_types_t;

	
#define GET_ALL_ZONES 			0
#define GET_LOCAL_ZONES_ONLY	 	1

typedef struct if_zone_info {
	at_nvestr_t	zone_name;		
	unsigned	zone_ifs[IF_TYPENO_CNT]; 
	unsigned	zone_home;		
} if_zone_info_t;

typedef union if_zone_nve {
	at_nvestr_t	ifnve;
	int		zone;
} if_zone_nve_t;

typedef struct if_zone {
	if_zone_nve_t	ifzn;
	char		usage[IF_TOTAL_MAX];	

	int		index;			
} if_zone_t;

#endif 
#endif 
