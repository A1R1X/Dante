

#ifndef	_IPC_IPC_INIT_H_
#define _IPC_IPC_INIT_H_

extern int ipc_space_max;
extern int ipc_tree_entry_max;
extern int ipc_port_max;
extern int ipc_pset_max;

extern void ipc_bootstrap(void) __attribute__((section("__TEXT, initcode")));

extern void ipc_init(void) __attribute__((section("__TEXT, initcode")));

#endif	
