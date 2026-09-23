

#ifndef	_KERN_TASK_SWAP_H_
#define	_KERN_TASK_SWAP_H_

#include <kern/host.h>

#define TASK_SW_UNSWAPPABLE	1	
#define TASK_SW_IN		2	
#define TASK_SW_OUT		3	
#define TASK_SW_COMING_IN	4	
#define TASK_SW_GOING_OUT	5	

#define TASK_SW_MAKE_UNSWAPPABLE	0x01	
#define TASK_SW_WANT_IN			0x02	
#define TASK_SW_ELIGIBLE		0x04	

extern void task_swapper_init(void);
extern kern_return_t task_swapin(
				task_t,		
				boolean_t);	
extern kern_return_t task_swapout(task_t );
extern void task_swapper(void);
extern void task_swap_swapout_thread(void);
extern void compute_vm_averages(void);
extern kern_return_t task_swappable(
				host_priv_t,	
				task_t,		
				boolean_t); 	
extern void task_swapout_eligible(task_t );
extern void task_swapout_ineligible(task_t );
extern void swapout_ast(void);

#endif	
