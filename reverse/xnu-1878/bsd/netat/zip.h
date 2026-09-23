

                                                                   

#ifndef _NETAT_ZIP_H_
#define	_NETAT_ZIP_H_
#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define ZIP_QUERY         	1  	
#define ZIP_REPLY           	2  	
#define ZIP_TAKEDOWN        	3  	
#define ZIP_BRINGUP        	4  	
#define ZIP_GETNETINFO		5	
#define	ZIP_NETINFO_REPLY	6	
#define ZIP_NOTIFY		7	
#define ZIP_EXTENDED_REPLY	8	 

#define ZIP_GETMYZONE    	7  	
#define ZIP_GETZONELIST    	8  	
#define	ZIP_GETLOCALZONES	9	

#define ZIP_HDR_SIZE		2
#define	ZIP_DATA_SIZE		584

#define ZIP_MAX_ZONE_LENGTH	32	

typedef	struct at_zip {
	u_char	command;
	u_char	flags;
	char	data[ZIP_DATA_SIZE];
} at_zip_t;

#define	 ZIP_ZIP(c)	((at_zip_t *)(&((at_ddp_t *)(c))->data[0]))

typedef struct {
	char		command;
	char		flags;
	at_net		cable_range_start;
	at_net		cable_range_end;
	u_char		data[1];
} at_x_zip_t;

#define	ZIP_X_HDR_SIZE	6

#define	ZIP_ZONENAME_INVALID	0x80
#define	ZIP_USE_BROADCAST	0x40
#define	ZIP_ONE_ZONE		0x20

#define	ZIP_NETINFO_RETRIES	3
#define	ZIP_TIMER_INT		HZ	

#define	ZIP_ONLINE		1
#define ZIP_LATE_ROUTER		2
#define	ZIP_NO_ROUTER		3

#define ZIP_RE_AARP		-1

#endif 
#endif 
