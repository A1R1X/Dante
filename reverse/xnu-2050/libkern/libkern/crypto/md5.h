

#ifndef _CRYPTO_MD5_H_
#define	_CRYPTO_MD5_H_

#include <sys/types.h>
#include <sys/cdefs.h>

__BEGIN_DECLS

#define	MD5_DIGEST_LENGTH	16

typedef struct {
	u_int32_t state[4];	
	u_int32_t count[2];	
	unsigned char buffer[64];	
} MD5_CTX;

extern void MD5Init(MD5_CTX *);
extern void MD5Update(MD5_CTX *, const void *, unsigned int);
extern void MD5Final(unsigned char [MD5_DIGEST_LENGTH], MD5_CTX *);

__END_DECLS

#endif 
