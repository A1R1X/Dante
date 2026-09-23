

#include <stddef.h>

#include "crypto/aes.h"
#include "Context.h"

extern char CheckAssertion[1];

extern char CheckAssertion[ContextKey == offsetof(aes_encrypt_ctx, ks)];
extern char CheckAssertion[ContextKey == offsetof(aes_decrypt_ctx, ks)];
	

extern char CheckAssertion[ContextKeyLength == offsetof(aes_encrypt_ctx, inf)];
extern char CheckAssertion[ContextKeyLength == offsetof(aes_decrypt_ctx, inf)];
	

