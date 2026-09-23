

#ifndef _SYS_MOUNT_INTERNAL_H_
#define	_SYS_MOUNT_INTERNAL_H_

#include <sys/appleapiopts.h>
#ifndef KERNEL
#include <sys/ucred.h>
#else
#include <sys/kernel_types.h>
#include <sys/namei.h>
#endif
#include <sys/queue.h>
#include <sys/lock.h>
#include <net/radix.h>
#include <sys/socket.h>		
#include <sys/vfs_context.h>		
#include <sys/mount.h>
#include <sys/cdefs.h>

struct label;

#if defined(__i386__) || defined(__x86_64__)
typedef uint64_t  pending_io_t;
#define INCR_PENDING_IO(a, b) OSAddAtomic64((int64_t)(a), (int64_t *)&(b));
#else
typedef uint32_t  pending_io_t;
#define INCR_PENDING_IO(a, b) OSAddAtomic((int32_t)(a), (int32_t *)&(b));
#endif

TAILQ_HEAD(vnodelst, vnode);

struct mount {
	TAILQ_ENTRY(mount) mnt_list;		
	int32_t		mnt_count;		
	lck_mtx_t	mnt_mlock;		
	struct vfsops	*mnt_op;		
	struct vfstable	*mnt_vtable;		
	struct vnode	*mnt_vnodecovered;	
	struct vnodelst	mnt_vnodelist;		
	struct vnodelst	mnt_workerqueue;		
	struct vnodelst	mnt_newvnodes;		
	uint32_t		mnt_flag;		
	uint32_t		mnt_kern_flag;		
	uint32_t		mnt_compound_ops;	
	uint32_t		mnt_lflag;			
	uint32_t		mnt_maxsymlinklen;	
	struct vfsstatfs	mnt_vfsstat;		
	qaddr_t		mnt_data;		
	
	uint32_t	mnt_maxreadcnt;		
	uint32_t	mnt_maxwritecnt;	
	uint32_t	mnt_segreadcnt;		
	uint32_t	mnt_segwritecnt;	
	uint32_t	mnt_maxsegreadsize;	
	uint32_t	mnt_maxsegwritesize;	
	uint32_t	mnt_alignmentmask;	
	uint32_t	mnt_devblocksize;	
	uint32_t	mnt_ioqueue_depth;	
        uint32_t	mnt_ioscale;		
	uint32_t	mnt_ioflags;		
	pending_io_t	mnt_pending_write_size __attribute__((aligned(sizeof(pending_io_t))));	
	pending_io_t	mnt_pending_read_size  __attribute__((aligned(sizeof(pending_io_t))));	

	lck_rw_t	mnt_rwlock;		
	lck_mtx_t	mnt_renamelock;		
	vnode_t		mnt_devvp;		
	uint32_t	mnt_devbsdunit;		
	uint64_t	mnt_throttle_mask;	
	void		*mnt_throttle_info;	
	int32_t		mnt_crossref;		
	int32_t		mnt_iterref;		
#if CONFIG_TRIGGERS
	int32_t		mnt_numtriggers; 	
	vfs_trigger_callback_t *mnt_triggercallback;
	void		*mnt_triggerdata;
#endif
 	
 	uid_t		mnt_fsowner;
 	gid_t		mnt_fsgroup;

	struct label	*mnt_mntlabel;		
	struct label	*mnt_fslabel;		

	

	vnode_t		mnt_realrootvp;
	uint32_t	mnt_realrootvp_vid;
	

	uint32_t             mnt_generation;
        

	int		mnt_authcache_ttl;
	

	pid_t		mnt_dependent_pid;
	void		*mnt_dependent_process;
	char		fstypename_override[MFSTYPENAMELEN];
};

#define CACHED_LOOKUP_RIGHT_TTL		2

#define MNT_IOFLAGS_FUA_SUPPORTED	0x00000001
#define MNT_IOFLAGS_UNMAP_SUPPORTED	0x00000002

#define MNT_DEFAULT_IOQUEUE_DEPTH	32

  

#define vfs_setowner(_mp, _uid, _gid)	do {(_mp)->mnt_fsowner = (_uid); (_mp)->mnt_fsgroup = (_gid); } while (0)

