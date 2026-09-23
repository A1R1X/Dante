

#include "stdint.h"

#ifndef _AESXTS_H
#define _AESXTS_H

#if defined(__cplusplus)
extern "C"
{
#endif

#define KS_LENGTH       60

typedef struct {   
	uint32_t ks[KS_LENGTH];
	uint32_t rn;
} aesedp_encrypt_ctx;

typedef struct {   
	uint32_t ks[KS_LENGTH];
	uint32_t rn;
} aesedp_decrypt_ctx;

typedef struct {   
	aesedp_decrypt_ctx decrypt;
	aesedp_encrypt_ctx encrypt;
} aesedp_ctx;

typedef struct {
   aesedp_ctx				key1, key2;
   uint32_t						cipher; 
} symmetric_xts;

 
uint32_t
xts_start(uint32_t cipher, 
						const uint8_t *IV, 
						const uint8_t *key1, int keylen,
						const uint8_t *key2, int tweaklen, 
						uint32_t num_rounds, 
						uint32_t options,    
						symmetric_xts *xts);

int xts_encrypt(
   const uint8_t *pt, unsigned long ptlen,
         uint8_t *ct,
   const uint8_t *tweak, 
         symmetric_xts *xts);
		 
int xts_decrypt(
   const uint8_t *ct, unsigned long ptlen,
         uint8_t *pt,
   const uint8_t *tweak, 
         symmetric_xts *xts);

void xts_done(symmetric_xts *xts);

#if defined(__cplusplus)
}
#endif

#endif 