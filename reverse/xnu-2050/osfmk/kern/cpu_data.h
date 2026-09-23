

#ifdef	XNU_KERNEL_PRIVATE

#ifndef	_KERN_CPU_DATA_H_
#define	_KERN_CPU_DATA_H_

#include <mach/mach_types.h>
#include <sys/cdefs.h>

#ifdef	MACH_KERNEL_PRIVATE

#include <machine/cpu_data.h>

#endif	

__BEGIN_DECLS

extern void		_disable_preemption(void);
extern void		_enable_preemption(void);

#define disable_preemption()			_disable_preemption()
#define enable_preemption()			_enable_preemption()

__END_DECLS

#endif	

#endif	
