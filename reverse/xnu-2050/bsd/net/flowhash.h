

#ifndef _NET_FLOWHASH_H_
#define	_NET_FLOWHASH_H_

#include <sys/types.h>

#ifdef  __cplusplus
extern "C" {
#endif

#define	HASHMASK(n)	((1UL << (n)) - 1)

typedef u_int32_t net_flowhash_fn_t(const void *, u_int32_t, const u_int32_t);

extern net_flowhash_fn_t *net_flowhash;
extern net_flowhash_fn_t net_flowhash_mh3_x86_32;
extern net_flowhash_fn_t net_flowhash_mh3_x64_128;
extern net_flowhash_fn_t net_flowhash_jhash;
#ifdef  __cplusplus
}
#endif

#endif 
