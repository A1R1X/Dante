

#include <mach/mach_types.h>
#include <mach/error.h>
#include <mach/vm_param.h>
#include <mach/boolean.h>
#include <mach/task.h>

#include <kern/kern_types.h>
#include <kern/misc_protos.h>
#include <kern/task.h>
#include <kern/kalloc.h>

#include <vm/vm_map.h>
#include <vm/vm_kern.h>

kern_return_t
task_set_emulation_vector(
	__unused task_t 		task,
	__unused int			vector_start,
	__unused emulation_vector_t	emulation_vector,
	__unused mach_msg_type_number_t	emulation_vector_count)
{
	return KERN_NOT_SUPPORTED;
}

kern_return_t
task_get_emulation_vector(
	__unused task_t			task,
	__unused int			*vector_start,		
	__unused emulation_vector_t	*emulation_vector,	
	__unused mach_msg_type_number_t	*emulation_vector_count)
{
	return KERN_NOT_SUPPORTED;
}

kern_return_t
task_set_emulation(
	__unused task_t		task,
	__unused vm_offset_t 	routine_entry_pt,
	__unused int		routine_number)
{
	return KERN_NOT_SUPPORTED;
}

