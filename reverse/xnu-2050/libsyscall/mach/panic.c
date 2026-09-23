

#include <mach/mach.h>
#include <mach/mach_host.h>

#include "abort.h"
#include "string.h"

int write(int fd, const char* cbuf, int nbyte);

static mach_port_t master_host_port;

void
panic_init(mach_port_t port)
{
	master_host_port = port;
}

void
panic(const char *s, ...)
{
	char buffer[1024];
	int len = _mach_snprintf(buffer, sizeof(buffer), "panic: %s\n", s);
	write(__STDERR_FILENO, buffer, len+1);
	
#define RB_DEBUGGER	0x1000	
	(void) host_reboot(master_host_port, RB_DEBUGGER);

	
	abort();
}
