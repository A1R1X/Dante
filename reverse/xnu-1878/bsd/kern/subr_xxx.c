

#include <sys/param.h>
#include <sys/systm.h>
#include <sys/conf.h>
#include <sys/proc_internal.h>
#include <sys/vnode.h>
#include <sys/uio.h>
#include <sys/sysproto.h>

#include <sys/signalvar.h>		

#ifdef GPROF
#include <sys/gmon.h>
#endif

int
enodev(void)
{
	return (ENODEV);
}

void
enodev_strat(void)
{
	return;
}

int
enxio(void)
{
	return (ENXIO);
}

int
enoioctl(void)
{
	return (ENOTTY);
}

int
enosys(void)
{
	return (ENOSYS);
}

int
eopnotsupp(void)
{
	return (ENOTSUP);
}

int
nullop(void)
{
	return (0);
}

int
nulldev(void)
{
	return (0);
}

int
errsys(void)
{
	return(EINVAL);
}

void
nullsys(void)
{
}

int
nosys(struct proc *p, __unused struct nosys_args *args, __unused int32_t *retval)
{
	psignal(p, SIGSYS);
	return (ENOSYS);
}

#ifdef	GPROF

void
cfreemem(caddr_t cp, int size)
{
	printf("freeing %p, size %d\n", cp, size);
}
#endif

