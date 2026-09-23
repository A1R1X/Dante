

#ifndef _PROFILE_MD_H
#define _PROFILE_MD_H

#include <types.h>

typedef	long		prof_ptrint_t;
typedef	unsigned long	prof_uptrint_t;

typedef	long		prof_lock_t;	
typedef unsigned char	prof_flag_t;	

#ifdef __i386__
typedef struct prof_cnt_t {
	prof_uptrint_t	low;		
	prof_uptrint_t	high;		
} prof_cnt_t;
#else
typedef unsigned long prof_cnt_t;
#endif

#ifdef __i386__
#if defined(__GNUC__) && !defined(lint)
#define PROF_CNT_INC(cnt)					\
	__asm__("addl $1,%0; adcl $0,%1"			\
		: "=g" ((cnt).low), "=g" ((cnt).high)		\
		: "0" ((cnt).low), "1" ((cnt).high))

#define PROF_CNT_ADD(cnt,val)					\
	__asm__("addl %2,%0; adcl $0,%1"			\
		: "=g,r" ((cnt).low), "=g,r" ((cnt).high)	\
		: "r,g" ((unsigned long)(val)),			\
		"0,0" ((cnt).low), "1,1" ((cnt).high))

#define PROF_CNT_LADD(cnt,val)					\
	__asm__("addl %2,%0; adcl %3,%1"			\
		: "=g,r" ((cnt).low), "=g,r" ((cnt).high)	\
		: "r,g" ((val).low), "r,g" ((val).high),	\
		"0,0" ((cnt).low), "1,1" ((cnt).high))

#define PROF_CNT_SUB(cnt,val)					\
	__asm__("subl %2,%0; sbbl $0,%1"			\
		: "=g,r" ((cnt).low), "=g,r" ((cnt).high)	\
		: "r,g" ((unsigned long)(val)),			\
		"0,0" ((cnt).low), "1,1" ((cnt).high))

#define PROF_CNT_LSUB(cnt,val)					\
	__asm__("subl %2,%0; sbbl %3,%1"			\
		: "=g,r" ((cnt).low), "=g,r" ((cnt).high)	\
		: "r,g" ((val).low), "r,g" ((val).high),	\
		"0,0" ((cnt).low), "1,1" ((cnt).high))

#else
#define PROF_CNT_INC(cnt)	((++((cnt).low) == 0) ? ++((cnt).high) : 0)
#define PROF_CNT_ADD(cnt,val)	(((((cnt).low + (val)) < (val)) ? ((cnt).high++) : 0), ((cnt).low += (val)))
#define PROF_CNT_LADD(cnt,val)	(PROF_CNT_ADD(cnt,(val).low), (cnt).high += (val).high)
#define PROF_CNT_SUB(cnt,val)	(((((cnt).low - (val)) > (cnt).low) ? ((cnt).high--) : 0), ((cnt).low -= (val)))
#define PROF_CNT_LSUB(cnt,val)	(PROF_CNT_SUB(cnt,(val).low), (cnt).high -= (val).high)
#endif
#else

#define PROF_CNT_INC(cnt)	(cnt++)
#define PROF_CNT_ADD(cnt,val)	(cnt+=val)
#define PROF_CNT_LADD(cnt,val)	(cnt+=val)
#define PROF_CNT_SUB(cnt,val)	(cnt-=val)
#define PROF_CNT_LSUB(cnt,val)	(cnt-=val)
#endif

#define PROF_ULONG_TO_CNT(cnt,val)	(((cnt).high = 0), ((cnt).low = val))
#define	PROF_CNT_OVERFLOW(cnt,high,low)	(((high) = (cnt).high), ((low) = (cnt).low))
#define PROF_CNT_TO_ULONG(cnt)		(((cnt).high == 0) ? (cnt).low : 0xffffffffu)
#define PROF_CNT_TO_LDOUBLE(cnt)	((((long double)(cnt).high) * 4294967296.0L) + (long double)(cnt).low)
#define PROF_CNT_TO_DECIMAL(buf,cnt)	_profile_cnt_to_decimal(buf, (cnt).low, (cnt).high)
#define PROF_CNT_EQ_0(cnt)		(((cnt).high | (cnt).low) == 0)
#define PROF_CNT_NE_0(cnt)		(((cnt).high | (cnt).low) != 0)
#define PROF_CNT_EQ(cnt1,cnt2)		((((cnt1).high ^ (cnt2).high) | ((cnt1).low ^ (cnt2).low)) == 0)
#define PROF_CNT_NE(cnt1,cnt2)		((((cnt1).high ^ (cnt2).high) | ((cnt1).low ^ (cnt2).low)) != 0)
#define PROF_CNT_GT(cnt1,cnt2)		(((cnt1).high > (cnt2).high) || ((cnt1).low > (cnt2).low))
#define PROF_CNT_LT(cnt1,cnt2)		(((cnt1).high < (cnt2).high) || ((cnt1).low < (cnt2).low))

#define PROF_CNT_DIGITS			24

typedef unsigned short	HISTCOUNTER;		
typedef prof_cnt_t	LHISTCOUNTER;		

