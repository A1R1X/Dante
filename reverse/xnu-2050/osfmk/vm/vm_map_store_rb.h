

#ifndef _VM_VM_MAP_STORE_H_RB
#define _VM_VM_MAP_STORE_H_RB

#include <vm/vm_map_store.h>

RB_PROTOTYPE_SC(__private_extern__, rb_head, vm_map_store, entry, rb_node_compare);

void vm_map_store_init_rb( struct vm_map_header*  );
int rb_node_compare(struct vm_map_store *, struct vm_map_store *);
void vm_map_store_walk_rb( struct _vm_map*, struct vm_map_entry**, struct vm_map_entry**);
boolean_t vm_map_store_lookup_entry_rb( struct _vm_map*, vm_map_offset_t, struct vm_map_entry**);
void 	vm_map_store_entry_link_rb( struct vm_map_header*, struct vm_map_entry*, struct vm_map_entry*);
void	vm_map_store_entry_unlink_rb( struct vm_map_header*, struct vm_map_entry*);
void	vm_map_store_copy_insert_rb( struct _vm_map*, struct vm_map_entry*, struct vm_map_copy*);
void	vm_map_store_copy_reset_rb( struct vm_map_copy*, struct vm_map_entry*, int);
void	update_first_free_rb(struct _vm_map*, struct vm_map_entry*);

#endif 
