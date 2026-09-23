

#include <sys/param.h>
#include <sys/kernel.h>

#include <security/mac_internal.h>

int
mac_priv_check(kauth_cred_t cred, int priv)
{
	int error;

	MAC_CHECK(priv_check, cred, priv);

	return (error);
}

int
mac_priv_grant(kauth_cred_t cred, int priv)
{
	int error;

	MAC_GRANT(priv_grant, cred, priv);

	return (error);
}
