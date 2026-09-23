

#include <sys/cdefs.h>

#include <sys/param.h>
#include <sys/kernel.h>
#include <sys/lock.h>
#include <sys/malloc.h>
#include <sys/sbuf.h>
#include <sys/systm.h>
#include <sys/vnode.h>
#include <sys/mount.h>
#include <sys/file.h>
#include <sys/namei.h>
#include <sys/sysctl.h>
#include <sys/sem.h>
#include <sys/sem_internal.h>

#include <security/mac_internal.h>

static struct label *
mac_sysv_sem_label_alloc(void)
{
	struct label *label;

	label = mac_labelzone_alloc(MAC_WAITOK);
	if (label == NULL)
		return (NULL);
	MAC_PERFORM(sysvsem_label_init, label);
	return (label);
}

void
mac_sysvsem_label_init(struct semid_kernel *semakptr)
{

	semakptr->label = mac_sysv_sem_label_alloc();
}

static void
mac_sysv_sem_label_free(struct label *label)
{

	MAC_PERFORM(sysvsem_label_destroy, label);
	mac_labelzone_free(label);
}

void
mac_sysvsem_label_destroy(struct semid_kernel *semakptr)
{

	mac_sysv_sem_label_free(semakptr->label);
	semakptr->label = NULL;
}

void
mac_sysvsem_label_associate(kauth_cred_t cred, struct semid_kernel *semakptr)
{

	MAC_PERFORM(sysvsem_label_associate, cred, semakptr, semakptr->label);
}

void
mac_sysvsem_label_recycle(struct semid_kernel *semakptr)
{

	MAC_PERFORM(sysvsem_label_recycle, semakptr->label);
}

int
mac_sysvsem_check_semctl(kauth_cred_t cred, struct semid_kernel *semakptr,
    int cmd)
{
	int error;

	if (!mac_sysvsem_enforce)
		return (0);

	MAC_CHECK(sysvsem_check_semctl, cred, semakptr, semakptr->label, cmd);

	return(error);
}

int
mac_sysvsem_check_semget(kauth_cred_t cred, struct semid_kernel *semakptr)
{
	int error;

	if (!mac_sysvsem_enforce)
		return (0);

	MAC_CHECK(sysvsem_check_semget, cred, semakptr, semakptr->label);

	return(error);
}

int
mac_sysvsem_check_semop(kauth_cred_t cred, struct semid_kernel *semakptr,
    size_t accesstype)
{
	int error;

	if (!mac_sysvsem_enforce)
		return (0);

	MAC_CHECK(sysvsem_check_semop, cred, semakptr, semakptr->label,
	    accesstype);

	return(error);
}
