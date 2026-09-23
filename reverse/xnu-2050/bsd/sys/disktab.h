

#ifndef	_SYS_DISKTAB_
#define	_SYS_DISKTAB_

#include <sys/appleapiopts.h>

#ifdef	__APPLE_API_OBSOLETE

#ifndef KERNEL
#define	DISKTAB		"/etc/disktab"
#endif	

#define	MAXDNMLEN	24	
#define	MAXMPTLEN	16	
#define	MAXFSTLEN	8	
#define	MAXTYPLEN	24	
#define	NBOOTS		2	
#define	MAXBFLEN 	24	
#define	MAXHNLEN 	32	
#define	NPART		8	

typedef struct partition {
	int	p_base;		
	int	p_size;		
	short	p_bsize;	
	short	p_fsize;	
	char	p_opt;		
	short	p_cpg;		
	short	p_density;	
	char	p_minfree;	
	char	p_newfs;	
	char	p_mountpt[MAXMPTLEN];
	char	p_automnt;	
	char	p_type[MAXFSTLEN];
} partition_t;

typedef struct disktab {
	char	d_name[MAXDNMLEN];	
	char	d_type[MAXTYPLEN];	
	int	d_secsize;		
	int	d_ntracks;		
	int	d_nsectors;		
	int	d_ncylinders;		
	int	d_rpm;			
	short	d_front;		
	short	d_back;			
	short	d_ngroups;		
	short	d_ag_size;		
	short	d_ag_alts;		
	short	d_ag_off;		
	int	d_boot0_blkno[NBOOTS];	
	char	d_bootfile[MAXBFLEN];	
	char	d_hostname[MAXHNLEN];	
	char	d_rootpartition;	
	char	d_rwpartition;		
	partition_t d_partitions[NPART];
} disktab_t;

#ifndef KERNEL
struct	disktab *getdiskbyname(), *getdiskbydev();
#endif	

#endif	

#endif	
