

 
#ifndef _I386_VMX_H_
#define _I386_VMX_H_

#if defined(__cplusplus)
extern "C" {
#endif

#include <mach/boolean.h>

#define VMX_OK			0 
#define VMX_UNSUPPORTED	1 
#define VMX_INUSE		2 

int host_vmxon(boolean_t exclusive);
void host_vmxoff(void);

#if defined(__cplusplus)
}
#endif

#endif
