

#ifndef	_SYS_REBOOT_H_
#define _SYS_REBOOT_H_

#include <sys/appleapiopts.h>

#ifdef	KERNEL_BUILD
#include <mach_kdb.h>
#endif	

#ifdef __APPLE_API_PRIVATE
#define RB_AUTOBOOT	0	

#define RB_ASKNAME	0x01	
#define RB_SINGLE	0x02	
#define RB_NOSYNC	0x04	
#define RB_HALT		0x08	
#define RB_INITNAME	0x10	
#define RB_DFLTROOT	0x20	
#define RB_ALTBOOT	0x40	
#define RB_UNIPROC	0x80	
#define RB_SAFEBOOT	0x100	
#define RB_UPSDELAY 0x200   
#define RB_QUICK	0x400	
#define RB_PANIC	0	
#define RB_BOOT		1	

#endif 

#ifdef __APPLE_API_OBSOLETE

#define B_ADAPTORSHIFT	24
#define B_ADAPTORMASK	0x0f
#define	B_ADAPTOR(val)		(((val) >> B_ADAPTORSHIFT) & B_ADAPTORMASK)
#define B_CONTROLLERSHIFT	20
#define B_CONTROLLERMASK	0xf
#define	B_CONTROLLER(val)	(((val)>>B_CONTROLLERSHIFT) & B_CONTROLLERMASK)
#define B_UNITSHIFT	16
#define B_UNITMASK	0xff
#define	B_UNIT(val)		(((val) >> B_UNITSHIFT) & B_UNITMASK)
#define B_PARTITIONSHIFT 8
#define B_PARTITIONMASK	0xff
#define	B_PARTITION(val)	(((val) >> B_PARTITIONSHIFT) & B_PARTITIONMASK)
#define B_TYPESHIFT	0
#define B_TYPEMASK	0xff
#define	B_TYPE(val)		(((val) >> B_TYPESHIFT) & B_TYPEMASK)
#define B_MAGICMASK	0xf0000000
#define B_DEVMAGIC	0xa0000000

#define MAKEBOOTDEV(type, adaptor, controller, unit, partition) \
	(((type) << B_TYPESHIFT) | ((adaptor) << B_ADAPTORSHIFT) | \
	((controller) << B_CONTROLLERSHIFT) | ((unit) << B_UNITSHIFT) | \
	((partition) << B_PARTITIONSHIFT) | B_DEVMAGIC)

#endif 

#ifdef BSD_KERNEL_PRIVATE
#include <machine/reboot.h>

__BEGIN_DECLS
int	boot(int, int, char *);
__END_DECLS

#define PROC_SHUTDOWN_LOG "/var/log/kernel-shutdown.log"

#endif 

#endif	
