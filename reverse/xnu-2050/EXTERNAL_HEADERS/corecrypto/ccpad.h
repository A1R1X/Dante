

#ifndef _CORECRYPTO_CCPAD_H_
#define _CORECRYPTO_CCPAD_H_

#include <corecrypto/ccmode.h>

void ccpad_cts_decrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_cts_encrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_cts1_decrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_cts1_encrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_cts2_decrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_cts2_encrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_cts3_decrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_cts3_encrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

unsigned long ccpad_pkcs7_decrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                                  unsigned long nbytes, const void *in,
                                  void *out);

void ccpad_pkcs7_encrypt(const struct ccmode_cbc *cbc, cccbc_ctx *ctx,
                         unsigned long nbytes, const void *in, void *out);

void ccpad_xts_decrypt(const struct ccmode_xts *xts, ccxts_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

void ccpad_xts_encrypt(const struct ccmode_xts *xts, ccxts_ctx *ctx,
                       unsigned long nbytes, const void *in, void *out);

#endif 
