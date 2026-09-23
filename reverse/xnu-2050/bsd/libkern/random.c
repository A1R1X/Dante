

#include <sys/types.h>
#include <sys/random.h>
#include <libkern/libkern.h>
#include <dev/random/randomdev.h>

u_int32_t
random(void)
{
	
	u_int32_t mask = (u_int32_t)-1 >> ((sizeof(u_int32_t) * 8) - 31);
	return (mask & RandomULong());
}

