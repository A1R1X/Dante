

#include <sys/types.h>

#if defined(__ppc64__) || defined(__i386__) || defined(__x86_64__)
static int64_t __remove_counter = 0;
#else
static int32_t __remove_counter = 0;
#endif

__uint64_t
__get_remove_counter(void) {
	return __sync_add_and_fetch(&__remove_counter, 0);
}

void
__inc_remove_counter(void)
{
	__sync_add_and_fetch(&__remove_counter, 1);
}
