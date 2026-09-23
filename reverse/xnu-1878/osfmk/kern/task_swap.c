

#include <mach_assert.h>
#include <task_swapper.h>

#include <kern/spl.h>
#include <kern/lock.h>
#include <kern/queue.h>
#include <kern/host.h>
#include <kern/task.h>
#include <kern/task_swap.h>
#include <kern/thread.h>
#include <kern/host_statistics.h>
#include <kern/misc_protos.h>
#include <kern/assert.h>
#include <mach/policy.h>

#include <ipc/ipc_port.h>	

kern_return_t
task_swappable(
	host_priv_t host_priv,
	task_t task,
	__unused boolean_t make_swappable)
{
	if (host_priv == HOST_PRIV_NULL)
		return (KERN_INVALID_ARGUMENT);

	if (task == TASK_NULL)
		return (KERN_INVALID_ARGUMENT);

	

	return (KERN_SUCCESS);
}
