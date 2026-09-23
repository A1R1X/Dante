

#ifndef __SYS_RANDOM_H__
#define __SYS_RANDOM_H__

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#ifdef __APPLE_API_UNSTABLE
__BEGIN_DECLS
void read_random(void* buffer, u_int numBytes);
__END_DECLS
#endif 

#endif 

