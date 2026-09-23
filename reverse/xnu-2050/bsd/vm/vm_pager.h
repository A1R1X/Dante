

#ifndef	_VM_PAGER_
#define	_VM_PAGER_

#include <mach/boolean.h>

struct	pager_struct {
	boolean_t	is_device;
};
typedef	struct pager_struct	*vm_pager_t;
#define	vm_pager_null		((vm_pager_t) 0)

#define	PAGER_SUCCESS		0  
#define	PAGER_ABSENT		1  
#define	PAGER_ERROR		2  

#if 0
#ifdef	KERNEL
typedef	int		pager_return_t;

extern vm_pager_t		vm_pager_allocate(void);
extern void				vm_pager_deallocate(void);
extern pager_return_t	vm_pager_get(void);
extern pager_return_t	vm_pager_put(void);
extern boolean_t		vm_pager_has_page(void);
#endif	
#endif

#endif	
