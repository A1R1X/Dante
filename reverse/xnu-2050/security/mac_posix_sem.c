

#include <sys/cdefs.h>

#include <sys/param.h>
#include <sys/kernel.h>
#include <sys/lock.h>
#include <sys/malloc.h>
#include <sys/sbuf.h>
#include <sys/systm.h>
#include <sys/sysctl.h>
#include <security/mac_internal.h>
#include <sys/posix_sem.h>

static struct label *
mac_posixsem_label_alloc(void)
{
	struct label *label;

	label = mac_labelzone_alloc(MAC_WAITOK);
	if (label == NULL)
		return (NULL);
	MAC_PERFORM(posixsem_label_init, label);
	return (label);
}

void
mac_posixsem_label_init(struct pseminfo *psem)
{

	psem->psem_label = mac_posixsem_label_alloc();
}

static void
mac_posixsem_label_free(struct label *label)
{

	MAC_PERFORM(posixsem_label_destroy, label);
	mac_labelzone_free(label);
}

void
mac_posixsem_label_destroy(struct pseminfo *psem)
{

	mac_posixsem_label_free(psem->psem_label);
	psem->psem_label = NULL;
}

void
mac_posixsem_label_associate(kauth_cred_t cred, struct pseminfo *psem,
    const char *name)
{

	MAC_PERFORM(posixsem_label_associate, cred, psem, psem->psem_label, name);
}

void
mac_posixsem_vnode_label_associate(kauth_cred_t cred, 
	struct pseminfo *psem,  struct label *plabel,
	vnode_t vp, struct label *vlabel)
{
	MAC_PERFORM(vnode_label_associate_posixsem, cred,
		    psem, plabel, vp, vlabel);
}

int
mac_posixsem_check_create(kauth_cred_t cred, const char *name)
{
	int error;

	if (!mac_posixsem_enforce)
		return (0);

	MAC_CHECK(posixsem_check_create, cred, name);

	return (error);
}

int
mac_posixsem_check_open(kauth_cred_t cred, struct pseminfo *psem)
{
	int error;

	if (!mac_posixsem_enforce)
		return (0);

	MAC_CHECK(posixsem_check_open, cred, psem,
	    psem->psem_label);

	return (error);
}

int
mac_posixsem_check_post(kauth_cred_t cred, struct pseminfo *psem)
{
	int error;

	if (!mac_posixsem_enforce)
		return (0);

	MAC_CHECK(posixsem_check_post, cred, psem, psem->psem_label);

	return (error);
}

int
mac_posixsem_check_unlink(kauth_cred_t cred, struct pseminfo *psem,
    const char *name)
{
	int error;

	if (!mac_posixsem_enforce)
		return (0);

	MAC_CHECK(posixsem_check_unlink, cred, psem, psem->psem_label, name);

	return (error);
}

int
mac_posixsem_check_wait(kauth_cred_t cred, struct pseminfo *psem)
{
	int error;

	if (!mac_posixsem_enforce)
		return (0);

	MAC_CHECK(posixsem_check_wait, cred, psem, psem->psem_label);

	return (error);
}
