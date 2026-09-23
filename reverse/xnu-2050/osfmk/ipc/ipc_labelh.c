

#include <ipc/ipc_space.h>
#include <ipc/ipc_port.h>
#include <ipc/ipc_labelh.h>
#include <kern/ipc_kobject.h>
#include <mach/security.h>
#include <security/mac_mach_internal.h>

#if CONFIG_MACF_MACH
zone_t ipc_labelh_zone;

kern_return_t
labelh_new_user(ipc_space_t space, struct label *inl, mach_port_name_t *namep)
{
	kern_return_t kr;
	ipc_labelh_t lh;
	ipc_entry_t entry;
	ipc_port_t port;

	if (space == IS_NULL || space->is_task == NULL)
		return (KERN_INVALID_TASK);

	

	
	assert(!CONFIG_MACF_MACH);

	

	kr = ipc_port_alloc(space, namep, &port);
	if (kr != KERN_SUCCESS)
		return (kr);
	ip_reference(port);	

	
	port->ip_mscount++;
	port->ip_srights++;
	is_write_lock(space);
	
	entry = ipc_entry_lookup(space, *namep);
	if (entry != IE_NULL)
		entry->ie_bits |= MACH_PORT_TYPE_SEND;
	is_write_unlock(space);

	
	lh = (ipc_labelh_t)zalloc(ipc_labelh_zone);
	lh_lock_init(lh);
	lh->lh_port = port;
	lh->lh_label = *inl;
	lh->lh_type = LABELH_TYPE_USER;
	lh->lh_references = 1;		

	
	ip_unlock(lh->lh_port);
	ipc_kobject_set(lh->lh_port, (ipc_kobject_t)lh, IKOT_LABELH);

	return (KERN_SUCCESS);
}

kern_return_t
mac_label_new(ipc_space_t space, mach_port_name_t *namep, labelstr_t labelstr)
{
	struct label inl;
	kern_return_t kr;

	mac_task_label_init(&inl);
	if (mac_task_label_internalize(&inl, labelstr))
		return (KERN_INVALID_ARGUMENT);

	kr = labelh_new_user(space, &inl, namep);
	if (kr != KERN_SUCCESS) {
		mac_task_label_destroy(&inl);
		return (kr);
	}

	return (KERN_SUCCESS);
}

ipc_labelh_t
labelh_new(int canblock)
{
	ipc_labelh_t lh;

	lh = (ipc_labelh_t)zalloc_canblock(ipc_labelh_zone, canblock);
	lh_lock_init(lh);
	lh->lh_port = ipc_port_alloc_kernel();
	lh->lh_type = LABELH_TYPE_KERN;
	lh->lh_references = 1;
	ipc_kobject_set(lh->lh_port, (ipc_kobject_t)lh, IKOT_LABELH);

	return (lh);
}

ipc_labelh_t
labelh_duplicate(ipc_labelh_t old)
{
	ipc_labelh_t lh;

	lh = labelh_new(0);
	ip_lock(lh->lh_port);
	mac_task_label_init(&lh->lh_label);
	mac_task_label_copy(&old->lh_label, &lh->lh_label);
	ip_unlock(lh->lh_port);
	return (lh);
}

ipc_labelh_t
labelh_modify(ipc_labelh_t old)
{
	ipc_labelh_t lh;

	

	if (old->lh_references == 1)
		return (old);
	lh = labelh_duplicate(old);
	lh_release(old);
	lh_check_unlock(old);
	lh_lock(lh);
	return (lh);
}

ipc_labelh_t
labelh_reference(ipc_labelh_t lh)
{
	lh_lock(lh);
	lh_reference(lh);
	lh_unlock(lh);
	return (lh);
}

void
labelh_release(ipc_labelh_t lh)
{
	lh_lock(lh);
	lh_release(lh);
	lh_check_unlock(lh);
}

void
labelh_destroy(ipc_port_t port)
{
	ipc_labelh_t lh = (ipc_labelh_t) port->ip_kobject;

	mac_task_label_destroy(&lh->lh_label);
	lh_lock_destroy(lh);
	zfree(ipc_labelh_zone, (vm_offset_t)lh);
}
#else
kern_return_t
mac_label_new(__unused ipc_space_t space, 
	      __unused mach_port_name_t *namep,
	      __unused labelstr_t labelstr)
{
	return KERN_FAILURE;
}
#endif 
