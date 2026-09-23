

#ifndef	_VNODE_PAGER_
#define	_VNODE_PAGER_	1

#include <mach/kern_return.h>
#include <sys/types.h>
#include <kern/queue.h>

#ifdef	KERNEL
#include <mach/boolean.h>
#include <mach/memory_object_types.h>
#include <mach/vm_types.h>
#include <vm/vm_protos.h>
#include <vm/vm_pager.h>

typedef struct pager_file {
	queue_chain_t	pf_chain;	
	struct	vnode	*pf_vp;		
	u_int		pf_count;	
	u_char		*pf_bmap; 	
	long		pf_npgs;	
	long		pf_pfree;	
	long		pf_lowat;	
	long		pf_hipage;	
	long		pf_hint;	
	char		*pf_name;	
	boolean_t	pf_prefer;
	int		pf_index;	
	void *		pf_lock;	
} *pager_file_t;

#define	PAGER_FILE_NULL	(pager_file_t) 0

#define	MAXPAGERFILES 16

#define MAX_BACKING_STORE 100

struct bs_map {
	struct vnode    *vp;   
	void     	*bs;
};
extern struct bs_map  bs_port_table[];

#define	INDEX_NULL	0
typedef struct {
	unsigned int index:8;	
	unsigned int offset:24;	
} pf_entry;

typedef enum {
		IS_INODE,	
		IS_RNODE	
	} vpager_fstype;

typedef struct vstruct {
	boolean_t	is_device;	
	pager_file_t	vs_pf;		
	pf_entry	**vs_pmap;	
	unsigned int
		vs_swapfile:1;	
	short		vs_count;	
	int		vs_size;	
	struct vnode	*vs_vp;		
} *vnode_pager_t;

#define	VNODE_PAGER_NULL	((vnode_pager_t) 0)

#endif	

#endif	
