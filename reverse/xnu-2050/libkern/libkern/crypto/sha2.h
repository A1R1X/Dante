

#ifndef _CRYPTO_SHA2_H__
#define _CRYPTO_SHA2_H__

#ifdef __cplusplus
extern "C" {
#endif

#include <corecrypto/ccsha2.h>

#define SHA256_BLOCK_LENGTH		CCSHA256_BLOCK_SIZE
#define SHA256_DIGEST_LENGTH	CCSHA256_OUTPUT_SIZE
#define SHA256_DIGEST_STRING_LENGTH	(SHA256_DIGEST_LENGTH * 2 + 1)
#define SHA384_BLOCK_LENGTH		CCSHA512_BLOCK_SIZE
#define SHA384_DIGEST_LENGTH	CCSHA384_OUTPUT_SIZE
#define SHA384_DIGEST_STRING_LENGTH	(SHA384_DIGEST_LENGTH * 2 + 1)
#define SHA512_BLOCK_LENGTH		CCSHA512_BLOCK_SIZE
#define SHA512_DIGEST_LENGTH	CCSHA384_OUTPUT_SIZE
#define SHA512_DIGEST_STRING_LENGTH	(SHA512_DIGEST_LENGTH * 2 + 1)

typedef struct {
	ccdigest_ctx_decl(CCSHA256_STATE_SIZE, CCSHA256_BLOCK_SIZE, ctx);
} SHA256_CTX;

typedef struct SHA512_CTX {
	ccdigest_ctx_decl(CCSHA256_STATE_SIZE, CCSHA256_BLOCK_SIZE, ctx);
} SHA512_CTX;

typedef SHA512_CTX SHA384_CTX;

void SHA256_Init(SHA256_CTX *ctx);
void SHA256_Update(SHA256_CTX *ctx, const void *data, size_t len);
void SHA256_Final(void *digest, SHA256_CTX *ctx);

void SHA384_Init(SHA384_CTX *ctx);
void SHA384_Update(SHA384_CTX *ctx, const void *data, size_t len);
void SHA384_Final(void *digest, SHA384_CTX *ctx);

void SHA512_Init(SHA512_CTX *ctx);
void SHA512_Update(SHA512_CTX *ctx, const void *data, size_t len);
void SHA512_Final(void *digest, SHA512_CTX *ctx);

#ifdef	__cplusplus
}
#endif 

#endif 
