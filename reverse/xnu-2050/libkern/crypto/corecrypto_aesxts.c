

 
#include <libkern/crypto/crypto_internal.h>
#include <libkern/libkern.h>
#include <libkern/crypto/aesxts.h>
#include <corecrypto/ccmode.h>
#include <corecrypto/ccpad.h>
#include <kern/debug.h>

uint32_t
xts_start(uint32_t cipher __unused, 
		  const uint8_t *IV __unused, 
		  const uint8_t *key1, int keylen,
		  const uint8_t *key2, int tweaklen __unused, 
		  uint32_t num_rounds __unused, 
		  uint32_t options __unused,    
		  symmetric_xts *xts)
{
		const struct ccmode_xts *enc, *dec;
		
		if(!g_crypto_funcs)
			panic("%s: corecrypto not registered!\n", __FUNCTION__);
		
		enc = g_crypto_funcs->ccaes_xts_encrypt;
		dec = g_crypto_funcs->ccaes_xts_decrypt;

		if(!enc && !dec)
			panic("%s: xts mode not registered? enc=%p, dec=%p\n", __FUNCTION__, enc, dec);
			
		
		if((enc->size>sizeof(xts->enc)) || (dec->size>sizeof(xts->dec)))
			panic("%s: inconsistent size for AES-XTS context", __FUNCTION__);

		enc->init(enc, xts->enc, keylen, key1, key2);
		dec->init(dec, xts->dec, keylen, key1, key2);

		return 0; 
}

int xts_encrypt(const uint8_t *pt, unsigned long ptlen,
			uint8_t *ct,
			const uint8_t *iv, 
			symmetric_xts *xts)
{
	const struct ccmode_xts *xtsenc = g_crypto_funcs->ccaes_xts_encrypt;
	ccxts_tweak_decl(xtsenc->tweak_size, tweak);
		
	if(ptlen%16) panic("xts encrypt not a multiple of block size\n");

	xtsenc->set_tweak(xts->enc, tweak, iv);
	xtsenc->xts(xts->enc, tweak, ptlen/16, pt, ct);
	
	return 0; 
}

int xts_decrypt(const uint8_t *ct, unsigned long ptlen,
			uint8_t *pt,
				const uint8_t *iv, 
			symmetric_xts *xts)
{
	const struct ccmode_xts *xtsdec = g_crypto_funcs->ccaes_xts_decrypt;
	ccxts_tweak_decl(xtsdec->tweak_size, tweak);

	if(ptlen%16) panic("xts decrypt not a multiple of block size\n");

	xtsdec->set_tweak(xts->dec, tweak, iv);
	xtsdec->xts(xts->dec, tweak, ptlen/16, ct, pt);

	return 0; 
}

void xts_done(symmetric_xts *xts __unused)
{

}
