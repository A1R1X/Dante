

#ifndef	_MACH_TASK_SPECIAL_PORTS_H_
#define _MACH_TASK_SPECIAL_PORTS_H_

typedef	int	task_special_port_t;

#define TASK_KERNEL_PORT	1	

#define TASK_HOST_PORT		2	

#define TASK_NAME_PORT		3	

#define TASK_BOOTSTRAP_PORT	4	

#define TASK_WIRED_LEDGER_PORT	5	

#define TASK_PAGED_LEDGER_PORT	6	

#define TASK_SEATBELT_PORT	7	

#define TASK_GSSD_PORT		8	

#define TASK_ACCESS_PORT	9	

#define task_get_wired_ledger_port(task, port)	\
		(task_get_special_port((task), TASK_WIRED_LEDGER_PORT, (port)))

#define task_set_wired_ledger_port(task, port)	\
		(task_set_special_port((task), TASK_WIRED_LEDGER_PORT, (port)))

#define task_get_paged_ledger_port(task, port)	\
		(task_get_special_port((task), TASK_PAGED_LEDGER_PORT, (port)))

#define task_set_paged_ledger_port(task, port)	\
		(task_set_special_port((task), TASK_PAGED_LEDGER_PORT, (port)))

#define task_get_kernel_port(task, port)	\
		(task_get_special_port((task), TASK_KERNEL_PORT, (port)))

#define task_set_kernel_port(task, port)	\
		(task_set_special_port((task), TASK_KERNEL_PORT, (port)))

#define task_get_host_port(task, port)		\
		(task_get_special_port((task), TASK_HOST_PORT, (port)))

#define task_set_host_port(task, port)	\
		(task_set_special_port((task), TASK_HOST_PORT, (port)))

#define task_get_bootstrap_port(task, port)	\
		(task_get_special_port((task), TASK_BOOTSTRAP_PORT, (port)))

#define task_set_bootstrap_port(task, port)	\
		(task_set_special_port((task), TASK_BOOTSTRAP_PORT, (port)))

#define task_get_gssd_port(task, port)	\
		(task_get_special_port((task), TASK_GSSD_PORT, (port)))

#define task_set_gssd_port(task, port)	\
		(task_set_special_port((task), TASK_GSSD_PORT, (port)))

#define task_get_task_access_port(task, port)	\
		(task_get_special_port((task), TASK_ACCESS_PORT, (port)))

#define task_set_task_access_port(task, port)	\
		(task_set_special_port((task), TASK_ACCESS_PORT, (port)))

#endif	
