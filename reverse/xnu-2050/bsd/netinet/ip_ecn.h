

#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
#define ECN_ALLOWED	1	
#define ECN_FORBIDDEN	0	
#define ECN_NOCARE	(-1)	

extern void ip_ecn_ingress(int, u_int8_t *, const u_int8_t *);
extern void ip_ecn_egress(int, const u_int8_t *, u_int8_t *);
#endif 
