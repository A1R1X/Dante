

#ifndef _NET_INIT_H_
#define	_NET_INIT_H_
#include <sys/kernel_types.h>

typedef	void	(*net_init_func_ptr)(void);

errno_t	net_init_add(net_init_func_ptr	init_func);

#ifdef BSD_KERNEL_PRIVATE

extern void net_init_run(void) __attribute__((section("__TEXT, initcode")));
#endif 

#endif 
