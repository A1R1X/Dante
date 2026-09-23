

#ifndef	_IPC_IPC_NOTIFY_H_
#define _IPC_IPC_NOTIFY_H_

extern void ipc_notify_port_deleted(
	ipc_port_t		port,
	mach_port_name_t	name);

extern void ipc_notify_send_possible(
	ipc_port_t		port,
	mach_port_name_t	name);

extern void ipc_notify_port_destroyed(
	ipc_port_t		port,
	ipc_port_t		right);

extern void ipc_notify_no_senders(
	ipc_port_t		port,
	mach_port_mscount_t	mscount);

extern void ipc_notify_send_once(
	ipc_port_t		port);

extern void ipc_notify_dead_name(
	ipc_port_t		port,
	mach_port_name_t	name);

#endif	
