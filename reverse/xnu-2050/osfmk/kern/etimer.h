

#ifdef	KERNEL_PRIVATE

#ifndef _KERN_ETIMER_H_
#define _KERN_ETIMER_H_

#define EndOfAllTime	0xFFFFFFFFFFFFFFFFULL

typedef	void (*etimer_intr_t)(int, uint64_t);

extern int setTimerReq(void);
extern void etimer_intr(int inuser, uint64_t iaddr);

extern void etimer_set_deadline(uint64_t deadline);
#if defined(i386) || defined(x86_64)
extern uint64_t setPop(uint64_t time);
#else
extern int setPop(uint64_t time);
#endif

extern void etimer_resync_deadlines(void);

extern uint32_t etimer_queue_migrate(int target_cpu);

#define DECR_TRAP_LATENCY	MACHDBG_CODE(DBG_MACH_EXCP_DECI, 0)
#define DECR_SET_DEADLINE	MACHDBG_CODE(DBG_MACH_EXCP_DECI, 1)
#define DECR_TIMER_CALLOUT	MACHDBG_CODE(DBG_MACH_EXCP_DECI, 2)
#define DECR_PM_DEADLINE	MACHDBG_CODE(DBG_MACH_EXCP_DECI, 3)
#define DECR_TIMER_MIGRATE	MACHDBG_CODE(DBG_MACH_EXCP_DECI, 4)
#define DECR_RDHPET		MACHDBG_CODE(DBG_MACH_EXCP_DECI, 5)
#define DECR_SET_TSC_DEADLINE	MACHDBG_CODE(DBG_MACH_EXCP_DECI, 6)

#endif 

#endif	
