

#ifndef _CRYPTO_AESXTS_H
#define _CRYPTO_AESXTS_H

#if defined(__cplusplus)
extern "C"
{
#endif

#include <corecrypto/ccmode.h>
#include <corecrypto/ccaes.h>
#include <corecrypto/ccn.h>

#define AES_XTS_CTX_MAX_SIZE (ccn_sizeof_size(3*sizeof(void *)) + 2*ccn_sizeof_size(128*4) + ccn_sizeof_size(16))

typedef struct {
	ccxts_ctx_decl(AES_XTS_CTX_MAX_SIZE, enc);
	ccxts_ctx_decl(AES_XTS_CTX_MAX_SIZE, dec);
} symmetric_xts;

uint32_t
xts_start(uint32_t cipher, 
		  const uint8_t *IV, 
		  const uint8_t *key1, int keylen,
		  const uint8_t *key2, int tweaklen, 
		  uint32_t num_rounds, 
		  uint32_t options,    
		  symmetric_xts *xts);

int xts_encrypt(const uint8_t *pt, unsigned long ptlen,
			uint8_t *ct,
				const uint8_t *tweak, 
			symmetric_xts *xts);

int xts_decrypt(const uint8_t *ct, unsigned long ptlen,
			uint8_t *pt,
				const uint8_t *tweak, 
			symmetric_xts *xts);

void xts_done(symmetric_xts *xts);

#if defined(__cplusplus)
}
#endif

#endif
