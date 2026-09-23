

#ifndef	_MACH_VM_TYPES_H_
#define _MACH_VM_TYPES_H_

#include <mach/port.h>
#include <mach/machine/vm_types.h>

#include <stdint.h>

typedef vm_offset_t     	pointer_t;
typedef vm_offset_t     	vm_address_t;

typedef uint64_t addr64_t;		

typedef	uint32_t	reg64_t;

typedef uint32_t ppnum_t;		
#define PPNUM_MAX UINT32_MAX

#ifdef	KERNEL_PRIVATE

#include <sys/cdefs.h>

#ifndef	MACH_KERNEL_PRIVATE

__BEGIN_DECLS

struct pmap ;
struct _vm_map ;
struct vm_object ;

__END_DECLS

#endif	

typedef struct pmap		*pmap_t;
typedef struct _vm_map		*vm_map_t;
typedef struct vm_object 	*vm_object_t;
typedef struct vm_object_fault_info 	*vm_object_fault_info_t;

#define PMAP_NULL		((pmap_t) 0)
#define VM_OBJECT_NULL	((vm_object_t) 0)

#else   

typedef mach_port_t		vm_map_t;

#endif  

#define VM_MAP_NULL		((vm_map_t) 0)

typedef uint64_t		vm_object_offset_t;
typedef uint64_t		vm_object_size_t;

#ifdef  KERNEL_PRIVATE

#ifndef	MACH_KERNEL_PRIVATE

__BEGIN_DECLS

struct upl ;
struct vm_map_copy ;
struct vm_named_entry ;

__END_DECLS

#endif	

typedef struct upl		*upl_t;
typedef struct vm_map_copy	*vm_map_copy_t;
typedef struct vm_named_entry	*vm_named_entry_t;

#define VM_MAP_COPY_NULL	((vm_map_copy_t) 0)

#else	

typedef mach_port_t		upl_t;
typedef mach_port_t		vm_named_entry_t;

#endif	

#define UPL_NULL		((upl_t) 0)
#define VM_NAMED_ENTRY_NULL	((vm_named_entry_t) 0)

#endif	
