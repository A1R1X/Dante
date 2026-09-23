

#ifndef	_KERN_NORMA_PROTOS_H_
#define	_KERN_NORMA_PROTOS_H_

extern void task_copy_vm(
			ipc_port_t		host,
			vm_map_t		old_map,
			boolean_t		clone,
			boolean_t		kill_parent,
			ipc_port_t		to);

extern kern_return_t vm_remap_remote(
			ipc_port_t		target_task_port,
			mach_vm_offset_t	*target_address,
			mach_vm_size_t		size,
			mach_vm_offset_t	mask,
			boolean_t		anywhere,
			ipc_port_t		source_task_port,
			mach_vm_offset_t	source_address,
			boolean_t		copy,
			vm_prot_t		*cur_protection,
			vm_prot_t		*max_protection,
			vm_inherit_t		inheritance);

#endif	
