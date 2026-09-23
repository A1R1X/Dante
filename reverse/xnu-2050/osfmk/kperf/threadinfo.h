

#ifndef __AP_THREADINFO_H__
#define __AP_THREADINFO_H__

struct threadinfo
{
	uint64_t pid;
	uint64_t tid;
	uint64_t dq_addr;
	uint64_t runmode;
};

#define CHUD_MAXPCOMM 16  
struct tinfo_ex
{
	char p_comm[CHUD_MAXPCOMM+1]; 
};

struct kperf_context;
extern void kperf_threadinfo_sample(struct threadinfo *ti, struct kperf_context *);
extern void kperf_threadinfo_log(struct threadinfo *ti);

extern void kperf_threadinfo_extra_sample(struct tinfo_ex *, struct kperf_context *);
extern int kperf_threadinfo_extra_pend(struct kperf_context *);
extern void kperf_threadinfo_extra_log(struct tinfo_ex *);

#endif 
