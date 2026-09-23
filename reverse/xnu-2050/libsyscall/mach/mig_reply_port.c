

#include <mach/mach.h>
#include <mach/mach_init.h>

static mach_port_t _task_reply_port = MACH_PORT_NULL;

extern mach_port_t _mig_get_reply_port(void);
extern void _mig_set_reply_port(mach_port_t port);

void
_mig_init(int init_done)
{
	if (init_done == 0) {
		_task_reply_port = mach_reply_port();
	}
}

mach_port_t
mig_get_reply_port(void)
{
	register mach_port_t port = _mig_get_reply_port();
	if (port == MACH_PORT_NULL) {
		port = mach_reply_port();
		_mig_set_reply_port(port);
	}
	return port;
}

void
mig_dealloc_reply_port(mach_port_t migport)
{
	register mach_port_t port;
	
	port = _mig_get_reply_port();
	if (port != MACH_PORT_NULL && port != _task_reply_port) {
		_mig_set_reply_port(_task_reply_port);
		(void) mach_port_mod_refs(mach_task_self(), port, MACH_PORT_RIGHT_RECEIVE, -1);
		if (migport != port) {
			(void) mach_port_deallocate(mach_task_self(), migport);
		}
		_mig_set_reply_port(MACH_PORT_NULL);
	}
}

void
mig_put_reply_port(mach_port_t reply_port)
{
}