extern struct mount * dead_mountp;

#define MNTK_DENY_READDIREXT 0x00000200 
#define MNTK_PERMIT_UNMOUNT	0x00000400	
#ifdef NFSCLIENT
#define MNTK_TYPENAME_OVERRIDE  0x00000800      
#endif 
#define MNTK_KERNEL_MOUNT	0x00001000	
#ifdef CONFIG_IMGSRC_ACCESS
#define MNTK_HAS_MOVED		0x00002000
#define MNTK_BACKS_ROOT		0x00004000
#endif 
#define MNTK_AUTH_CACHE_TTL	0x00008000      
#define	MNTK_PATH_FROM_ID	0x00010000	
#define	MNTK_UNMOUNT_PREFLIGHT	0x00020000	
#define	MNTK_NAMED_STREAMS	0x00040000	
#define	MNTK_EXTENDED_ATTRS	0x00080000	
#define	MNTK_LOCK_LOCAL		0x00100000	
#define MNTK_VIRTUALDEV 	0x00200000      
#define MNTK_ROOTDEV    	0x00400000      
#define MNTK_SSD		0x00800000	
#define MNTK_UNMOUNT		0x01000000	
#define	MNTK_MWAIT		0x02000000	
#define MNTK_WANTRDWR		0x04000000	
#if REV_ENDIAN_FS
#define MNT_REVEND		0x08000000	
#endif 
#define MNTK_FRCUNMOUNT		0x10000000	
#define MNTK_AUTH_OPAQUE        0x20000000      
#define MNTK_AUTH_OPAQUE_ACCESS 0x40000000      
#define MNTK_EXTENDED_SECURITY	0x80000000	

#define	MNT_LNOTRESP		0x00000001	
#define MNT_LUNMOUNT		0x00000002	
#define MNT_LFORCE		0x00000004	
#define MNT_LDRAIN		0x00000008	
#define MNT_LITER		0x00000010	
#define MNT_LNEWVN		0x00000020	
#define MNT_LWAIT		0x00000040	
#define MNT_LITERWAIT		0x00000080	
#define MNT_LDEAD		0x00000100	

#define	NFS_MAX_FH_SIZE		NFSV4_MAX_FH_SIZE
#define	NFSV4_MAX_FH_SIZE	128
#define	NFSV3_MAX_FH_SIZE	64
#define	NFSV2_MAX_FH_SIZE	32
struct fhandle {
	int		fh_len;				
	unsigned char	fh_data[NFS_MAX_FH_SIZE];	
};
typedef struct fhandle	fhandle_t;

struct vfstable {
	struct	vfsops *vfc_vfsops;	
	char	vfc_name[MFSNAMELEN];	
	int	vfc_typenum;		
	int	vfc_refcount;		
	int	vfc_flags;		
	int	(*vfc_mountroot)(mount_t, vnode_t, vfs_context_t);	
	struct	vfstable *vfc_next;	
	int32_t	vfc_reserved1;
	int32_t vfc_reserved2;
	int 		vfc_vfsflags;	
	void *		vfc_descptr;	
	int			vfc_descsize;	
};

#define VFC_VFSLOCALARGS	0x002
#define	VFC_VFSGENERICARGS	0x004
#define	VFC_VFSNATIVEXATTR	0x010
#define	VFC_VFSDIRLINKS		0x020
#define	VFC_VFSPREFLIGHT	0x040
#define	VFC_VFSREADDIR_EXTENDED	0x080
#define	VFC_VFS64BITREADY	0x100
#if CONFIG_VFS_FUNNEL
#define	VFC_VFSTHREADSAFE	0x200
#endif 
#define	VFC_VFSNOMACLABEL	0x1000
#define	VFC_VFSVNOP_PAGEINV2	0x2000
#define	VFC_VFSVNOP_PAGEOUTV2	0x4000

extern int maxvfsconf;		
extern struct vfstable  *vfsconf;	
extern int maxvfsslots;		
extern int numused_vfsslots;	

struct vfstable *	vfstable_add(struct	vfstable *);
int	vfstable_del(struct vfstable *);

