

#ifndef	_SYS_PARAM_H_
#define _SYS_PARAM_H_

#define	BSD	199506		
#define BSD4_3	1
#define BSD4_4	1

#define NeXTBSD	1995064		
#define NeXTBSD4_0 0		

#include <sys/_types.h>

#ifndef NULL
#define	NULL	__DARWIN_NULL
#endif 

#ifndef LOCORE
#include <sys/types.h>
#endif

#include <sys/syslimits.h>

#define	MAXCOMLEN	16		
#define	MAXINTERP	64		
#define	MAXLOGNAME	255		
#define	MAXUPRC		CHILD_MAX	
#define	NCARGS		ARG_MAX		
#define	NGROUPS		NGROUPS_MAX	
#define	NOFILE		256		
#define	NOGROUP		65535		
#define MAXHOSTNAMELEN	256		
#define MAXDOMNAMELEN	256		

#include <machine/param.h>

#ifdef KERNEL
#include <machine/limits.h>
#include <sys/cdefs.h>
#include <sys/errno.h>
#include <sys/time.h>
#include <sys/resource.h>
#include <sys/ucred.h>
#include <sys/uio.h>
#else
#include <limits.h>
#endif

#include <sys/signal.h>

#define	PSWP	0
#define	PVM	4
#define	PINOD	8
#define	PRIBIO	16
#define	PVFS	20
#define	PZERO	22		
#define	PSOCK	24
#define	PWAIT	32
#define	PLOCK	36
#define	PPAUSE	40
#define	PUSER	50
#define	MAXPRI	127		

#define	PRIMASK	0x0ff
#define	PCATCH	0x100		
#define PTTYBLOCK 0x200		
#define PDROP	0x400		
#define PSPIN	0x800		

#define	NBPW	sizeof(int)	

#define	CMASK	022		
#define	NODEV	(dev_t)(-1)	

#define	CLBYTES		(CLSIZE*NBPG)
#define	CLOFSET		(CLSIZE*NBPG-1)	
#define	claligned(x)	((((int)(x))&CLOFSET)==0)
#define	CLOFF		CLOFSET
#define	CLSHIFT		(PGSHIFT+CLSIZELOG2)

#if CLSIZE==1
#define	clbase(i)	(i)
#define	clrnd(i)	(i)
#else

#define	clbase(i)	((i) &~ (CLSIZE-1))

#define	clrnd(i)	(((i) + (CLSIZE-1)) &~ (CLSIZE-1))
#endif

#define	CBLOCK	64		
#define CBQSIZE	(CBLOCK/NBBY)	
				
#define	CBSIZE	(CBLOCK - sizeof(struct cblock *) - CBQSIZE)
#define	CROUND	(CBLOCK - 1)	

#define	MAXBSIZE	(256 * 4096)
#define MAXPHYSIO	MAXPHYS
#define MAXFRAG 	8

#define	MAXPHYSIO_WIRED	(16 * 1024 * 1024)

#define	MAXPATHLEN	PATH_MAX
#define MAXSYMLINKS	32

#define	setbit(a,i)	(((char *)(a))[(i)/NBBY] |= 1<<((i)%NBBY))
#define	clrbit(a,i)	(((char *)(a))[(i)/NBBY] &= ~(1<<((i)%NBBY)))
#define	isset(a,i)	(((char *)(a))[(i)/NBBY] & (1<<((i)%NBBY)))
#define	isclr(a,i)	((((char *)(a))[(i)/NBBY] & (1<<((i)%NBBY))) == 0)

#ifndef howmany
#define	howmany(x, y)	((((x) % (y)) == 0) ? ((x) / (y)) : (((x) / (y)) + 1))
#endif
#define	roundup(x, y)	((((x)+((y)-1))/(y))*(y))
#define powerof2(x)	((((x)-1)&(x))==0)

#ifndef MIN
#define	MIN(a,b) (((a)<(b))?(a):(b))
#endif 
#ifndef MAX
#define	MAX(a,b) (((a)>(b))?(a):(b))
#endif	

#define MINBUCKET	4		
#define MAXALLOCSAVE	(2 * CLBYTES)

#define	FSHIFT	11		
#define FSCALE	(1<<FSHIFT)

#endif	
