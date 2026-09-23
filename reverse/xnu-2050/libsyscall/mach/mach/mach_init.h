

#ifndef	_MACH_INIT_
#define	_MACH_INIT_	1

#include <mach/mach_types.h>
#include <stdarg.h>

#include <sys/cdefs.h>

__BEGIN_DECLS
extern mach_port_t mach_host_self(void);
extern mach_port_t mach_thread_self(void);
extern kern_return_t host_page_size(host_t, vm_size_t *);

extern mach_port_t	mach_task_self_;
#define	mach_task_self() mach_task_self_
#define	current_task()	mach_task_self()

__END_DECLS
#include <mach/mach_traps.h>
__BEGIN_DECLS

extern	mach_port_t	bootstrap_port;

#define	NAME_SERVER_SLOT	0
#define	ENVIRONMENT_SLOT	1
#define SERVICE_SLOT		2

#define	MACH_PORTS_SLOTS_USED	3

extern	vm_size_t	vm_page_size;
extern	vm_size_t	vm_page_mask;
extern	int		vm_page_shift;

#define trunc_page(x)	((x) & (~(vm_page_size - 1)))
#define round_page(x)	trunc_page((x) + (vm_page_size - 1))

#define mach_vm_trunc_page(x) ((mach_vm_offset_t)(x) & ~((signed)PAGE_MASK))
#define mach_vm_round_page(x) (((mach_vm_offset_t)(x) + PAGE_MASK) & ~((signed)PAGE_MASK))

extern int (*vprintf_stderr_func)(const char *format, va_list ap);

__END_DECLS

#endif	