#define LPROF_ULONG_TO_CNT(cnt,val)	PROF_ULONG_TO_CNT(cnt,val)
#define LPROF_CNT_INC(lp)		PROF_CNT_INC(lp)
#define LPROF_CNT_ADD(lp,val)		PROF_CNT_ADD(lp,val)
#define LPROF_CNT_LADD(lp,val)		PROF_CNT_LADD(lp,val)
#define LPROF_CNT_SUB(lp,val)		PROF_CNT_SUB(lp,val)
#define LPROF_CNT_LSUB(lp,val)		PROF_CNT_LSUB(lp,val)
#define	LPROF_CNT_OVERFLOW(lp,high,low)	PROF_CNT_OVERFLOW(lp,high,low)
#define LPROF_CNT_TO_ULONG(lp)		PROF_CNT_TO_ULONG(lp)
#define LPROF_CNT_TO_LDOUBLE(lp)	PROF_CNT_TO_LDOUBLE(lp)
#define LPROF_CNT_TO_DECIMAL(buf,cnt)	PROF_CNT_TO_DECIMAL(buf,cnt)
#define LPROF_CNT_EQ_0(cnt)		PROF_CNT_EQ_0(cnt)
#define LPROF_CNT_NE_0(cnt)		PROF_CNT_NE_0(cnt)
#define LPROF_CNT_EQ(cnt1,cnt2)		PROF_CNT_EQ(cnt1,cnt2)
#define LPROF_CNT_NE(cnt1,cnt2)		PROF_CNT_NE(cnt1,cnt2)
#define LPROF_CNT_GT(cnt1,cnt2)		PROF_CNT_GT(cnt1,cnt2)
#define LPROF_CNT_LT(cnt1,cnt2)		PROF_CNT_LT(cnt1,cnt2)
#define LPROF_CNT_DIGITS		PROF_CNT_DIGITS

#define HISTFRACTION    4

#define HASHFRACTION	HISTFRACTION

struct prof_ext {
	prof_uptrint_t	cvalue;		
	prof_uptrint_t	cncall;		
};

struct prof_int {
	struct prof_ext	prof;		
	prof_uptrint_t	overflow;	
};

struct gprof_arc {
	prof_uptrint_t	 frompc;	
	prof_uptrint_t	 selfpc;	
	prof_uptrint_t	 count;		
};

struct hasharc {
	struct hasharc	*next;		
	struct gprof_arc arc;		
	prof_uptrint_t	 overflow;	
};

#define MAX_CACHE	3		

struct gfuncs {
	struct hasharc **hash_ptr;		
	struct hasharc **unique_ptr; 		
	struct prof_int prof;			
	struct hasharc *cache_ptr[MAX_CACHE];	
};

#define MAX_BUCKETS 9			

struct profile_stats {			
	prof_uptrint_t major_version;	
	prof_uptrint_t minor_version;	
	prof_uptrint_t stats_size;	
	prof_uptrint_t profil_buckets; 	
	prof_uptrint_t my_cpu;		
	prof_uptrint_t max_cpu;		
	prof_uptrint_t prof_records;	
	prof_uptrint_t gprof_records;	
	prof_uptrint_t hash_buckets;	
	prof_uptrint_t bogus_count;	

	prof_cnt_t cnt;			
	prof_cnt_t dummy;		
	prof_cnt_t old_mcount;		
	prof_cnt_t hash_search;		
	prof_cnt_t hash_num;		
	prof_cnt_t user_ticks;		
	prof_cnt_t kernel_ticks;	
	prof_cnt_t idle_ticks;		
	prof_cnt_t overflow_ticks;	
	prof_cnt_t acontext_locked;	
	prof_cnt_t too_low;		
	prof_cnt_t too_high;		
	prof_cnt_t prof_overflow;	
	prof_cnt_t gprof_overflow;	

					
	prof_uptrint_t num_alloc  [(int)ACONTEXT_MAX];	
	prof_uptrint_t bytes_alloc[(int)ACONTEXT_MAX];	
	prof_uptrint_t num_context[(int)ACONTEXT_MAX];	
	prof_uptrint_t wasted     [(int)ACONTEXT_MAX];	
	prof_uptrint_t overhead   [(int)ACONTEXT_MAX];	

	prof_uptrint_t buckets[MAX_BUCKETS+1]; 
	prof_cnt_t     cache_hits[MAX_CACHE];  

	prof_cnt_t stats_unused[64];	
};

#define PROFILE_MAJOR_VERSION 1
#define PROFILE_MINOR_VERSION 1

struct profile_md {
	int major_version;		
	int minor_version;		
	size_t md_size;			
	struct hasharc **hash_ptr;	
	size_t hash_size;		
	prof_uptrint_t num_cache;	
	void (*save_mcount_ptr)(void);	
	void (**mcount_ptr_ptr)(void);	
	struct hasharc *dummy_ptr;	
	void *(*alloc_pages)(size_t);	
	char num_buffer[PROF_CNT_DIGITS]; 
	long md_unused[58];		
};

extern void _prof_mcount(void);
extern void _gprof_mcount(void);
extern void _dummy_mcount(void);
extern void (*_mcount_ptr)(void);

extern char *_profile_cnt_to_decimal(char *, prof_uptrint_t, prof_uptrint_t);

#endif 
