

#ifndef _SYS_TRACE_H_
#define	_SYS_TRACE_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define	TR_BREADHIT	0	
#define	TR_BREADMISS	1	
#define	TR_BWRITE	2	
#define	TR_BREADHITRA	3	
#define	TR_BREADMISSRA	4	
#define	TR_XFODMISS	5	
#define	TR_XFODHIT	6	
#define	TR_BRELSE	7	
#define	TR_BREALLOC	8	

#define	TR_MALL		10	

#define	TR_INTRANS	20	
#define	TR_EINTRANS	21	
#define	TR_FRECLAIM	22	
#define	TR_RECLAIM	23	
#define	TR_XSFREC	24	
#define	TR_XIFREC	25	
#define	TR_WAITMEM	26	
#define	TR_EWAITMEM	27	
#define	TR_ZFOD		28	
#define	TR_EXFOD	29	
#define	TR_VRFOD	30	
#define	TR_CACHEFOD	31	
#define	TR_SWAPIN	32	
#define	TR_PGINDONE	33	
#define	TR_SWAPIO	34	

#define	TR_VADVISE	40	

#define	TR_STAMP	45	

#define	TR_NFLAGS	100	

#define	TRCSIZ		4096

#define	VTRACE		64+51

#define	VTR_DISABLE	0		
#define	VTR_ENABLE	1		
#define	VTR_VALUE	2		
#define	VTR_UALARM	3		
					
#define	VTR_STAMP	4		

#ifdef KERNEL
#if TRACE
extern struct	proc *traceproc;
extern int	tracewhich, tracebuf[TRCSIZ];
extern u_int	tracex;
extern char	traceflags[TR_NFLAGS];
#define	pack(v,b)	(((v)->v_mount->mnt_vfsstat.f_fsid.val[0])<<16)|(b)
#define	trace(a,b,c) {							\
	if (traceflags[a])						\
		trace1(a,b,c);						\
}
#else
#define	trace(a,b,c)
#endif
#endif 

#endif 

#endif 

