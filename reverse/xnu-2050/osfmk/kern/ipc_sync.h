

#ifndef _KERN_IPC_SYNC_H_
#define _KERN_IPC_SYNC_H_

#include <mach/mach_types.h>
#include <ipc/ipc_types.h>
#include <kern/spl.h>

semaphore_t convert_port_to_semaphore (ipc_port_t port);
ipc_port_t  convert_semaphore_to_port (semaphore_t semaphore);

lock_set_t  convert_port_to_lock_set  (ipc_port_t port);
ipc_port_t  convert_lock_set_to_port  (lock_set_t lock_set);

kern_return_t	port_name_to_semaphore(
				      mach_port_name_t	name,
				      semaphore_t	*semaphore);
#endif 
