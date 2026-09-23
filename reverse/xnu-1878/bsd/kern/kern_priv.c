

#include <sys/cdefs.h>

#include <sys/param.h>
#include <sys/kernel.h>
#include <sys/priv.h>
#include <sys/proc.h>
#include <sys/systm.h>
#include <sys/kauth.h>

#if CONFIG_MACF
#include <security/mac_framework.h>
#endif

int
priv_check_cred(kauth_cred_t cred, int priv, __unused int flags)
{
	int error;

	

#if CONFIG_MACF
	error = mac_priv_check(cred, priv);
	if (error)
		goto out;
#endif

	

	if (kauth_cred_getuid(cred) == 0) {
		error = 0;
		goto out;
	}

	

#if CONFIG_MACF
	if (mac_priv_grant(cred, priv) == 0) {
		error = 0;
		goto out;
	}
#endif

	

	error = EPERM;
out:
	return (error);
}
