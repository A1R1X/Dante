

#include <security/mac_internal.h>
#include <security/mac_mach_internal.h>

void
mac_task_label_init(struct label *label)
{

	mac_label_init(label);
	if (mac_late == 0) {
		mac_label_journal_add(label, MLJ_TYPE_TASK);
		mac_label_journal(label, MLJ_TASK_OP_INIT);
	}
	MAC_PERFORM(task_label_init, label);
}

void
mac_task_label_update(struct label *cred, struct label *task)
{

	MAC_PERFORM(task_label_update, cred, task);
}

void
mac_task_label_copy(struct label *src, struct label *dest)
{

	MAC_PERFORM(task_label_copy, src, dest);
}

void
mac_task_label_destroy(struct label *label)
{

	MAC_PERFORM(task_label_destroy, label);
	if (mac_late == 0)
		mac_label_journal_remove(label);
	mac_label_destroy(label);
}

void
mac_task_label_associate(struct task *parent, struct task *child, struct label *pl,
    struct label *chl, struct label *chportl)
{

	MAC_PERFORM(task_label_associate, parent, child, pl, chl, chportl);
}

void
mac_task_label_associate_kernel(struct task *t, struct label *tl, struct label *tportl)
{

	if (mac_late == 0)
		mac_label_journal(tl, MLJ_TASK_OP_CREATE_K);
	MAC_PERFORM(task_label_associate_kernel, t, tl, tportl);
}

int
mac_task_label_externalize(struct label *label, char *elements,
    char *outbuf, size_t outbuflen, int flags __unused)
{
	int error = 0;

	error = MAC_EXTERNALIZE(task, label, elements, outbuf, outbuflen);

	return (error);
}

int
mac_task_label_internalize(struct label *label, char *string)
{
	int error;

	error = MAC_INTERNALIZE(task, label, string);

	return (error);
}
