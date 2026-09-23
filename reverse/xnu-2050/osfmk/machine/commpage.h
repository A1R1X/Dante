

#ifndef _MACHINE_COMMPAGE_H
#define _MACHINE_COMMPAGE_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/commpage/commpage.h"
#else
#error architecture not supported
#endif

#ifndef	__ASSEMBLER__

extern	void	commpage_populate( void ); 	
extern  void	commpage_text_populate( void );
#endif	

#endif	
