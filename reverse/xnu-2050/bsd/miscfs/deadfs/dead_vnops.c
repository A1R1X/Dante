

#include <sys/param.h>
#include <sys/systm.h>
#include <sys/time.h>
#include <sys/vnode_internal.h>
#include <sys/errno.h>
#include <sys/namei.h>
#include <sys/buf.h>
#include <vfs/vfs_support.h>

int	chkvnlock(vnode_t vp);

int	dead_badop(void *);
int	dead_ebadf(void *);
int	dead_lookup(struct vnop_lookup_args *);
#define dead_create (int (*)(struct  vnop_create_args *))dead_badop
#define dead_mknod (int (*)(struct  vnop_mknod_args *))dead_badop
int	dead_open(struct vnop_open_args *);
#define dead_close (int (*)(struct  vnop_close_args *))nullop
#define dead_access (int (*)(struct  vnop_access_args *))dead_ebadf
#define dead_getattr (int (*)(struct  vnop_getattr_args *))dead_ebadf
#define dead_setattr (int (*)(struct  vnop_setattr_args *))dead_ebadf
int	dead_read(struct vnop_read_args *);
int	dead_write(struct vnop_write_args *);
int	dead_ioctl(struct vnop_ioctl_args *);
int	dead_select(struct vnop_select_args *);
#define dead_mmap (int (*)(struct  vnop_mmap_args *))dead_badop
#define dead_fsync (int (*)(struct  vnop_fsync_args *))nullop
#define dead_remove (int (*)(struct  vnop_remove_args ))dead_badop
#define dead_link (int (*)(struct  vnop_link_args *))dead_badop
#define dead_rename (int (*)(struct  vnop_rename_args *))dead_badop
#define dead_mkdir (int (*)(struct  vnop_mkdir_args *))dead_badop
#define dead_rmdir (int (*)(struct  vnop_rmdir_args *))dead_badop
#define dead_symlink (int (*)(struct  vnop_symlink_args *))dead_badop
#define dead_readdir (int (*)(struct  vnop_readdir_args *))dead_ebadf
#define dead_readlink (int (*)(struct  vnop_readlink_args *))dead_ebadf
#define dead_inactive (int (*)(struct  vnop_inactive_args *))nullop
#define dead_reclaim (int (*)(struct  vnop_reclaim_args *))nullop
int	dead_strategy(struct vnop_strategy_args *);
#define dead_pathconf (int (*)(struct  vnop_pathconf_args *))dead_ebadf
#define dead_advlock (int (*)(struct  vnop_advlock_args *))dead_ebadf
#define dead_bwrite (int (*)(struct  vnop_bwrite_args *))nullop
int	dead_pagein(struct vnop_pagein_args *);
int	dead_pageout(struct vnop_pageout_args *);
int dead_blktooff(struct vnop_blktooff_args *);
int dead_offtoblk(struct vnop_offtoblk_args *);
int dead_blockmap(struct vnop_blockmap_args *);

