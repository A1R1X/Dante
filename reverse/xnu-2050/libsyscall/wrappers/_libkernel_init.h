

#ifndef __LIBKERNEL_INIT_H
#define __LIBKERNEL_INIT_H

#include <mach/mach.h>

typedef struct _libkernel_functions {
	
	mach_port_t (*get_reply_port)(void);
	void (*set_reply_port)(mach_port_t);
	
	
	void* (*dlsym)(void*, const char*);

	
	void *_placeholder_1;
	void *_placeholder_2;
	
	
	void (*set_errno)(int);
	int* (*get_errno)(void);

} _libkernel_functions_t;

void _libkernel_init(_libkernel_functions_t fns);

#endif 
