

#ifndef __YARROW_PRNG_PRIV_H__
#define __YARROW_PRNG_PRIV_H__

#include "userdefines.h"
#include "dev/random/YarrowCoreLib/include/yarrow.h"
#include "entropysources.h"
#include "comp.h"
#include "sha1mod.h"
#include "smf.h"

#define TOTAL_SOURCES ENTROPY_SOURCES+USER_SOURCES

#ifdef COMPRESSION_ON
#define COMP_SOURCES TOTAL_SOURCES
#else
#define COMP_SOURCES ENTROPY_SOURCES
#endif

typedef enum prng_ready_status {
	PRNG_READY = 33,	
	PRNG_NOT_READY = 0
} prng_ready_status;

typedef struct{
	BYTE IV[20];
	BYTE out[20];
	UINT index;			
	UINT numout;		 
} GEN_CTX;

struct PRNG {
	
	GEN_CTX outstate;

	
	YSHA1_CTX pool;
	UINT poolSize[TOTAL_SOURCES];			
	UINT poolEstBits[TOTAL_SOURCES];
	COMP_CTX comp_state[COMP_SOURCES];

	
	prng_ready_status ready;
};

typedef struct PRNG PRNG;

#define CHECKSTATE(p) \
if(p==NULL) {return PRNG_ERR_NOT_READY;} 	\
if(p->ready != PRNG_READY) {return PRNG_ERR_NOT_READY;}	

#define PCHECK(ptr)  if(ptr==NULL) {return PRNG_ERR_NULL_POINTER;}

#define MCHECK(ptr)  if(ptr==NULL) {return PRNG_ERR_LOW_MEMORY;}

#if		defined(macintosh) || defined(__APPLE__)

#define ZCHECK(val)  if(val<0) {return PRNG_ERR_OUT_OF_BOUNDS;}
#else
#define ZCHECK(val)  if(p<0) {return PRNG_ERR_OUT_OF_BOUNDS;}
#endif	

#define GENCHECK(p) if(p->outstate.index>20) {return PRNG_ERR_OUT_OF_BOUNDS;} 

#define POOLCHECK(p) 

#endif
