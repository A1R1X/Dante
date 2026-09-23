

#if defined(__LP64__) || defined(__arm__)

#include <sys/ioctl.h>
#include <stdarg.h>

int __ioctl(int, unsigned long, void *);

int
ioctl(int d, unsigned long request, ...)
{
	va_list	ap;
	void *arg;

	va_start(ap, request);
	arg = va_arg(ap, void *);
	va_end(ap);
	return (__ioctl(d, request, arg));
}

#endif
