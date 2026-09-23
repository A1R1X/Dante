

#ifndef	_KERN_IPC_TT_H_
#define _KERN_IPC_TT_H_

#include <mach/boolean.h>
#include <mach/port.h>
#include <vm/vm_kern.h>
#include <kern/kern_types.h>
#include <kern/ipc_kobject.h>
#include <ipc/ipc_space.h>
#include <ipc/ipc_table.h>
#include <ipc/ipc_port.h>
#include <ipc/ipc_right.h>
#include <ipc/ipc_entry.h>
#include <ipc/ipc_object.h>

extern void ipc_task_init(
	task_t		task,
	task_t		parent);

extern void ipc_task_enable(
	task_t		task);

extern void ipc_task_disable(
	task_t		task);

extern void ipc_task_reset(
	task_t		task);

extern void ipc_task_terminate(
	task_t		task);

extern void ipc_thread_init(
	thread_t	thread);

extern void ipc_thread_disable(
	thread_t	thread);

extern void ipc_thread_terminate(
	thread_t	thread);

extern void ipc_thread_reset(
	thread_t	thread);

extern ipc_port_t retrieve_task_self_fast(
	task_t		task);

extern ipc_port_t retrieve_thread_self_fast(
	thread_t	thread);

extern task_name_t convert_port_to_task_name(
	ipc_port_t	port);

extern task_t convert_port_to_task(
	ipc_port_t	port);

extern task_t port_name_to_task(
	mach_port_name_t name);

extern boolean_t ref_task_port_locked(
	ipc_port_t port, task_t *ptask);

extern ipc_space_t convert_port_to_space(
	ipc_port_t	port);

extern boolean_t ref_space_port_locked(
	ipc_port_t port, ipc_space_t *pspace);

extern vm_map_t convert_port_to_map(
	ipc_port_t	port);

extern thread_t	convert_port_to_thread(
	ipc_port_t		port);

extern thread_t	port_name_to_thread(
	mach_port_name_t	port_name);

extern ipc_port_t convert_task_to_port(
	task_t			task);

extern ipc_port_t convert_task_name_to_port(
	task_name_t		task_name);

extern ipc_port_t	convert_thread_to_port(
	thread_t		thread);

extern void space_deallocate(
	ipc_space_t		space);

#endif	
