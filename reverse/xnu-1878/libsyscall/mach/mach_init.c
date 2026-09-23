

#include <mach/mach.h>
#include <mach/boolean.h>
#include <mach/machine/ndr_def.h>
#include <mach/mach_traps.h>
#include <mach/mach_host.h>
#include <mach/mach_init.h>
#include <mach/vm_param.h>
#include <stdbool.h>
#include "externs.h"
#include "mig_reply_port.h"

mach_port_t	mach_task_self_ = MACH_PORT_NULL;
#ifdef __i386__
mach_port_t	mach_host_self_ = MACH_PORT_NULL;
#endif

vm_size_t vm_page_size	= PAGE_SIZE;
vm_size_t vm_page_mask	= PAGE_MASK;
int vm_page_shift		= PAGE_SHIFT;

int mach_init(void);
int _mach_fork_child(void);

static int mach_init_doit(bool forkchild);

extern void _pthread_set_self(void *);
extern void cthread_set_self(void *);

kern_return_t
host_page_size(__unused host_t host, vm_size_t *out_page_size)
{
	*out_page_size = PAGE_SIZE;
	return KERN_SUCCESS;
}

int
mach_init(void)
{
	static bool mach_init_inited = false;

	if (mach_init_inited) {
		return 0;
	}
	mach_init_inited = true;
	
	return mach_init_doit(false);
}

int
_mach_fork_child(void)
{
	return mach_init_doit(true);
}

int
mach_init_doit(bool forkchild)
{
	

	mach_task_self_ = task_self_trap();
	
	

	_pthread_set_self(0);
	_mig_init(0);

#if WE_REALLY_NEED_THIS_GDB_HACK
	

	{
	task_user_data_data_t	user_data;
	mach_msg_type_number_t	user_data_count = TASK_USER_DATA_COUNT;
	  
	user_data.user_data = 0;
	(void)task_info(mach_task_self_, TASK_USER_DATA,
		(task_info_t)&user_data, &user_data_count);
#define MACH_GDB_RUN_MAGIC_NUMBER 1
#ifdef	MACH_GDB_RUN_MAGIC_NUMBER	
	

	if ((int)user_data.user_data == MACH_GDB_RUN_MAGIC_NUMBER) {
	    kern_return_t ret;
	    user_data.user_data = 0;
	    
	    ret = task_suspend(mach_task_self_);
	    if (ret != KERN_SUCCESS) {
			while (1) {
				(void)task_terminate(mach_task_self_);
			}
	    }
	}
#undef MACH_GDB_RUN_MAGIC_NUMBER  
#endif 
	}
#endif 

	return 0;
}
