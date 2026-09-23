

#ifndef __FDESC_FDESC_H__
#define __FDESC_FDESC_H__

#include  <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE
#ifdef KERNEL

#define FD_ROOT		2
#define FD_DEVFD	3
#define FD_STDIN	4
#define FD_STDOUT	5
#define FD_STDERR	6
#define FD_DESC		8
#define FD_MAX		12

typedef enum {
	Fdesc,
} fdntype;

struct fdescnode {
	LIST_ENTRY(fdescnode)	fd_hash;	
	struct vnode		*fd_vnode;	
	fdntype			fd_type;	
	long			fd_fd;		
	const char		*fd_link;	
	int			fd_ix;		
};

#define VFSTOFDESC(mp)	((struct fdescmount *)((mp)->mnt_data))
#define	VTOFDESC(vp) ((struct fdescnode *)(vp)->v_data)

__BEGIN_DECLS
extern int fdesc_allocvp(fdntype, int, struct mount *, struct vnode **, enum vtype, int);
extern int fdesc_badop(void);
extern int fdesc_getattr(struct vnop_getattr_args *ap);
extern int fdesc_inactive(struct vnop_inactive_args *ap);
extern int devfs_fdesc_init(void);
extern int devfs_fdesc_makelinks(void);
extern int fdesc_ioctl(struct vnop_ioctl_args *ap);
extern int devfs_devfd_lookup(struct vnop_lookup_args *ap);
extern int devfs_devfd_readdir(struct vnop_readdir_args *ap);
extern int fdesc_open(struct vnop_open_args *ap);
extern int fdesc_pathconf(struct vnop_pathconf_args *ap);
extern int fdesc_read(struct vnop_read_args *ap);
extern int fdesc_readdir(struct vnop_readdir_args *ap);
extern int fdesc_readlink(struct vnop_readlink_args *ap);
extern int fdesc_reclaim(struct vnop_reclaim_args *ap);
extern int fdesc_root(struct mount *, struct vnode **, vfs_context_t);
extern int fdesc_select(struct vnop_select_args *ap);
extern int fdesc_setattr(struct vnop_setattr_args *ap);
extern int fdesc_write(struct vnop_write_args *ap);

extern int (**fdesc_vnodeop_p)(void *);
extern int (**devfs_devfd_vnodeop_p)(void*);
extern struct vfsops fdesc_vfsops;
__END_DECLS

#endif 
#endif 
#endif 
