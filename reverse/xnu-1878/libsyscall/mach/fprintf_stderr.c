

#include <mach/mach.h>
#include <mach/mach_init.h>
#include <stdarg.h>
#include "string.h"

int (*vprintf_stderr_func)(const char *format, va_list ap);

#define __STDERR_FILENO	2
int write(int fd, const char* cbuf, int nbyte);

__private_extern__ int
fprintf_stderr(const char *format, ...)
{
	va_list args;
	int retval;

	va_start(args, format);
	if (vprintf_stderr_func == NULL) {
		char buffer[1024];
		retval = _mach_vsnprintf(buffer, sizeof(buffer), format, args);
		write(__STDERR_FILENO, buffer, retval);
	} else {
		retval = (*vprintf_stderr_func)(format, args);
	}
	va_end(args);

	return retval;
}
