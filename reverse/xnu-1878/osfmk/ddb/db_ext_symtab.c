

#include <mach_kdb.h>
#include <mach_debug.h>

#include <mach/vm_map.h>
#include <mach/vm_param.h>
#include <mach/std_types.h>
#include <mach/mach_types.h>
#include <mach/host_priv_server.h>  

#if MACH_KDB && MACH_DEBUG
#include <vm/vm_map.h>
#include <vm/vm_kern.h>
#include <kern/host.h>
#include <kern/task.h>
#include <ddb/db_sym.h>
#endif

kern_return_t
host_load_symbol_table(
	__unused host_priv_t			host_priv,
	__unused task_t			task,
	__unused char *			name,
	__unused pointer_t			symtab,
	__unused mach_msg_type_number_t	symtab_count)
{
        return KERN_FAILURE;
}
