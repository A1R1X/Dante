

#ifndef __AP_CALLSTACK_H__
#define __AP_CALLSTACK_H__

#define MAX_CALLSTACK_FRAMES (128)

#define CALLSTACK_VALID     (1<<0)
#define CALLSTACK_DEFERRED  (1<<1)
#define CALLSTACK_64BIT     (1<<2)
#define CALLSTACK_KERNEL    (1<<3)
#define CALLSTACK_TRUNCATED (1<<4)

struct callstack
{
	uint32_t flags;
	uint32_t nframes;
	uint64_t frames[MAX_CALLSTACK_FRAMES];
};

struct kperf_context;

extern void kperf_kcallstack_sample( struct callstack *cs, struct kperf_context * );
extern void kperf_kcallstack_log( struct callstack *cs );

extern void kperf_ucallstack_sample( struct callstack *cs, struct kperf_context * );
extern int kperf_ucallstack_pend( struct kperf_context * );
extern void kperf_ucallstack_log( struct callstack *cs );

#endif 
