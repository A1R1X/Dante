

#ifndef _MACH_TYPES_H_
#define _MACH_TYPES_H_

#include "libsa/machine/types.h"

#ifndef	_SIZE_T
#define _SIZE_T
typedef unsigned long	size_t;
#endif	

typedef	unsigned char	u_char;		
typedef	unsigned short	u_short;	
typedef	unsigned int	u_int;		
typedef	unsigned long	u_long;		

typedef struct _quad_ {
	unsigned int	val[2];		
} quad;					

typedef	char *		caddr_t;	

typedef unsigned int	daddr_t;	
#if 0 
typedef	unsigned int	off_t;		
#endif

#define	major(i)	(((i) >> 8) & 0xFF)
#define	minor(i)	((i) & 0xFF)
#define	makedev(i,j)	((((i) & 0xFF) << 8) | ((j) & 0xFF))

#ifndef	NULL
#define	NULL		((void *) 0)	
#endif

typedef	unsigned char	uchar_t;
typedef	unsigned short	ushort_t;
typedef	unsigned int	uint_t;
typedef unsigned long	ulong_t;
typedef	volatile unsigned char	vuchar_t;
typedef	volatile unsigned short	vushort_t;
typedef	volatile unsigned int	vuint_t;
typedef volatile unsigned long	vulong_t;

#if __GNUC__ >= 3
#define __deprecated __attribute__((deprecated))
#else
#define __deprecated 
#endif

#endif	