struct vfsmount_args {
	union {
		struct {
			char * mnt_fspec;
			void * mnt_fsdata;
		} mnt_localfs_args;
		struct {
			void *  mnt_fsdata;		
		} mnt_remotefs_args;
	} mountfs_args;
};

struct user64_statfs {
	short		f_otype;		
	short		f_oflags;		
	user64_long_t	f_bsize;		
	user64_long_t	f_iosize;		
	user64_long_t	f_blocks;		
	user64_long_t	f_bfree;		
	user64_long_t	f_bavail;		
	user64_long_t	f_files;		
	user64_long_t	f_ffree;		
	fsid_t		f_fsid;			
	uid_t		f_owner;		
	short		f_reserved1;	
	short		f_type;			
    user64_long_t	f_flags;		
	user64_long_t f_reserved2[2];	
	char		f_fstypename[MFSNAMELEN]; 
	char		f_mntonname[MNAMELEN];	
	char		f_mntfromname[MNAMELEN];
	char		f_reserved3;	
	user64_long_t	f_reserved4[4];	
};

struct user32_statfs {
	short		f_otype;		
	short		f_oflags;		
	user32_long_t	f_bsize;		
	user32_long_t	f_iosize;		
	user32_long_t	f_blocks;		
	user32_long_t	f_bfree;		
	user32_long_t	f_bavail;		
	user32_long_t	f_files;		
	user32_long_t	f_ffree;		
	fsid_t		f_fsid;			
	uid_t		f_owner;		
	short		f_reserved1;	
	short		f_type;			
    user32_long_t	f_flags;		
	user32_long_t f_reserved2[2];	
	char		f_fstypename[MFSNAMELEN]; 
	char		f_mntonname[MNAMELEN];	
	char		f_mntfromname[MNAMELEN];
	char		f_reserved3;	
	user32_long_t	f_reserved4[4];	
};

#define LOWPRI_MAX_NUM_DEV 64

__BEGIN_DECLS

extern uint32_t mount_generation;
extern TAILQ_HEAD(mntlist, mount) mountlist;
void mount_list_lock(void);
void mount_list_unlock(void);
void mount_lock_init(mount_t);
void mount_lock_destroy(mount_t);
void mount_lock(mount_t);
void mount_lock_spin(mount_t);
void mount_unlock(mount_t);
void mount_lock_renames(mount_t);
void mount_unlock_renames(mount_t);
void mount_ref(mount_t, int);
void mount_drop(mount_t, int);
int  mount_refdrain(mount_t);

errno_t vfs_rootmountalloc(const char *, const char *, mount_t *mpp);

int	vfs_mountroot(void);
void	vfs_unmountall(void);
int	safedounmount(struct mount *, int, vfs_context_t);
int	dounmount(struct mount *, int, int, vfs_context_t);

void  mount_dropcrossref(mount_t, vnode_t, int);
mount_t mount_lookupby_volfsid(int, int);
mount_t mount_list_lookupby_fsid(fsid_t *, int, int);
int  mount_list_add(mount_t);
void mount_list_remove(mount_t);
int  mount_iterref(mount_t, int);
int  mount_isdrained(mount_t, int);
void mount_iterdrop(mount_t);
void mount_iterdrain(mount_t);
void mount_iterreset(mount_t);

#ifdef BSD_KERNEL_PRIVATE
void mount_set_noreaddirext (mount_t);
#endif

#define KERNEL_MOUNT_NOAUTH		0x01 
#define KERNEL_MOUNT_PERMIT_UNMOUNT	0x02 
#if NFSCLIENT

int kernel_mount(char *, vnode_t, vnode_t, const char *, void *, size_t, int, uint32_t, vfs_context_t);
boolean_t vfs_iskernelmount(mount_t);
#endif

int  throttle_get_io_policy(struct uthread **ut);
int  throttle_io_will_be_throttled(int lowpri_window_msecs, mount_t mp);
void throttle_info_update_by_mount(mount_t mp);
void unthrottle_thread(uthread_t);

extern int num_trailing_0(uint64_t n);

__END_DECLS

#endif 
