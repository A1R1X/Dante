

#ifndef __YARROW_PRNG_H__
#define __YARROW_PRNG_H__

#if		defined(macintosh) || defined(__APPLE__)
#include "dev/random/YarrowCoreLib/include/yarrow.h"

YARROWAPI prng_error_status prngInputEntropy(PrngRef prng, BYTE *inbuf,UINT inbuflen,UINT poolnum);
#else	

#ifndef YARROWAPI 
#define YARROWAPI __declspec(dllimport)
#endif

YARROWAPI int prngInitialize(void);
YARROWAPI int prngDestroy(void);
YARROWAPI int prngInputEntropy(BYTE *inbuf,UINT inbuflen,UINT poolnum);

#endif	
#endif	
