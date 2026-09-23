

#include <sys/param.h>
#include <sys/systm.h>
#include <sys/tty.h>
#include <sys/conf.h>

#ifndef MAXLDISC
#define MAXLDISC 8
#endif

#define	l_noopen	((l_open_t *)  &enodev)
#define	l_noclose	((l_close_t *) &enodev)
#define	l_noread	((l_read_t *)  &enodev)
#define	l_nowrite	((l_write_t *) &enodev)
#define	l_norint	((l_rint_t *)  &enodev)

static l_ioctl_t	l_noioctl;
static l_start_t	l_nostart;

#define NODISC(n) \
	{ l_noopen,	l_noclose,	l_noread,	l_nowrite, \
	  l_noioctl,	l_norint,	l_nostart,	ttymodem }

struct	linesw linesw[MAXLDISC] =
{
				
	{ ttyopen,	ttylclose,	ttread,		ttwrite,
	  l_noioctl,	ttyinput,	ttwwakeup,	ttymodem },
	NODISC(1),		
	  			
	{ ttyopen,	ttylclose,	ttread,		ttwrite,
	  l_noioctl,	ttyinput,	ttwwakeup,	ttymodem },
	NODISC(3),		
	NODISC(4),		
	NODISC(5),		
	NODISC(6),		
	NODISC(7),		
};

int	nlinesw = sizeof (linesw) / sizeof (linesw[0]);

static struct linesw nodisc = NODISC(0);

#define LOADABLE_LDISC 6

int
ldisc_register(int discipline, struct linesw *linesw_p)
{
	int slot = -1;

	if (discipline == LDISC_LOAD) {
		int i;
		for (i = LOADABLE_LDISC; i < MAXLDISC; i++)
			if (bcmp(linesw + i, &nodisc, sizeof(nodisc)) == 0) {
				slot = i;
			}
	}
	else if (discipline >= 0 && discipline < MAXLDISC) {
		slot = discipline;
	}

	if (slot != -1 && linesw_p)
		linesw[slot] = *linesw_p;

	return slot;
}

void
ldisc_deregister(int discipline)
{
	if (discipline >= LOADABLE_LDISC && discipline < MAXLDISC) {
		linesw[discipline] = nodisc;
	}
}

static int
l_noioctl(__unused struct tty *tp, __unused u_long cmd, __unused caddr_t data,
	  __unused int flags, __unused struct proc *p)
{
	return ENOTTY;
}

static void
l_nostart(__unused struct tty *tp)
{
}
