

#ifndef _CHUD_XNU_PRIVATE_H_
#define _CHUD_XNU_PRIVATE_H_

#include <stdint.h>
#include <mach/boolean.h>
#include <mach/mach_types.h>

#if defined (__i386__) || defined (__x86_64__)
#include "chud/i386/chud_xnu_private.h"
#else
#error architecture not supported
#endif

#endif 
