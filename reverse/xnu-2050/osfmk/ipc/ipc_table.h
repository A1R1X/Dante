

#ifndef	_IPC_IPC_TABLE_H_
#define	_IPC_IPC_TABLE_H_

#include <mach/mach_types.h>
#include <mach/boolean.h>
#include <mach/vm_param.h>

#include <ipc/ipc_types.h>

struct ipc_table_size {
	ipc_table_elems_t its_size;	
};

extern ipc_table_size_t ipc_table_entries;
extern ipc_table_size_t ipc_table_requests;

extern void ipc_table_init(void) __attribute__((section("__TEXT, initcode")));

extern void * ipc_table_alloc(
	vm_size_t	size);

extern void ipc_table_free(
	vm_size_t	size,
	void *		table);

#define	it_entries_alloc(its)						\
	((ipc_entry_t)							\
	 ipc_table_alloc((its)->its_size * sizeof(struct ipc_entry)))

#define	it_entries_free(its, table)					\
	ipc_table_free((its)->its_size * sizeof(struct ipc_entry),	\
		       (void *)(table))

#define	it_requests_alloc(its)						\
	((ipc_port_request_t)						\
	 ipc_table_alloc((its)->its_size *				\
			 sizeof(struct ipc_port_request)))

#define	it_requests_free(its, table)					\
	ipc_table_free((its)->its_size *				\
		       sizeof(struct ipc_port_request),			\
		       (void *)(table))

#endif	
