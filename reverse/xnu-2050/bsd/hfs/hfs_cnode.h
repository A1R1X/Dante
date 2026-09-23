

#ifndef _HFS_CNODE_H_
#define _HFS_CNODE_H_

#include <sys/appleapiopts.h>

#ifdef KERNEL
#ifdef __APPLE_API_PRIVATE
#include <sys/types.h>
#include <sys/queue.h>
#include <sys/stat.h>
#include <sys/vnode.h>
#include <sys/quota.h>

#include <kern/locks.h>

#include <hfs/hfs_catalog.h>
#include <hfs/rangelist.h>
#if HFS_COMPRESSION
#include <sys/decmpfs.h>
#endif
#if CONFIG_PROTECT
#include <sys/cprotect.h>
#endif

struct filefork {
	struct cnode   *ff_cp;               
	struct rl_head  ff_invalidranges;    
	union {
	   void        *ffu_sysfileinfo;     
	   char        *ffu_symlinkptr;      
	} ff_union;
	struct cat_fork ff_data;             
};
typedef struct filefork filefork_t;

#define HFS_TEMPLOOKUP_NAMELEN 32

struct cat_lookup_buffer {
	struct cat_desc lookup_desc;
	struct cat_attr lookup_attr;
	struct filefork lookup_fork;
	struct componentname lookup_cn;
	char lookup_name[HFS_TEMPLOOKUP_NAMELEN]; 
};

#define ff_size          ff_data.cf_size
#define ff_new_size      ff_data.cf_new_size
#define ff_clumpsize     ff_data.cf_clump
#define ff_bytesread     ff_data.cf_bytesread
#define ff_blocks        ff_data.cf_blocks
#define ff_extents       ff_data.cf_extents
#define ff_unallocblocks ff_data.cf_vblocks

#define ff_symlinkptr    ff_union.ffu_symlinkptr
#define ff_sysfileinfo   ff_union.ffu_sysfileinfo

#define fcbEOF           ff_size
#define fcbExtents       ff_extents
#define	fcbBTCBPtr       ff_sysfileinfo

typedef u_int8_t atomicflag_t;

struct linkorigin {
	TAILQ_ENTRY(linkorigin)  lo_link;  
	void *  lo_thread;      
	cnid_t  lo_cnid;        
	cnid_t  lo_parentcnid;  
};
typedef struct linkorigin linkorigin_t;

#define MAX_CACHED_ORIGINS  10
#define MAX_CACHED_FILE_ORIGINS 8

struct cnode {
	lck_rw_t                c_rwlock;       
	void *                  c_lockowner;    
	lck_rw_t                c_truncatelock; 
	void *                  c_truncatelockowner;    
	LIST_ENTRY(cnode)	c_hash;		
	u_int32_t		c_flag;		
	u_int32_t		c_hflag;	
	struct vnode		*c_vp;		
	struct vnode		*c_rsrc_vp;	
    struct dquot		*c_dquot[MAXQUOTAS]; 
	u_int32_t		c_childhint;	 
	u_int32_t		c_dirthreadhint; 
	struct cat_desc		c_desc;		
	struct cat_attr		c_attr;		
	TAILQ_HEAD(hfs_originhead, linkorigin) c_originlist;  
	TAILQ_HEAD(hfs_hinthead, directoryhint) c_hintlist;  
  	int16_t			c_dirhinttag;	
	union {
	    int16_t     cu_dirhintcnt;          
	    int16_t     cu_syslockcount;        
	} c_union;
	u_int32_t		c_dirchangecnt; 
 	struct filefork		*c_datafork;	
	struct filefork		*c_rsrcfork;	
	atomicflag_t	c_touch_acctime;
	atomicflag_t	c_touch_chgtime;
	atomicflag_t	c_touch_modtime;
#if HFS_COMPRESSION
	decmpfs_cnode  *c_decmp;
#endif 
#if CONFIG_PROTECT
	cprotect_t		c_cpentry;	
#endif
	
};
typedef struct cnode cnode_t;

