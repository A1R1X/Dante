

#ifndef	_KERN_IPC_HOST_H_
#define	_KERN_IPC_HOST_H_

#include <mach/port.h>
#include <kern/kern_types.h>

extern void ipc_host_init(void) __attribute__((section("__TEXT, initcode")));

extern void ipc_processor_init(
	processor_t	processor);

extern void ipc_processor_enable(
	processor_t	processor);

extern void ipc_pset_init(
	processor_set_t		pset);

extern void ipc_pset_enable(
	processor_set_t		pset);

extern void ipc_clock_init(
	clock_t		clock);

extern void ipc_clock_enable(
	clock_t		clock);

extern clock_t convert_port_to_clock(
	ipc_port_t	port);

extern clock_t convert_port_to_clock_ctrl(
	ipc_port_t	port);

extern ipc_port_t convert_clock_to_port(
	clock_t		clock);

extern ipc_port_t convert_clock_ctrl_to_port(
	clock_t		clock);

extern clock_t port_name_to_clock(
	mach_port_name_t clock_name);

extern host_t convert_port_to_host(
	ipc_port_t	port);

extern host_t convert_port_to_host_priv(
	ipc_port_t	port);

extern host_t convert_port_to_host_paging(
	ipc_port_t	port);

extern ipc_port_t convert_host_to_port(
	host_t		host);

extern processor_t convert_port_to_processor(
	ipc_port_t	port);

extern ipc_port_t convert_processor_to_port(
	processor_t	processor);

extern processor_set_t convert_port_to_pset(
	ipc_port_t	port);

extern processor_set_t convert_port_to_pset_name(
	ipc_port_t	port);

extern ipc_port_t convert_pset_to_port(
	processor_set_t		processor);

extern ipc_port_t convert_pset_name_to_port(
	processor_set_t		processor);

extern host_t convert_port_to_host_security(
        ipc_port_t	port);

#endif	
