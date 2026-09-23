

#ifndef _SYS_GMON_H_
#define _SYS_GMON_H_
#include <stdint.h>

struct gmonhdr {
	uint32_t lpc;		
	uint32_t hpc;		
	uint32_t ncnt;		
	int32_t version;	
	int32_t profrate;	
	int32_t spare[3];	
};
#define GMONVERSION	0x00051879

struct gmonhdr_64 {
	uint64_t lpc;		
	uint64_t hpc;		
	uint32_t ncnt;		
	int32_t version;	
	int32_t profrate;	
	int32_t spare[3];	
};

typedef struct
#ifndef __LP64__
        gmonhdr
#else
        gmonhdr_64
#endif
gmonhdr_t;

#define	HISTCOUNTER	unsigned short

#define	HISTFRACTION	2

#define	HASHFRACTION	2

#define ARCDENSITY	2
#define MINARCS		50
#define MAXARCS		((1 << (8 * sizeof(HISTCOUNTER))) - 2)

struct tostruct {
	uint32_t	selfpc;
	int32_t		count;
	uint16_t	link;
	uint16_t	order;
};

struct tostruct_64 {
	uint64_t	selfpc;
	int32_t		count;
	uint16_t	link;
	uint16_t	order;
};

typedef struct
#ifndef __LP64__
        tostruct
#else
        tostruct_64
#endif
tostruct_t;

struct rawarc {
	uint32_t	raw_frompc;
	uint32_t	raw_selfpc;
	int32_t		raw_count;
};

struct rawarc_64 {
	uint64_t	raw_frompc;
	uint64_t	raw_selfpc;
	int32_t		raw_count;
};

typedef struct
#ifndef __LP64__
        rawarc
#else
        rawarc_64
#endif
rawarc_t;

#define ROUNDDOWN(x,y)	(((x)/(y))*(y))
#define ROUNDUP(x,y)	((((x)+(y)-1)/(y))*(y))

struct gmonparam {
	int		state;
	u_short		*kcount;
	u_long		kcountsize;
	u_short		*froms;
	u_long		fromssize;
	tostruct_t	*tos;
	u_long		tossize;
	long		tolimit;
	u_long		lowpc;
	u_long		highpc;
	u_long		textsize;
	u_long		hashfraction;
};
extern struct gmonparam _gmonparam;

#define	GMON_PROF_ON	0
#define	GMON_PROF_BUSY	1
#define	GMON_PROF_ERROR	2
#define	GMON_PROF_OFF	3

#define	GPROF_STATE	0	
#define	GPROF_COUNT	1	
#define	GPROF_FROMS	2	
#define	GPROF_TOS	3	
#define	GPROF_GMONPARAM	4	

#ifdef GPROF
#ifdef XNU_KERNEL_PRIVATE

void kmstartup(void);
void cfreemem(caddr_t, int);  
void mcount(uintptr_t, uintptr_t);

#endif 
#endif 

#define GMON_MAGIC 0xbeefbabe
#define GMON_MAGIC_64 0xbeefbabf
typedef struct gmon_data {
    uint32_t type; 
    uint32_t size; 
} gmon_data_t;

#define GMONTYPE_SAMPLES	1

#define GMONTYPE_RAWARCS	2

#define GMONTYPE_ARCS_ORDERS	3
struct rawarc_order {
    uint32_t	raw_frompc;
    uint32_t	raw_selfpc;
    uint32_t	raw_count;
    uint32_t	raw_order;

}; struct rawarc_order_64 {
    uint64_t	raw_frompc;
    uint64_t	raw_selfpc;
    uint32_t	raw_count;
    uint32_t	raw_order;
};

typedef struct
#ifndef __LP64__
        rawarc_order
#else
        rawarc_order_64
#endif
rawarc_order_t;

#define GMONTYPE_DYLD_STATE     4

#define GMONTYPE_DYLD2_STATE     5

#endif 
