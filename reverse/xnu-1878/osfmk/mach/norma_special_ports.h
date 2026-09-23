

#ifndef	_MACH_NORMA_SPECIAL_PORTS_H_
#define _MACH_NORMA_SPECIAL_PORTS_H_

#include <mach/host_special_ports.h>

#define norma_get_host_port(host, node, port)	\
	(host_get_special_port((host), (node), \
	HOST_PORT, (port)))

#define norma_get_host_priv_port(host, node, port)	\
	(host_get_special_port((host), (node), \
	HOST_PRIV_PORT, (port)))

#define norma_get_io_master_port(host, node, port)	\
	(host_get_special_port((host), (node), \
	HOST_IO_MASTER_PORT, (port)))

#define norma_get_dynamic_pager_port(host, port) \
	(host_get_special_port((host), 0, \
	HOST_DYNAMIC_PAGER_PORT, (port)))

#define norma_get_audit_control_port(host, node, port)	\
	(host_get_special_port((host), (node), \
	HOST_AUDIT_CONTROL_PORT, (port)))

#define norma_get_user_notification_port(host, node, port) \
	(host_get_special_port((host), (node), \
	HOST_USER_NOTIFICATION_PORT, (port)))

#endif	
