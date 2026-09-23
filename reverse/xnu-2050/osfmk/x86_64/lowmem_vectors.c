

#include <platforms.h>
#include <mach_kdp.h>
#include <mach/vm_param.h>
#include <x86_64/lowglobals.h>

extern void	*version;
extern void	*kmod;
extern void	*kdp_trans_off;
extern void	*kdp_read_io;
extern void	*osversion;
extern void	*flag_kdp_trigger_reboot;
extern void	*manual_pkt;

lowglo lowGlo __attribute__ ((aligned(PAGE_SIZE))) = {

	.lgVerCode		= { 'C','a','t','f','i','s','h',' ' },

	.lgCHUDXNUfnStart	= 0,

	.lgVersion		= (uint64_t) &version,

	.lgKmodptr		= (uint64_t) &kmod,

#if MACH_KDP
	.lgTransOff		= (uint64_t) &kdp_trans_off,
	.lgReadIO		= (uint64_t) &kdp_read_io,
#else
	.lgTransOff		= 0,
	.lgReadIO		= 0,
#endif

	.lgDevSlot1		= 0,
	.lgDevSlot2		= 0,

	.lgOSVersion		= (uint64_t) &osversion,

#if MACH_KDP
	.lgRebootFlag		= (uint64_t) &flag_kdp_trigger_reboot,
	.lgManualPktAddr	= (uint64_t) &manual_pkt,
#else
	.lgRebootFlag		= 0,
	.lgManualPktAddr	= 0,
#endif	
};
