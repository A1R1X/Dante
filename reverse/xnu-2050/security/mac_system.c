

#include <sys/param.h>
#include <sys/vnode.h>
#include <sys/vnode_internal.h>

#include <security/mac_internal.h>

int
mac_system_check_acct(kauth_cred_t cred, struct vnode *vp)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_acct, cred, vp,
	    vp != NULL ? vp->v_label : NULL);

	return (error);
}

int
mac_system_check_chud(kauth_cred_t cred)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_chud, cred);

	return (error);
}

int
mac_system_check_host_priv(kauth_cred_t cred)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_host_priv, cred);

	return (error);
}

int
mac_system_check_nfsd(kauth_cred_t cred)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_nfsd, cred);

	return (error);
}

int
mac_system_check_reboot(kauth_cred_t cred, int howto)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_reboot, cred, howto);

	return (error);
}

int
mac_system_check_settime(kauth_cred_t cred)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_settime, cred);

	return (error);
}

int
mac_system_check_swapon(kauth_cred_t cred, struct vnode *vp)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_swapon, cred, vp, vp->v_label);
	return (error);
}

int
mac_system_check_swapoff(kauth_cred_t cred, struct vnode *vp)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_swapoff, cred, vp, vp->v_label);
	return (error);
}

int
mac_system_check_sysctl(kauth_cred_t cred, int *name, u_int namelen,
    user_addr_t old, user_addr_t oldlenp, int inkernel, user_addr_t new, size_t newlen)
{
	int error;

	

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_sysctl, cred, name, namelen, old, oldlenp,
	    inkernel, new, newlen);

	return (error);
}

int
mac_system_check_kas_info(kauth_cred_t cred, int selector)
{
	int error;

	if (!mac_system_enforce)
		return (0);

	MAC_CHECK(system_check_kas_info, cred, selector);

	return (error);
}
