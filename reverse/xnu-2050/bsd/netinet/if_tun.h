

#ifndef _NET_IF_TUN_H_
#define _NET_IF_TUN_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
struct tun_softc {
	u_short	tun_flags;		
#define	TUN_OPEN	0x0001
#define	TUN_INITED	0x0002
#define	TUN_RCOLL	0x0004
#define	TUN_IASET	0x0008
#define	TUN_DSTADDR	0x0010
#define	TUN_RWAIT	0x0040
#define	TUN_ASYNC	0x0080
#define	TUN_NBIO	0x0100

#define	TUN_READY	(TUN_OPEN | TUN_INITED | TUN_IASET)

	struct	ifnet tun_if;		
	int	tun_pgrp;		
	struct	selinfo	tun_rsel;	
	struct	selinfo	tun_wsel;	
#if NBPFILTER > 0
	caddr_t		tun_bpf;
#endif
};

#endif 

#define	TUNSDEBUG	_IOW('t', 90, int)
#define	TUNGDEBUG	_IOR('t', 89, int)

#define	TUNMTU		1500

#endif 
