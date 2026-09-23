

#include <mach/mach.h>
#include <mach/mach_init.h>

extern void (*_libc_set_errno)(int);

static mach_port_t (*_libc_get_reply_port)(void);
static void (*_libc_set_reply_port)(mach_port_t);

void
_mig_reply_port_callbacks(mach_port_t (*get)(void), void (*set)(mach_port_t))
{
	_libc_get_reply_port = get;
	_libc_set_reply_port = set;
}

mach_port_t _mig_get_reply_port(void) __attribute__((visibility("hidden")));
mach_port_t
_mig_get_reply_port()
{
	return _libc_get_reply_port();
}

void _mig_set_reply_port(mach_port_t port) __attribute__((visibility("hidden")));
void
_mig_set_reply_port(mach_port_t port)
{
	_libc_set_reply_port(port);
}

void cthread_set_errno_self(int errno) __attribute__((visibility("hidden")));
void
cthread_set_errno_self(int errno)
{
	_libc_set_errno(errno);
}

void _pthread_set_self(void* ptr) __attribute__((visibility("hidden")));
void
_pthread_set_self(void* ptr) {}
