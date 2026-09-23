

#include <sys/appleapiopts.h>

#define PIM_VERSION	2
struct pim {
#if defined(BYTE_ORDER) && (BYTE_ORDER == LITTLE_ENDIAN)
	u_char	pim_type:4, 

		pim_ver:4;  
#else
	u_char	pim_ver:4,	
		pim_type:4;	
#endif
	u_char  pim_rsv;	
	u_short	pim_cksum;	
};

#define PIM_MINLEN	8		
#define PIM6_REG_MINLEN	(PIM_MINLEN+40)	

#define PIM_REGISTER	1	

#define PIM_NULL_REGISTER 0x40000000
