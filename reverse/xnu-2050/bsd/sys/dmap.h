

#ifndef _SYS_DMAP_H_
#define	_SYS_DMAP_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define	NDMAP	38		

struct dmap {
	swblk_t dm_size;	
	swblk_t dm_alloc;	
	swblk_t dm_map[NDMAP];	
};
#ifdef KERNEL
extern struct dmap zdmap;
extern int dmmin, dmmax, dmtext;
#endif

struct dblock {
	swblk_t db_base;	
	swblk_t db_size;	
};

#endif 

#endif	
