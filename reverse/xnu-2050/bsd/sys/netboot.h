

#ifndef _SYS_NETBOOT_H
#define _SYS_NETBOOT_H

#include <mach/boolean.h>
#include <netinet/in.h>

int		netboot_setup(void);
int		netboot_mountroot(void);
int		netboot_root(void);

boolean_t	netboot_iaddr(struct in_addr * iaddr_p);

boolean_t	netboot_rootpath(struct in_addr * server_ip,
				 char * name, int name_len, 
				 char * path, int path_len);

#endif 
