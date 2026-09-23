

 

#ifdef	DRIVER_PRIVATE

#ifndef	_BUSVAR_
#define _BUSVAR_

struct pseudo_init {
	int	ps_count;
	int	(*ps_func)(int count);
};
extern struct pseudo_init pseudo_inits[];

#endif 

#endif	
