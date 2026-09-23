

#include <libkern/crypto/register_crypto.h>
#include <libkern/crypto/crypto_internal.h>

crypto_functions_t g_crypto_funcs = NULL;

int register_crypto_functions(const crypto_functions_t funcs)
{
	if(g_crypto_funcs)
		return -1;

	g_crypto_funcs = funcs;
	
	return 0;
}

