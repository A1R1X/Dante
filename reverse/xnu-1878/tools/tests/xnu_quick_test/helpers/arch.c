#include <spawn.h>
#include <mach/machine.h>

int main()
{
#if __i386__
	return CPU_TYPE_I386;
#endif 
#if __x86_64__
	return CPU_TYPE_X86_64;
#endif 
	
	return -1;
}
