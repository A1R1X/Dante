

#include <stdarg.h>

int __FCNTL(int, int, void *);

int
fcntl(int fd, int cmd, ...)
{
	va_list	ap;
	void *arg;

	va_start(ap, cmd);
	switch(cmd) {
	 case F_GETLK:
	 case F_SETLK:
	 case F_SETLKW:
	 case F_PREALLOCATE:
	 case F_SETSIZE:
	 case F_RDADVISE:
	 case F_READBOOTSTRAP:
	 case F_WRITEBOOTSTRAP:
	 case F_LOG2PHYS:
	 case F_GETPATH:
	 case F_GETPATH_MTMINFO:
	 case F_PATHPKG_CHECK:
	 case F_OPENFROM:
	 case F_UNLINKFROM:
	 case F_ADDSIGS:
		arg = va_arg(ap, void *);
		break;
	 default:
		arg = (void *)((unsigned long)va_arg(ap, int));
		break;
	}
	va_end(ap);
	return (__FCNTL(fd, cmd, arg));
}
