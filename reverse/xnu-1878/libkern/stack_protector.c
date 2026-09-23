

#include <sys/types.h>
#include <sys/random.h>
#include <kern/debug.h>

long __stack_chk_guard[8];
void __stack_chk_fail(void);

static void __guard_setup(void) __attribute__((constructor));

static void
__guard_setup(void)
{
    
    read_random(__stack_chk_guard, sizeof(__stack_chk_guard));
}

void
__stack_chk_fail(void)
{
    panic("Kernel stack memory corruption detected");
}