#define c_cnid		c_desc.cd_cnid
#define c_hint		c_desc.cd_hint
#define c_parentcnid	c_desc.cd_parentcnid
#define c_encoding	c_desc.cd_encoding

#define c_fileid	c_attr.ca_fileid
#define c_mode		c_attr.ca_mode
#define c_linkcount	c_attr.ca_linkcount
#define c_uid		c_attr.ca_uid
#define c_gid		c_attr.ca_gid
#define c_rdev		c_attr.ca_union1.cau_rdev
#define c_atime		c_attr.ca_atime
#define c_mtime		c_attr.ca_mtime
#define c_ctime		c_attr.ca_ctime
#define c_itime		c_attr.ca_itime
#define c_btime		c_attr.ca_btime
#define c_bsdflags		c_attr.ca_flags
#define c_finderinfo	c_attr.ca_finderinfo
#define c_blocks	c_attr.ca_union2.cau_blocks
#define c_entries	c_attr.ca_union2.cau_entries
#define c_zftimeout	c_childhint

#define c_dirhintcnt    c_union.cu_dirhintcnt
#define c_syslockcount  c_union.cu_syslockcount

#define H_ALLOC		0x00001	
#define H_ATTACH	0x00002	
#define	H_TRANSIT	0x00004	
#define H_WAITING	0x00008	

#define C_NEED_RVNODE_PUT  0x00001  
#define C_NEED_DVNODE_PUT  0x00002  
#define C_ZFWANTSYNC	   0x00004  
#define C_FROMSYNC         0x00008   

#define C_MODIFIED         0x00010  
#define C_NOEXISTS         0x00020  
#define C_DELETED          0x00040  
#define C_HARDLINK         0x00080  

#define C_FORCEUPDATE      0x00100  
#define C_HASXATTRS        0x00200  
#define C_NEG_ENTRIES      0x00400  

#define C_SSD_STATIC       0x00800  

#define C_NEED_DATA_SETSIZE  0x01000  
#define C_NEED_RSRC_SETSIZE  0x02000  
#define C_DIR_MODIFICATION   0x04000  
#define C_ALWAYS_ZEROFILL    0x08000  

#define C_RENAMED			0x10000	
#define C_NEEDS_DATEADDED	0x20000 
#define C_BACKINGSTORE		0x40000 
#define C_SWAPINPROGRESS   	0x80000	

#define ZFTIMELIMIT	(5 * 60)

enum { kFinderInvisibleMask = 1 << 14 };

#define VTOC(vp)	((struct cnode *)vnode_fsnode((vp)))

#define CTOV(cp,rsrc)	(((rsrc) && S_ISREG((cp)->c_mode)) ? \
			(cp)->c_rsrc_vp : (cp)->c_vp)

#define FTOC(fp)	((fp)->ff_cp)

#define VTOF(vp)	((vp) == VTOC((vp))->c_rsrc_vp ?	\
			 VTOC((vp))->c_rsrcfork :		\
			 VTOC((vp))->c_datafork)

#define VCTOF(vp, cp)	((vp) == (cp)->c_rsrc_vp ?	\
			 (cp)->c_rsrcfork :		\
			 (cp)->c_datafork)

#define FTOV(fp)	((fp) == FTOC(fp)->c_rsrcfork ?		\
			 FTOC(fp)->c_rsrc_vp :			\
			 FTOC(fp)->c_vp)

int hfs_checkdeleted(struct cnode *cp);

#define FORK_IS_RSRC(fp)	((fp) == FTOC(fp)->c_rsrcfork)

#define VNODE_IS_RSRC(vp)	((vp) == VTOC((vp))->c_rsrc_vp)

#if HFS_COMPRESSION

#define VTOCMP(vp) (VTOC((vp))->c_decmp)
int hfs_file_is_compressed(struct cnode *cp, int skiplock);
int hfs_uncompressed_size_of_compressed_file(struct hfsmount *hfsmp, struct vnode *vp, cnid_t fid, off_t *size, int skiplock);
int hfs_hides_rsrc(vfs_context_t ctx, struct cnode *cp, int skiplock);
int hfs_hides_xattr(vfs_context_t ctx, struct cnode *cp, const char *name, int skiplock);
#endif

