

#ifndef _SYS_TTYCHARS_H_
#define _SYS_TTYCHARS_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_UNSTABLE

struct ttychars {
	char	tc_erase;	
	char	tc_kill;	
	char	tc_intrc;	
	char	tc_quitc;	
	char	tc_startc;	
	char	tc_stopc;	
	char	tc_eofc;	
	char	tc_brkc;	
	char	tc_suspc;	
	char	tc_dsuspc;	
	char	tc_rprntc;	
	char	tc_flushc;	
	char	tc_werasc;	
	char	tc_lnextc;	
};
#ifdef USE_OLD_TTY
#include <sys/ttydefaults.h>	
#endif

#endif 

#endif 

