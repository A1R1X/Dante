

#ifndef __SHA1_H__

#define __SHA1_H__

#include <sys/types.h>

#define SHA1HANDSOFF 

typedef struct {
    u_int32_t state[5];
    u_int32_t count[2];
    unsigned char buffer[64];
} YSHA1_CTX;

__private_extern__ void YSHA1Transform(u_int32_t state[5],
    const unsigned char buffer[64]);
__private_extern__ void YSHA1Init(YSHA1_CTX* context);
__private_extern__ void YSHA1Update(YSHA1_CTX* context,
    const unsigned char* data, unsigned int len);
__private_extern__ void YSHA1Final(unsigned char digest[20],
    YSHA1_CTX* context);

#endif	
