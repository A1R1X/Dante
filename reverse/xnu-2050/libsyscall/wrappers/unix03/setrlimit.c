

#include <sys/cdefs.h>

#if __DARWIN_UNIX03

#include <sys/types.h>
#include <sys/time.h>
#include <sys/resource.h>

extern int __setrlimit(int resource, const struct rlimit *rlp);

int
setrlimit(int resource, const struct rlimit *rlp)
{
	resource |= _RLIMIT_POSIX_FLAG;
	return(__setrlimit(resource, rlp));
}

#endif 
