

#ifndef _MISCFS_DEVFS_DEVFS_H_
#define	_MISCFS_DEVFS_DEVFS_H_

#include <sys/appleapiopts.h>

#define DEVFS_CHAR 	0
#define DEVFS_BLOCK 	1

#define	DEVFS_CLONE_ALLOC	1	
#define	DEVFS_CLONE_FREE	0	

__BEGIN_DECLS

void * 	devfs_make_node_clone(dev_t dev, int chrblk, uid_t uid, gid_t gid, 
			     int perms, int (*clone)(dev_t dev, int action),
			     const char *fmt, ...);

void * 	devfs_make_node(dev_t dev, int chrblk, uid_t uid, gid_t gid, 
			     int perms, const char *fmt, ...);

#ifdef BSD_KERNEL_PRIVATE

int	devfs_make_link(void * handle, char *fmt, ...);
#endif 

void	devfs_remove(void * handle);

__END_DECLS

#ifdef __APPLE_API_PRIVATE

#define	UID_ROOT	0
#define	UID_BIN		3
#define	UID_UUCP	66

#define	GID_WHEEL	0
#define	GID_KMEM	2
#define	GID_TTY		4
#define	GID_OPERATOR	5
#define	GID_BIN		7
#define	GID_GAMES	13
#define	GID_DIALER	68
#endif 

#endif 
