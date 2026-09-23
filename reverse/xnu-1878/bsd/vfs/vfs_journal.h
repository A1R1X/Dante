

 
#ifndef _SYS_VFS_JOURNAL_H_
#define _SYS_VFS_JOURNAL_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#ifdef __APPLE_API_UNSTABLE

#include <sys/types.h>
#include <kern/locks.h>
#include <sys/disk.h>

typedef struct _blk_info {
    int32_t    bsize;
    union {
	int32_t    cksum;
	uint32_t   sequence_num;
    } b;
} _blk_info;

typedef struct block_info {
    off_t       bnum;                
    union {
	_blk_info   bi;
	struct buf *bp;
    } u;
} __attribute__((__packed__)) block_info;

typedef struct block_list_header {
    u_int16_t   max_blocks;          
    u_int16_t   num_blocks;          
    int32_t     bytes_used;          
    int32_t     checksum;            
    int32_t     flags;               
    block_info  binfo[1];            
} block_list_header;

#define BLHDR_CHECK_CHECKSUMS   0x0001
#define BLHDR_FIRST_HEADER      0x0002

struct journal;

struct jnl_trim_list {
	uint32_t	allocated_count;
	uint32_t	extent_count;
	dk_extent_t *extents;
};

typedef void (*jnl_trim_callback_t)(void *arg, uint32_t extent_count, const dk_extent_t *extents);

typedef struct transaction {
    int                  tbuffer_size;  
    char                *tbuffer;       
    block_list_header   *blhdr;         
    int                  num_blhdrs;    
    int                  total_bytes;   
    int                  num_flushed;   
    int                  num_killed;    
    off_t                journal_start; 
    off_t                journal_end;   
    struct journal      *jnl;           
    struct transaction  *next;          
    uint32_t             sequence_num;
    struct jnl_trim_list trim;
    boolean_t            delayed_header_write;
} transaction;

typedef struct journal_header {
    int32_t        magic;
    int32_t        endian;
    volatile off_t start;         
    volatile off_t end;           
    off_t          size;          
    int32_t        blhdr_size;    
    int32_t        checksum;
    int32_t        jhdr_size;     
    uint32_t       sequence_num;  
} journal_header;

#define JOURNAL_HEADER_MAGIC  0x4a4e4c78   
#define ENDIAN_MAGIC          0x12345678

#define JOURNAL_HEADER_CKSUM_SIZE  (offsetof(struct journal_header, sequence_num))

#define OLD_JOURNAL_HEADER_MAGIC  0x4a484452   

typedef struct journal {
    lck_mtx_t           jlock;             
    lck_mtx_t		flock;             
    lck_rw_t            trim_lock;         

    struct vnode       *jdev;              
    off_t               jdev_offset;       
    const char         *jdev_name;

    struct vnode       *fsdev;             
    
    void              (*flush)(void *arg); 
    void               *flush_arg;         

    int32_t             flags;
    int32_t             tbuffer_size;      
    boolean_t		flush_aborted;
    boolean_t		flushing;
    boolean_t		asyncIO;
    boolean_t		writing_header;
    boolean_t		write_header_failed;

    struct jnl_trim_list *async_trim;      
    jnl_trim_callback_t	trim_callback;
    void				*trim_callback_arg;
    
    char               *header_buf;        
    int32_t             header_buf_size;
    journal_header     *jhdr;              

    uint32_t		saved_sequence_num;
    uint32_t		sequence_num;

    off_t               max_read_size;
    off_t               max_write_size;

    transaction        *cur_tr;            
    transaction        *completed_trs;     
    transaction        *active_tr;         
    int32_t             nested_count;      
    void               *owner;             

    transaction        *tr_freeme;         

    volatile off_t      active_start;      
    lck_mtx_t           old_start_lock;    
    volatile off_t      old_start[16];     

    int                 last_flush_err;    
} journal;

#define JOURNAL_CLOSE_PENDING     0x00010000
#define JOURNAL_INVALID           0x00020000
#define JOURNAL_FLUSHCACHE_ERR    0x00040000   
#define JOURNAL_NEED_SWAP         0x00080000   
#define JOURNAL_DO_FUA_WRITES     0x00100000   
#define JOURNAL_USE_UNMAP         0x00200000   

#define JOURNAL_OPTION_FLAGS_MASK 0x0000ffff

__BEGIN_DECLS

void      journal_init(void) __attribute__((section("__TEXT, initcode")));

journal *journal_create(struct vnode *jvp,
						off_t         offset,
						off_t         journal_size,
						struct vnode *fsvp,
						size_t        min_fs_block_size,
						int32_t       flags,
						int32_t       tbuffer_size,
						void        (*flush)(void *arg),
						void         *arg);

journal  *journal_open(struct vnode *jvp,
					   off_t         offset,
					   off_t         journal_size,
					   struct vnode *fsvp,
					   size_t        min_fs_block_size,
					   int32_t       flags,
					   int32_t       tbuffer_size,
					   void        (*flush)(void *arg),
					   void         *arg);

int journal_is_clean(struct vnode *jvp,
		     off_t         offset,
		     off_t         journal_size,
		     struct vnode *fsvp,
                     size_t        min_fs_block_size);

void      journal_close(journal *journalp);

#define JOURNAL_NO_GROUP_COMMIT   0x00000001
#define JOURNAL_RESET             0x00000002

int   journal_start_transaction(journal *jnl);
int   journal_modify_block_start(journal *jnl, struct buf *bp);
int   journal_modify_block_abort(journal *jnl, struct buf *bp);
int   journal_modify_block_end(journal *jnl, struct buf *bp, void (*func)(struct buf *bp, void *arg), void *arg);
int   journal_kill_block(journal *jnl, struct buf *bp);
#ifdef BSD_KERNEL_PRIVATE
int   journal_trim_add_extent(journal *jnl, uint64_t offset, uint64_t length);
int   journal_trim_remove_extent(journal *jnl, uint64_t offset, uint64_t length);
void  journal_trim_set_callback(journal *jnl, jnl_trim_callback_t callback, void *arg);
#endif
int   journal_end_transaction(journal *jnl);

int   journal_active(journal *jnl);
int   journal_flush(journal *jnl, boolean_t wait_for_IO);
void *journal_owner(journal *jnl);    
int   journal_uses_fua(journal *jnl);

int journal_relocate(journal *jnl, off_t offset, off_t journal_size, int32_t tbuffer_size,
	errno_t (*callback)(void *), void *callback_arg);

__END_DECLS

#endif 
#endif 
