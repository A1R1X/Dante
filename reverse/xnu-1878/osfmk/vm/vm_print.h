

#ifndef VM_PRINT_H
#define	VM_PRINT_H

#include <vm/vm_map.h>
#include <machine/db_machdep.h>

extern void	vm_map_print(
			db_addr_t	map);

extern void	vm_map_copy_print(
			db_addr_t	copy);

#include <vm/vm_object.h>

extern int	vm_follow_object(
			vm_object_t	object);

extern void vm_object_print(db_expr_t, boolean_t, db_expr_t, char *);

#include <vm/vm_page.h>

extern void	vm_page_print(
			db_addr_t	p);

#include <mach_pagemap.h>
#if	MACH_PAGEMAP
#include <vm/vm_external.h>
extern void vm_external_print(
			vm_external_map_t	map,
			vm_object_size_t	size);
#endif	

extern void	db_vm(void);

extern vm_map_size_t db_vm_map_total_size(
			db_addr_t	map);

#endif	
