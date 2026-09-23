

#ifndef _MACHINE_MACHINE_RPC_H
#define _MACHINE_MACHINE_RPC_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/machine_rpc.h"
#else
#error architecture not supported
#endif

#endif 
