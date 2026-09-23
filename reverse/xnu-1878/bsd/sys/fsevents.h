

#ifndef FSEVENT_H
#define FSEVENT_H 1

#define FSE_INVALID             -1
#define FSE_CREATE_FILE          0
#define FSE_DELETE               1
#define FSE_STAT_CHANGED         2
#define FSE_RENAME               3
#define FSE_CONTENT_MODIFIED     4
#define FSE_EXCHANGE             5
#define FSE_FINDER_INFO_CHANGED  6
#define FSE_CREATE_DIR           7
#define FSE_CHOWN                8
#define FSE_XATTR_MODIFIED       9
#define FSE_XATTR_REMOVED       10

#define FSE_MAX_EVENTS          11
#define FSE_ALL_EVENTS         998

#define FSE_EVENTS_DROPPED     999

#define FSE_TYPE_MASK          0x0fff
#define FSE_FLAG_MASK          0xf000
#define FSE_FLAG_SHIFT         12
#define FSE_GET_FLAGS(type)    (((type) >> 12) & 0x000f)

#define FSE_COMBINED_EVENTS          0x0001
#define FSE_CONTAINS_DROPPED_EVENTS  0x0002

#define FSE_IGNORE    0
#define FSE_REPORT    1
#define FSE_ASK       2    

#define FSE_ARG_VNODE    0x0001   
#define FSE_ARG_STRING   0x0002   
#define FSE_ARG_PATH     0x0003   
#define FSE_ARG_INT32    0x0004   
#define FSE_ARG_INT64    0x0005   
#define FSE_ARG_RAW      0x0006   
#define FSE_ARG_INO      0x0007   
#define FSE_ARG_UID      0x0008   
#define FSE_ARG_DEV      0x0009   
#define FSE_ARG_MODE     0x000a   
#define FSE_ARG_GID      0x000b   
#define FSE_ARG_FINFO    0x000c   
#define FSE_ARG_DONE     0xb33f   

#define FSE_MAX_ARGS     12

#define FSE_MODE_HLINK         (1 << 31)    
#define FSE_MODE_LAST_HLINK    (1 << 30)    
#define FSE_REMOTE_DIR_EVENT   (1 << 29)    
#define FSE_TRUNCATED_PATH     (1 << 28)    

#if __LP64__
typedef struct fsevent_clone_args {
    int8_t  *event_list;
    int32_t  num_events;
    int32_t  event_queue_depth;
    int32_t *fd;
} fsevent_clone_args;
#else
typedef struct fsevent_clone_args {
    int8_t  *event_list;
    int32_t  pad1;
    int32_t  num_events;
    int32_t  event_queue_depth;
    int32_t *fd;
    int32_t  pad2;
} fsevent_clone_args;
#endif

#define	FSEVENTS_CLONE		_IOW('s', 1, fsevent_clone_args)

#if __LP64__
#pragma pack(push, 4)
typedef struct fsevent_dev_filter_args {
    uint32_t  num_devices;
    dev_t    *devices;
} fsevent_dev_filter_args;
#pragma pack(pop)
#else
typedef struct fsevent_dev_filter_args {
    uint32_t  num_devices;
    dev_t    *devices;
    int32_t   pad1;
} fsevent_dev_filter_args;
#endif

#define	FSEVENTS_DEVICE_FILTER		_IOW('s', 100, fsevent_dev_filter_args)
#define	FSEVENTS_WANT_COMPACT_EVENTS	_IO('s', 101)
#define	FSEVENTS_WANT_EXTENDED_INFO	_IO('s', 102)
#define	FSEVENTS_GET_CURRENT_ID		_IOR('s', 103, uint64_t)

#ifdef KERNEL

void fsevents_init(void);
int  need_fsevent(int type, vnode_t vp);
int  add_fsevent(int type, vfs_context_t, ...);
void fsevent_unmount(struct mount *mp);
struct vnode_attr;
void create_fsevent_from_kevent(vnode_t vp, uint32_t kevents, struct vnode_attr *vap);

typedef struct fse_info {
    ino64_t    ino;
    dev_t      dev;
    int32_t    mode;   
    uid_t      uid;
    gid_t      gid;
    uint64_t   nlink;  
} fse_info;

int   get_fse_info(struct vnode *vp, fse_info *fse, vfs_context_t ctx);
int   vnode_get_fse_info_from_vap(vnode_t vp, fse_info *fse, struct vnode_attr *vap);

char *get_pathbuff(void);
void  release_pathbuff(char *path);

#endif 

#endif 
