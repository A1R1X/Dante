

#ifndef	_I386_CPU_NUMBER_H_
#define	_I386_CPU_NUMBER_H_

#ifdef	KERNEL_PRIVATE

extern int	cpu_number(void);

#ifdef MACH_KERNEL_PRIVATE
#include <i386/cpu_data.h>

#define	cpu_number()	get_cpu_number()

#endif	

#endif	

#endif	

