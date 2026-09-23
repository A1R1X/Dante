

#include <kern/thread.h>
#include <kern/lock.h>
#include <kern/spl.h>
#include <machine/machine_routines.h>

__private_extern__ spl_t 
splhigh(
	void)
{
	return(ml_set_interrupts_enabled(FALSE));
}

__private_extern__ spl_t
splsched(
	void)
{
	return(ml_set_interrupts_enabled(FALSE));
}

__private_extern__ spl_t
splclock(
	void)
{
	return(ml_set_interrupts_enabled(FALSE));
}

__private_extern__ void
spllo(
	void)
{
	(void)ml_set_interrupts_enabled(TRUE);
}

__private_extern__ void
splx(
	spl_t l)
{
	ml_set_interrupts_enabled((boolean_t) l);
}
