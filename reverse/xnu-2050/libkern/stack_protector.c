

#include <libkern/stack_protector.h>
#include <kern/debug.h>

unsigned long __stack_chk_guard = 0UL;

void
__stack_chk_fail(void)
{
    panic("Kernel stack memory corruption detected");
}

