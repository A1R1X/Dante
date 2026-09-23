

#include <machine/machine_routines.h>
#include <machine/spl.h>
#include <kern/thread.h>

unsigned
sploff(
	void)
{
        return(0);
}

unsigned
splhigh(
	void)
{
        return(0);
}

unsigned
splsched(
	void)
{
        return(0);
}

unsigned
splclock (
	void)
{
        return(0);
}

unsigned
splpower (
	void)
{
        return(0);
}

unsigned
splvm(
	void)
{
        return(0);
}

unsigned
splbio (
	void)
{
        return(0);
}

unsigned
splimp(
	void)
{
        return(0);
}

unsigned
spltty(void)
{
        return(0);
}

unsigned
splnet(
	void)
{
       return(0);
}

unsigned
splsoftclock(void)
{
        return(0);
}

void
spllo(void)
{
        return;
}

void
spl0(void)
{
        return;
}

void
spln(__unused unsigned t)
{
        return;
}

void
splx(__unused unsigned l)
{
       return;
}

void
splon(__unused unsigned l)
{
       return;
}

