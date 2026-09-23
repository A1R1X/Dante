

#ifdef	XNU_KERNEL_PRIVATE

#ifndef	_KERN_MACH_PARAM_H_
#define _KERN_MACH_PARAM_H_

extern int thread_max, task_threadmax, task_max;

#define THREAD_CHUNK	64		
#define TASK_CHUNK		64		

#define PORT_MAX	((task_max * 3 + thread_max)	 \
				+ (thread_max * 2)	 \
				+ 40000)		
					

#define SET_MAX		(task_max + (thread_max * 2) + 200)
					

#define	ITE_MAX		(1 << 16)	

#define	SPACE_MAX	(task_max + 5)	

#define SEMAPHORE_MAX   (PORT_MAX >> 1)	

#endif	

#endif	
