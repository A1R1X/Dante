

#include <sys/cdefs.h>

#if __DARWIN_UNIX03

#include <sys/types.h>
#include <sys/time.h>
#include <sys/resource.h>

extern int __getrlimit(int resource, struct rlimit *rlp);

int
getrlimit(int resource, struct rlimit *rlp)
{
	resource |= _RLIMIT_POSIX_FLAG;
	return(__getrlimit(resource, rlp));
}

#endif 
