

#ifndef _NET_SLIP_H_
#define	_NET_SLIP_H_
#include <sys/appleapiopts.h>

#define	SLIOCGUNIT	_IOR('t', 88, int)	
#define	SLIOCSKEEPAL	_IOW('t', 84, int)	
#define	SLIOCSOUTFILL	_IOW('t', 83, int)	
#define	SLIOCGKEEPAL	_IOR('t', 82, int)	
#define	SLIOCGOUTFILL	_IOR('t', 81, int)	
#define	SLIOCSUNIT	_IOW('t', 80, int)	

#define	SLIP_HDRLEN	16		

#define	SLX_DIR		0		
#define	SLX_CHDR	1		
#define	CHDR_LEN	15		

#define	SLIPDIR_IN	0		
#define	SLIPDIR_OUT	1		

#endif 