#define ATIME_ONDISK_ACCURACY	300

struct hfsfid {
	u_int32_t hfsfid_cnid;	
	u_int32_t hfsfid_gen;	
};

extern int hfs_getnewvnode(struct hfsmount *hfsmp, struct vnode *dvp, struct componentname *cnp,
                           struct cat_desc *descp, int flags, struct cat_attr *attrp,
                           struct cat_fork *forkp, struct vnode **vpp, int *out_flags);

#define GNV_WANTRSRC   0x01  
#define GNV_SKIPLOCK   0x02  
#define GNV_CREATE     0x04  
#define GNV_NOCACHE	   0x08  

#define GNV_CHASH_RENAMED	0x01	
#define GNV_CAT_DELETED		0x02	
#define GNV_NEW_CNODE		0x04	
#define GNV_CAT_ATTRCHANGED	0x08	

extern void hfs_touchtimes(struct hfsmount *, struct cnode *);
extern void hfs_write_dateadded (struct cat_attr *cattrp, u_int32_t dateadded);
extern u_int32_t hfs_get_dateadded (struct cnode *cp); 

extern int  hfs_filedone(struct vnode *vp, vfs_context_t context);

extern void  hfs_chashinit(void);
extern void  hfs_chashinit_finish(struct hfsmount *hfsmp);
extern void  hfs_delete_chash(struct hfsmount *hfsmp);
extern int   hfs_chashremove(struct hfsmount *hfsmp, struct cnode *cp);
extern void  hfs_chash_abort(struct hfsmount *hfsmp, struct cnode *cp);
extern void  hfs_chash_rehash(struct hfsmount *hfsmp, struct cnode *cp1, struct cnode *cp2);
extern void  hfs_chashwakeup(struct hfsmount *hfsmp, struct cnode *cp, int flags);
extern void  hfs_chash_mark_in_transit(struct hfsmount *hfsmp, struct cnode *cp);

extern struct vnode * hfs_chash_getvnode(struct hfsmount *hfsmp, ino_t inum, int wantrsrc, 
										int skiplock, int allow_deleted);
extern struct cnode * hfs_chash_getcnode(struct hfsmount *hfsmp, ino_t inum, struct vnode **vpp, 
										 int wantrsrc, int skiplock, int *out_flags, int *hflags);
extern int hfs_chash_snoop(struct hfsmount *, ino_t, int, int (*)(const struct cat_desc *,
                            const struct cat_attr *, void *), void *);
extern int hfs_valid_cnode(struct hfsmount *hfsmp, struct vnode *dvp, struct componentname *cnp, 
							cnid_t cnid, struct cat_attr *cattr, int *error);
				
extern int hfs_chash_set_childlinkbit(struct hfsmount *hfsmp, cnid_t cnid);

enum hfslocktype  {HFS_SHARED_LOCK = 1, HFS_EXCLUSIVE_LOCK = 2, HFS_FORCE_LOCK = 3, HFS_RECURSE_TRUNCLOCK = 4};
#define HFS_SHARED_OWNER  (void *)0xffffffff

int hfs_lock(struct cnode *, enum hfslocktype);
int hfs_lockpair(struct cnode *, struct cnode *, enum hfslocktype);
int hfs_lockfour(struct cnode *, struct cnode *, struct cnode *, struct cnode *,
                        enum hfslocktype, struct cnode **);

void hfs_unlock(struct cnode *);
void hfs_unlockpair(struct cnode *, struct cnode *);
void hfs_unlockfour(struct cnode *, struct cnode *, struct cnode *, struct cnode *);

void hfs_lock_truncate(struct cnode *, enum hfslocktype);
void hfs_unlock_truncate(struct cnode *, int been_recursed);

int hfs_try_trunclock(struct cnode *, enum hfslocktype);

#endif 
#endif 

#endif 