#define VOPFUNC int (*)(void *)
int (**dead_vnodeop_p)(void *);
struct vnodeopv_entry_desc dead_vnodeop_entries[] = {
	{ &vnop_default_desc, (VOPFUNC)vn_default_error },
	{ &vnop_lookup_desc, (VOPFUNC)dead_lookup },	
	{ &vnop_create_desc, (VOPFUNC)dead_create },	
	{ &vnop_open_desc, (VOPFUNC)dead_open },		
	{ &vnop_mknod_desc, (VOPFUNC)dead_mknod },		
	{ &vnop_close_desc, (VOPFUNC)dead_close },	
	{ &vnop_access_desc, (VOPFUNC)dead_access },	
	{ &vnop_getattr_desc, (VOPFUNC)dead_getattr },	
	{ &vnop_setattr_desc, (VOPFUNC)dead_setattr },	
	{ &vnop_read_desc, (VOPFUNC)dead_read },		
	{ &vnop_write_desc, (VOPFUNC)dead_write },	
	{ &vnop_ioctl_desc, (VOPFUNC)dead_ioctl },	
	{ &vnop_select_desc, (VOPFUNC)dead_select },	
	{ &vnop_mmap_desc, (VOPFUNC)dead_mmap },		
	{ &vnop_fsync_desc, (VOPFUNC)dead_fsync },	
	{ &vnop_remove_desc, (VOPFUNC)dead_remove },	
	{ &vnop_link_desc, (VOPFUNC)dead_link },		
	{ &vnop_rename_desc, (VOPFUNC)dead_rename },	
	{ &vnop_mkdir_desc, (VOPFUNC)dead_mkdir },	
	{ &vnop_rmdir_desc, (VOPFUNC)dead_rmdir },	
	{ &vnop_symlink_desc, (VOPFUNC)dead_symlink },	
	{ &vnop_readdir_desc, (VOPFUNC)dead_readdir },	
	{ &vnop_readlink_desc, (VOPFUNC)dead_readlink },	
	{ &vnop_inactive_desc, (VOPFUNC)dead_inactive },	
	{ &vnop_reclaim_desc, (VOPFUNC)dead_reclaim },	
	{ &vnop_strategy_desc, (VOPFUNC)dead_strategy },	
	{ &vnop_pathconf_desc, (VOPFUNC)dead_pathconf },	
	{ &vnop_advlock_desc, (VOPFUNC)dead_advlock },	
	{ &vnop_bwrite_desc, (VOPFUNC)dead_bwrite },	
	{ &vnop_pagein_desc, (VOPFUNC)err_pagein },	
	{ &vnop_pageout_desc, (VOPFUNC)err_pageout },	
        { &vnop_copyfile_desc, (VOPFUNC)err_copyfile },	
	{ &vnop_blktooff_desc, (VOPFUNC)dead_blktooff },	
	{ &vnop_offtoblk_desc, (VOPFUNC)dead_offtoblk },	
  	{ &vnop_blockmap_desc, (VOPFUNC)dead_blockmap },		
	{ (struct vnodeop_desc*)NULL, (VOPFUNC)NULL }
};
struct vnodeopv_desc dead_vnodeop_opv_desc =
	{ &dead_vnodeop_p, dead_vnodeop_entries };

int
dead_lookup(struct vnop_lookup_args *ap)
{

	*ap->a_vpp = NULL;
	return (ENOTDIR);
}

int
dead_open(__unused struct vnop_open_args *ap)
{
	return (ENXIO);
}

int
dead_read(struct vnop_read_args *ap)
{

	if (chkvnlock(ap->a_vp))
		panic("dead_read: lock");
	

	if (ap->a_vp->v_type != VCHR)
		return (EIO);
	return (0);
}

int
dead_write(struct vnop_write_args *ap)
{

	if (chkvnlock(ap->a_vp))
		panic("dead_write: lock");
	return (EIO);
}

int
dead_ioctl(struct vnop_ioctl_args *ap)
{

	if (!chkvnlock(ap->a_vp))
		return (EBADF);
	return (VCALL(ap->a_vp, VOFFSET(vnop_ioctl), ap));
}

int
dead_select(__unused struct vnop_select_args *ap)
{

	

	return (1);
}

int
dead_strategy(struct vnop_strategy_args *ap)
{

	if (buf_vnode(ap->a_bp) == NULL || !chkvnlock(buf_vnode(ap->a_bp))) {
	        buf_seterror(ap->a_bp, EIO);
		buf_biodone(ap->a_bp);
		return (EIO);
	}
	return (VNOP_STRATEGY(ap->a_bp));
}

int
dead_blockmap(struct vnop_blockmap_args *ap)
{

	if (!chkvnlock(ap->a_vp))
		return (EIO);
	return (VNOP_BLOCKMAP(ap->a_vp, ap->a_foffset, ap->a_size, ap->a_bpn,
	                 ap->a_run, ap->a_poff, ap->a_flags, ap->a_context));
}

int
dead_ebadf(__unused void *dummy)
{

	return (EBADF);
}

int
dead_badop(__unused void *dummy)
{

	panic("dead_badop called");
	
	return (-1);
}

int
chkvnlock(__unused vnode_t vp)
{
	return (0);
}

int
dead_blktooff(struct vnop_blktooff_args *ap)
{
    if (!chkvnlock(ap->a_vp))
		return (EIO);

	*ap->a_offset = (off_t)-1;	
	return (0);
}

int
dead_offtoblk(struct vnop_offtoblk_args *ap)
{
    if (!chkvnlock(ap->a_vp))
		return (EIO);

	*ap->a_lblkno = (daddr64_t)-1;	
	return (0);
}
