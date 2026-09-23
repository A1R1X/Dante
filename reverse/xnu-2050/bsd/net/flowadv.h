

#ifndef _NET_FLOWADV_H_
#define	_NET_FLOWADV_H_

#include <sys/types.h>

#ifdef  __cplusplus
extern "C" {
#endif

#define	FADV_SUCCESS		0	
#define	FADV_FLOW_CONTROLLED	1	
#define	FADV_SUSPENDED		2	

struct flowadv {
	int32_t		code;		
};

#ifdef  __cplusplus
}
#endif

#endif 
