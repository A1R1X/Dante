

#if		!defined(macintosh) && !defined(__APPLE__)
#error Hey, why are you including macOnly for a non-Mac build!?
#endif

#ifndef	_MAC_ONLY_H_
#define _MAC_ONLY_H_

#include "dev/random/YarrowCoreLib/include/WindowsTypesForMac.h"

#if defined(__cplusplus)
extern "C" {
#endif

#define SLOW_POLL_ENABLE	0
#if		SLOW_POLL_ENABLE
extern DWORD prng_slow_poll(BYTE* buf,UINT bufsize);
#endif	

#if defined(__cplusplus)
}
#endif

#endif	
