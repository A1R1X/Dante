

#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
extern void ip6_ecn_ingress(int, u_int32_t *, const u_int32_t *);
extern void ip6_ecn_egress(int, const u_int32_t *, u_int32_t *);
#endif 
