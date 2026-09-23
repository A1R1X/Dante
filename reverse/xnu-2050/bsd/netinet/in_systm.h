

#ifndef _NETINET_IN_SYSTM_H_
#define _NETINET_IN_SYSTM_H_
#include <sys/appleapiopts.h>
#include <sys/_types.h>

typedef __uint16_t n_short;		
typedef __uint32_t n_long;		

typedef	__uint32_t n_time;		

#ifdef KERNEL_PRIVATE
n_time	 iptime(void);
#endif 

#endif
