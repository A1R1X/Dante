

#ifndef __DEVFS_DEVFSDEFS_H__
#define __DEVFS_DEVFSDEFS_H__

#include  <sys/appleapiopts.h>

#include <security/mac.h>

__BEGIN_DECLS
#ifdef __APPLE_API_PRIVATE
#define DEVMAXNAMESIZE 	32 		
#define DEVMAXPATHSIZE 	128		

typedef enum {
    DEV_DIR,
    DEV_BDEV,
    DEV_CDEV,
    DEV_SLNK,
#if FDESC
    DEV_DEVFD
#endif 
} devfstype_t;

extern int (**devfs_vnodeop_p)(void *);	
extern int (**devfs_spec_vnodeop_p)(void *); 
extern struct vfsops devfs_vfsops;

typedef	struct devnode		devnode_t;
typedef struct devdirent 	devdirent_t;
typedef union devnode_type 	devnode_type_t;

struct devfs_stats {
    int			nodes;
    int			entries;
    int			mounts;
    int			stringspace;
};

union devnode_type {
    dev_t		dev;
    struct {
	devdirent_t *	dirlist;
	devdirent_t * *	dirlast;
	devnode_t *	parent;
	devdirent_t *	myname;		
	int		entrycount;
    }Dir;
    struct {
	char *		name;	
	int		namelen;
    }Slnk;
};

struct devnode
{
    devfstype_t		dn_type;
    

    int			dn_refcount;
    u_short		dn_mode;
    uid_t		dn_uid; 
    gid_t		dn_gid;
    struct timespec	dn_atime;
    struct timespec	dn_mtime;
    struct timespec	dn_ctime;
    int	(***dn_ops)(void *);
    int			dn_links;
    struct devfsmount *	dn_dvm; 
    struct vnode *	dn_vn;	
    int			dn_len;   
    devdirent_t *	dn_linklist;
    devnode_t *		dn_nextsibling;	
    devnode_t * *	dn_prevsiblingp;
    devnode_type_t	dn_typeinfo;
    int			dn_change;
    int			dn_update;
    int			dn_access;
    int			dn_lflags;
    ino_t		dn_ino;
    int			(*dn_clone)(dev_t dev, int action); 
    struct label *	dn_label;	
};

#define	DN_DELETE		0x02
#define	DN_CREATE		0x04
#define	DN_CREATEWAIT		0x08

struct devdirent
{
    
    char		de_name[DEVMAXNAMESIZE];
    devnode_t *		de_dnp;		
    devnode_t *		de_parent;	
    devdirent_t *	de_next;	
    devdirent_t *	*de_prevp;	
    devdirent_t *	de_nextlink;	
    devdirent_t *	*de_prevlinkp;	
};

extern devdirent_t * 		dev_root;
extern struct devfs_stats	devfs_stats;
extern lck_mtx_t	  	devfs_mutex;
extern lck_mtx_t	  	devfs_attr_mutex;

struct devfsmount
{
    struct mount *	mount;	
    devdirent_t *	plane_root;
};

#include <sys/lock.h>
#include <miscfs/devfs/devfs_proto.h>
#include <libkern/OSAtomic.h>		

#define M_DEVFSNAME	M_DEVFS
#define M_DEVFSNODE	M_DEVFS
#define M_DEVFSMNT	M_DEVFS

#define VTODN(vp)	((devnode_t *)(vp)->v_data)

#define DEVFS_LOCK()	lck_mtx_lock(&devfs_mutex)
#define DEVFS_UNLOCK()	lck_mtx_unlock(&devfs_mutex)

#define DEVFS_ATTR_LOCK_SPIN()	lck_mtx_lock_spin(&devfs_attr_mutex);
#define DEVFS_ATTR_UNLOCK()	lck_mtx_unlock(&devfs_attr_mutex);

static __inline__ void
DEVFS_INCR_ENTRIES(void)
{
    OSAddAtomic(1, &devfs_stats.entries);
}

static __inline__ void
DEVFS_DECR_ENTRIES(void)
{
    OSAddAtomic(-1, &devfs_stats.entries);
}

static __inline__ void
DEVFS_INCR_NODES(void)
{
    OSAddAtomic(1, &devfs_stats.nodes);
}

static __inline__ void
DEVFS_DECR_NODES(void)
{
    OSAddAtomic(-1, &devfs_stats.nodes);
}

static __inline__ void
DEVFS_INCR_MOUNTS(void)
{
    OSAddAtomic(1, &devfs_stats.mounts);
}

static __inline__ void
DEVFS_DECR_MOUNTS(void)
{
    OSAddAtomic(-1, &devfs_stats.mounts);
}

static __inline__ void
DEVFS_INCR_STRINGSPACE(int space)
{
    OSAddAtomic(space, &devfs_stats.stringspace);
}

static __inline__ void
DEVFS_DECR_STRINGSPACE(int space)
{
    OSAddAtomic(-space, &devfs_stats.stringspace);
}

#define DEVFS_LAZY_UPDATE_SECONDS	1

#define DEVFS_UPDATE_CHANGE		0x1
#define DEVFS_UPDATE_MOD		0x2
#define DEVFS_UPDATE_ACCESS		0x4

static __inline__ void
dn_copy_times(devnode_t * target, devnode_t * source)
{
    DEVFS_ATTR_LOCK_SPIN();
    target->dn_atime = source->dn_atime;
    target->dn_mtime = source->dn_mtime;
    target->dn_ctime = source->dn_ctime;
    DEVFS_ATTR_UNLOCK();
    return;
}

#ifdef BSD_KERNEL_PRIVATE
int 	devfs_make_symlink(devnode_t *dir_p, char *name, int mode, char *target, devdirent_t **newent);
#endif 

#endif 

__END_DECLS

#endif 
