

#ifndef _CRYPTO_SHA1_H_
#define	_CRYPTO_SHA1_H_

#ifdef  __cplusplus
extern "C" {
#endif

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

#define sha1_init(c)		SHA1Init(c)
#define sha1_loop(c, b, l)	SHA1Update(c, b, l)
#define sha1_result(c, b)	SHA1Final(b, c)

extern void SHA1Init(SHA1_CTX *);
extern void SHA1Update(SHA1_CTX *, const void *, size_t);
#ifdef XNU_KERNEL_PRIVATE
extern void SHA1UpdateUsePhysicalAddress(SHA1_CTX *, const void *, size_t);
#endif
extern void SHA1Final(void *, SHA1_CTX *);

#ifdef  __cplusplus
}
#endif

#endif 
