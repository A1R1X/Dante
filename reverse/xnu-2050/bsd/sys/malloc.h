

#ifndef _SYS_MALLOC_H_
#define	_SYS_MALLOC_H_

#include <sys/appleapiopts.h>

#ifdef KERNEL

#define	M_WAITOK	0x0000
#define	M_NOWAIT	0x0001
#define M_ZERO          0x0004          

#ifdef BSD_KERNEL_PRIVATE

#define KMEMSTATS 0

#define	M_FREE		0	
#define	M_MBUF		1	
#define	M_DEVBUF	2	
#define	M_SOCKET	3	
#define	M_PCB		4	
#define	M_RTABLE	5	
#define	M_HTABLE	6	
#define	M_FTABLE	7	
#define	M_ZOMBIE	8	
#define	M_IFADDR	9	
#define	M_SOOPTS	10	
#define	M_SONAME	11	
#define	M_NAMEI		12	
#define	M_GPROF		13	
#define	M_IOCTLOPS	14	
#define	M_MAPMEM	15	
#define	M_CRED		16	
#define	M_PGRP		17	
#define	M_SESSION	18	
#define	M_IOV32		19	
#define	M_MOUNT		20	
#define	M_FHANDLE	21	
#define	M_NFSREQ	22	
#define	M_NFSMNT	23	
#define	M_NFSNODE	24	
#define	M_VNODE		25	
#define	M_CACHE		26	
#define	M_DQUOT		27	
#define	M_UFSMNT	28	
#define	M_SHM		29	
#define	M_PLIMIT	30	
#define	M_SIGACTS	31	
#define	M_VMOBJ		32	
#define	M_VMOBJHASH	33	
#define	M_VMPMAP	34	
#define	M_VMPVENT	35	
#define	M_VMPAGER	36	
#define	M_VMPGDATA	37	
#define	M_FILEPROC	38	
#define	M_FILEDESC	39	
#define	M_LOCKF		40	
#define	M_PROC		41	
#define	M_PSTATS	42	
#define	M_SEGMENT	43	
#define	M_LFSNODE	44	
#define	M_FFSNODE	45	
#define	M_MFSNODE	46	
#define	M_NQLEASE	47	
#define	M_NQMHOST	48	
#define	M_NETADDR	49	
#define	M_NFSSVC	50	
#define	M_NFSUID	51	
#define	M_NFSD		52	
#define	M_IPMOPTS	53	
#define	M_IPMADDR	54	
#define	M_IFMADDR	55	
#define	M_MRTABLE	56	
#define	M_ISOFSMNT	57	
#define	M_ISOFSNODE	58	
#define	M_NFSRVDESC	59	
#define	M_NFSDIROFF	60	
#define	M_NFSBIGFH	61	
#define	M_MSDOSFSMNT	62	
#define	M_MSDOSFSFAT	63	
#define	M_MSDOSFSNODE	64	
#define	M_TTYS		65	
#define	M_EXEC		66	
#define	M_MISCFSMNT	67	
#define	M_MISCFSNODE	68	
#define	M_ADOSFSMNT	69	
#define	M_ADOSFSNODE	70	
#define	M_ANODE		71	
#define	M_BUFHDR	72	
#define	M_OFILETABL	73	
#define	M_MCLUST	74	
#define	M_HFSMNT	75	
#define	M_HFSNODE	76	
#define	M_HFSFORK	77	
#define M_ZFSMNT	78	
#define	M_ZFSNODE	79	
#define	M_TEMP		80	
#define	M_SECA		81	
#define M_DEVFS		82
#define M_IPFW		83	
#define M_UDFNODE	84	
#define M_UDFMNT	85	
#define M_IP6NDP	86	
#define M_IP6OPT	87	
#define M_IP6MISC	88	
#define M_TSEGQ		89	
#define M_IGMP		90
#define M_JNL_JNL   91  
#define M_JNL_TR    92   
#define	M_SPECINFO	93	
#define M_KQUEUE	94	
#define	M_HFSDIRHINT	95	
#define M_CLRDAHEAD	96	
#define M_CLWRBEHIND	97	
#define	M_IOV64		98	
#define M_FILEGLOB	99	
#define M_KAUTH		100	
#define M_DUMMYNET	101	
#if CONFIG_VFS_FUNNEL
#define M_UNSAFEFS	102	
#endif 
#define M_MACPIPELABEL	103	
#define M_MACTEMP	104	
#define M_SBUF		105	
#define M_EXTATTR	106	
#define M_LCTX		107	

#if HFS_COMPRESSION
#define M_DECMPFS_CNODE	109	
#endif 
#define M_INMFILTER	110	
#define M_IPMSOURCE	111	
#define	M_IN6MFILTER	112	
#define	M_IP6MOPTS	113	
#define	M_IP6MSOURCE	114	

#define	M_LAST		115	

#else 

#define	M_RTABLE	5	
#define	M_IFADDR	9	
#define	M_LOCKF		40	 
#define	M_TEMP		80	
#define	M_HFSMNT	75	
#define M_KAUTH		100	
#define	M_SONAME	11	
#define	M_PCB		4	
#define M_UDFNODE	84	
#define M_UDFMNT	85	

#endif 

#ifdef BSD_KERNEL_PRIVATE

#if KMEMSTATS
struct kmemstats {
	long	ks_inuse;	

	long	ks_calls;	
	long 	ks_memuse;	
	u_short	ks_limblocks;	
	u_short	ks_mapblocks;	
	long	ks_maxused;	
	long	ks_limit;	
	long	ks_size;	
	long	ks_spare;
};

extern struct kmemstats kmemstats[];
#endif 

#endif 

#define	MALLOC(space, cast, size, type, flags) \
	(space) = (cast)_MALLOC(size, type, flags)

#define FREE(addr, type) \
	_FREE((void *)addr, type)

#define	REALLOC(space, cast, addr, size, type, flags) \
	(space) = (cast)_REALLOC(addr, size, type, flags)

#define MALLOC_ZONE(space, cast, size, type, flags) \
	(space) = (cast)_MALLOC_ZONE(size, type, flags)

#define FREE_ZONE(addr, size, type) \
	_FREE_ZONE((void *)addr, size, type)

extern void	*_MALLOC(
			size_t		size,
			int		type,
			int		flags);

extern void	_FREE(
			void		*addr,
			int		type);

extern void	*_REALLOC(
			void		*addr,
			size_t		size,
			int		type,
			int		flags);

extern void	*_MALLOC_ZONE(
			size_t		size,
			int		type,
			int		flags);

extern void	_FREE_ZONE(
			void		*elem,
			size_t		size,
			int		type);

#endif	

#endif	
