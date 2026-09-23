

#ifndef _CRYPTO_FIPS_SHA1_H_
#define	_CRYPTO_FIPS_SHA1_H_

#ifdef  __cplusplus
extern "C" {
#endif

#include <sys/types.h>

#define	SHA_DIGEST_LENGTH	20
#define	SHA1_RESULTLEN		SHA_DIGEST_LENGTH

typedef struct sha1_ctxt {
	union {
		u_int8_t	b8[20];
		u_int32_t	b32[5];	
	} h;
	union {
		u_int8_t	b8[8];
		u_int32_t	b32[2];
		u_int64_t	b64[1];	
	} c;
	union {
		u_int8_t	b8[64];
		u_int32_t	b32[16]; 
	} m;
	u_int8_t	count;		
} SHA1_CTX;

extern void FIPS_SHA1Init(SHA1_CTX *);
extern void FIPS_SHA1Update(SHA1_CTX *, const void *, size_t);
extern void FIPS_SHA1Final(void *, SHA1_CTX *);

#ifdef  __cplusplus
}
#endif

#endif 
