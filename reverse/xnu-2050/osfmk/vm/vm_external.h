

#ifndef	VM_VM_EXTERNAL_H_
#define VM_VM_EXTERNAL_H_

#include <mach/boolean.h>
#include <mach/vm_types.h>
#include <mach/machine/vm_types.h>

typedef char	*vm_external_map_t;
#define	VM_EXTERNAL_NULL	((char *) 0)

typedef int	vm_external_state_t;
#define	VM_EXTERNAL_STATE_EXISTS		1
#define	VM_EXTERNAL_STATE_UNKNOWN		2
#define	VM_EXTERNAL_STATE_ABSENT		3

#define stob(s)	((atop_64((s)) + 07) >> 3)

					
extern void			vm_external_module_initialize(void);

extern vm_external_map_t	vm_external_create(
					
					vm_object_size_t	size);

extern void			vm_external_destroy(
					
					vm_external_map_t	map,
					vm_object_size_t	size);

extern vm_object_size_t		vm_external_map_size(
					
					vm_object_size_t	size);

extern void			vm_external_copy(
					
					vm_external_map_t	old_map,
					vm_object_size_t	old_size,
					vm_external_map_t	new_map);

extern void			vm_external_state_set(	
					

					vm_external_map_t	map,
					vm_object_offset_t	offset);

extern void			vm_external_state_clr(	
					

					vm_external_map_t	map,
					vm_object_offset_t	offset);

#define	vm_external_state_get(map, offset)			  	\
			(((map) != VM_EXTERNAL_NULL) ? 			\
			  _vm_external_state_get((map), (offset)) :	\
			  VM_EXTERNAL_STATE_UNKNOWN)
					

extern vm_external_state_t	_vm_external_state_get(
					
					vm_external_map_t	map,
					vm_object_offset_t	offset);

boolean_t			vm_external_within(
					

					vm_object_size_t	new_size, 
					vm_object_size_t	old_size);
#endif	
