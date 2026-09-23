

#include "_libkernel_init.h"
#include "mig_reply_port.h"

void (*_libc_set_errno)(int) __attribute__((visibility("hidden")));
int* (*_libc_get_errno)(void) __attribute__((visibility("hidden")));

void* (*_dlsym)(void*, const char*) __attribute__((visibility("hidden")));

void
_libkernel_init(_libkernel_functions_t fns)
{
	
	_libc_set_errno = fns.set_errno;
	_libc_get_errno = fns.get_errno;
	
	
	_mig_reply_port_callbacks(fns.get_reply_port, fns.set_reply_port);
	
	
	_dlsym = fns.dlsym;
}
