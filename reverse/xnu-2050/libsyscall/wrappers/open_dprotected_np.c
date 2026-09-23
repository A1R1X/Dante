

#include <sys/cdefs.h>
#include <sys/types.h>
#include <stdarg.h>
#include <sys/fcntl.h>

int __open_dprotected_np(const char* path, int flags, int class, int dpflags, int mode);

int open_dprotected_np(const char *path, int flags, int class, int dpflags, ...) {
	int mode = 0;

	if (flags & O_CREAT)  {
		va_list ap;
		va_start(ap, dpflags);
		mode = va_arg(ap, int);
		va_end(ap);
	}
	return (__open_dprotected_np(path, flags, class, dpflags, mode));
}

