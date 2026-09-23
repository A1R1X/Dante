

#ifndef MACH_KERNEL
#ifdef ASSERTIONS
#define assert(cond)	\
	((void) ((cond) ? 0 : panic("%sassertion: %s", my_name, # cond)))
#endif
#ifndef ASSERTIONS
#define assert(cond) do {} while(0)
#endif
#endif

#ifndef MACH_KERNEL
#define Panic(aargh) panic("%s[%d]: %s", my_name, dp_thread_id(), aargh)
#else
#define Panic(aargh) panic("%s[KERNEL]: %s", my_name, aargh)
#endif

#define VSTATS_ACTION(l, stmt)	\
	do { VSTATS_LOCK(l); stmt; VSTATS_UNLOCK(l); } while (0)

#if	!defined(VAGUE_STATS) || (VAGUE_STATS > 0)
#define VSTATS_LOCK_DECL(name)
#define VSTATS_LOCK(l)
#define VSTATS_UNLOCK(l)
#define VSTATS_LOCK_INIT(l)
#else

extern lck_grp_t	default_pager_lck_grp;
extern lck_attr_t	default_pager_lck_attr;

#define VSTATS_LOCK_DECL(name)	struct lck_mtx_t name;
#define VSTATS_LOCK(l)		lck_mtx_lock(l)
#define VSTATS_UNLOCK(l)	lck_mtx_unlock(l)
#define VSTATS_LOCK_INIT(l)	lck_mtx_init(l, &default_pager_lck_grp, &default_pager_lck_attr )
#endif	

