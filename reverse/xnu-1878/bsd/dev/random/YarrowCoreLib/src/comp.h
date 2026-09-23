

#ifndef __YARROW_COMP_H__
#define __YARROW_COMP_H__

#include "smf.h"

#define YARROW_KERNEL

#ifdef	YARROW_KERNEL

typedef char COMP_CTX;

typedef unsigned char Bytef;
typedef unsigned uInt;

#else

#include "zlib.h"

typedef struct{
	MMPTR buf;
	uInt spaceused;
} COMP_CTX;
#endif	

typedef enum comp_error_status {
	COMP_SUCCESS = 0,
	COMP_ERR_NULL_POINTER,
	COMP_ERR_LOW_MEMORY,
	COMP_ERR_LIB
} comp_error_status;

comp_error_status comp_init(COMP_CTX* ctx);
comp_error_status comp_add_data(COMP_CTX* ctx,Bytef* inp,uInt inplen);
comp_error_status comp_end(COMP_CTX* ctx);
comp_error_status comp_get_ratio(COMP_CTX* ctx,float* out);

#endif
