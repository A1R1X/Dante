

#ifndef _I386_CHUD_XNU_PRIVATE_H_
#define _I386_CHUD_XNU_PRIVATE_H_

#include <kern/queue.h>

#if 0
#pragma mark **** cpu timer ****
#endif

 
typedef struct {
	struct queue_entry req_entry;	
	uint32_t req_type;
	uint32_t req_code;
	volatile uint32_t req_sync;
} chudcpu_signal_request_t;

typedef struct {
	void					*cpu_chud_fn_tablep;
	timer_call_data_t		cpu_timer_call;
	uint64_t				t_deadline;
	chudxnu_cpu_timer_callback_func_t	cpu_timer_callback_fn;
	mpqueue_head_t			cpu_request_queue;
} chudcpu_data_t;

extern void chudxnu_cpu_signal_handler(void);

#endif 
