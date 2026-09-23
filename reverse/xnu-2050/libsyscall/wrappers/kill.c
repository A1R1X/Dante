

#include <signal.h>

extern int __kill(pid_t pid, int sig, int posix);

int
kill(pid_t pid, int sig)
{
#if __DARWIN_UNIX03
	return(__kill(pid, sig, 1));
#else	
	return(__kill(pid, sig, 0));
#endif	
}
