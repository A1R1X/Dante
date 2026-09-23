

#ifndef NO_SYSCALL_LEGACY

#define _NONSTD_SOURCE
#include <sys/cdefs.h>

#include <sys/types.h>
#include <sys/fcntl.h>
#include <stdarg.h>

int __open_nocancel(const char *path, int flags, mode_t mode);

int
open(const char *path, int flags, ...)
{
	mode_t mode = 0;

	if(flags & O_CREAT) {
		va_list ap;
		va_start(ap, flags);
		
		mode = va_arg(ap, int);
		va_end(ap);
	}
	return(__open_nocancel(path, flags | O_NOCTTY, mode));
}

#endif 
