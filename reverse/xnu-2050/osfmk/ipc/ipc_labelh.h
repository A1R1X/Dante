

#ifndef _IPC_LABELH_H_
#define _IPC_LABELH_H_

#include <kern/lock.h>
#include <ipc/ipc_port.h>
#include <security/_label.h>

#if CONFIG_MACF_MACH
typedef struct ipc_labelh
{
	natural_t         lh_references;
	int               lh_type;
	struct label      lh_label;
	ipc_port_t        lh_port;
	decl_lck_mtx_data(,	lh_lock_data)
} *ipc_labelh_t;

#define	LABELH_TYPE_KERN	0
#define	LABELH_TYPE_USER	1

void labelh_destroy(ipc_port_t port);
ipc_labelh_t labelh_duplicate(ipc_labelh_t old);
ipc_labelh_t labelh_modify(ipc_labelh_t old);
ipc_labelh_t labelh_new(int canblock);
kern_return_t labelh_new_user(ipc_space_t, struct label *, mach_port_name_t *);
void labelh_release(ipc_labelh_t lh);
ipc_labelh_t labelh_reference(ipc_labelh_t lh);

#define lh_reference(lh)	((lh)->lh_references++)
#define lh_release(lh)						\
MACRO_BEGIN							\
	assert((lh)->lh_references > 0);			\
	(lh)->lh_references--;					\
MACRO_END

extern zone_t ipc_labelh_zone;

#define lh_lock_init(lh)	lck_mtx_init(&(lh)->lh_lock_data, &ipc_lck_grp, &ipc_lck_attr)
#define lh_lock_destroy(lh)	lck_mtx_destroy(&(lh)->lh_lock_data, &ipc_lck_grp)
#define lh_lock(lh)			lck_mtx_lock(&(lh)->lh_lock_data)
#define lh_unlock(lh)		lck_mtx_unlock(&(lh)->lh_lock_data)

#define lh_check_unlock(lh)					\
MACRO_BEGIN							\
	_VOLATILE_ natural_t _refs = (lh)->lh_references;	\
								\
	lh_unlock(lh);						\
	if (_refs == 0 && (lh)->lh_type == LABELH_TYPE_KERN)	\
		ipc_port_dealloc_kernel((lh)->lh_port);		\
MACRO_END

#endif 
#endif 
