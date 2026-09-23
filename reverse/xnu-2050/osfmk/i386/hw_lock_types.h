

#ifndef	_I386_HW_LOCK_TYPES_H_
#define	_I386_HW_LOCK_TYPES_H_

struct hslock {
	uintptr_t	lock_data;
};
typedef struct hslock hw_lock_data_t, *hw_lock_t;
#define hw_lock_addr(hwl)	(&((hwl).lock_data))

#endif	

