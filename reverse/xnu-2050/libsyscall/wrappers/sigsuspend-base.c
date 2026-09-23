

#include <signal.h>
#include <unistd.h>

int __SIGSUSPEND(const sigset_t);

int
sigsuspend (const sigset_t *sigmask_p)
{
    sigset_t	mask;

    if (sigmask_p)
        mask = *sigmask_p;
    else
        sigemptyset(&mask);
    return __SIGSUSPEND(mask);
}

