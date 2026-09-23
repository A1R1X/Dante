

#ifndef	_SYS_TYPES_H_
#define	_SYS_TYPES_H_

#ifndef	ASSEMBLER

typedef	unsigned char	u_char;		
typedef	unsigned short	u_short;	
typedef	unsigned int	u_int;		
typedef	unsigned long	u_long;		

typedef struct _quad_ {
	unsigned int	val[2];		
} quad;					

typedef	char *		caddr_t;	

typedef int		time_t;		
typedef unsigned int	daddr_t;	
#if 0 
typedef	unsigned int	off_t;		
#endif
typedef	unsigned short	dev_t;		
#define	NODEV		((dev_t)-1)	

#define	major(i)	(((i) >> 8) & 0xFF)
#define	minor(i)	((i) & 0xFF)
#define	makedev(i,j)	((((i) & 0xFF) << 8) | ((j) & 0xFF))

#define	NBBY		8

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

typedef	uchar_t		uchar;
typedef	ushort_t	ushort;
typedef	uint_t		uint;
typedef ulong_t		ulong;

#endif	

#endif	
