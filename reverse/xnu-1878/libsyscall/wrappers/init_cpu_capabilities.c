

#define	__APPLE_API_PRIVATE
#include <machine/cpu_capabilities.h>
#undef	__APPLE_API_PRIVATE

#if defined(__i386__) || defined(__x86_64__)

int _cpu_has_altivec = 0;     
int _cpu_capabilities = 0;

void
_init_cpu_capabilities( void )
{
	_cpu_capabilities = _get_cpu_capabilities();
}

#endif
