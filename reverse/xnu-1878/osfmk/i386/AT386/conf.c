

#include <platforms.h>
#include <types.h>
#include <kern/clock.h>

extern	struct clock_ops	sysclk_ops, calend_ops;

struct	clock	clock_list[] = {

	
	{ &sysclk_ops, 0, 0 },

	
	{ &calend_ops, 0, 0 }
};
int	clock_count = sizeof(clock_list) / sizeof(clock_list[0]);
