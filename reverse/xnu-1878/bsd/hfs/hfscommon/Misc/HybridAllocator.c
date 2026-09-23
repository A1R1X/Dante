

#if CONFIG_HFS_ALLOC_RBTREE

#define assert(a) { if (!(a)) { panic("File "__FILE__", line %d: assertion '%s' failed.\n", __LINE__, #a); } }

#include "../../hfs_macos_defs.h"
#include "../headers/HybridAllocator.h"

#define bool Boolean

#define ALLOC_DEBUG 0

static int32_t
extent_tree_internal_alloc_space(extent_tree_offset_t *offset_tree, 
								 u_int32_t size, u_int32_t offset, extent_node_t *node);

__private_extern__ int
cmp_offset_node(extent_node_t *node_1, extent_node_t *node_2) {
	u_int32_t addr_1 = node_1->offset;
	u_int32_t addr_2 = node_2->offset;
	
	return ((addr_1 > addr_2) - (addr_1 < addr_2));
}

__private_extern__ extent_node_t *
alloc_node(u_int32_t length, u_int32_t offset) {
	extent_node_t *node;
	MALLOC(node, extent_node_t *, sizeof(extent_node_t), M_TEMP, M_WAITOK);
	
	if (node) {
		node->offset = offset;
		node->length = length;
		node->offset_next = NULL;
	}
	return node;
}

__private_extern__ void
free_node(extent_node_t *node) {
	FREE(node, M_TEMP);
}

rb_wrap(__attribute__ ((unused)) static, extent_tree_offset_, extent_tree_offset_t, extent_node_t, offset_link, cmp_offset_node)

__private_extern__ void
extent_tree_init(extent_tree_offset_t *offset_tree)
{
	extent_node_t *node = NULL;
	extent_tree_offset_new(offset_tree);
	
	node = extent_tree_off_first (offset_tree);
	if (node) {
		node->offset_next = NULL;
	}
}

__private_extern__ void
extent_tree_destroy(extent_tree_offset_t *off_tree) {
	extent_node_t *node = NULL;
	extent_node_t *next = NULL;
	
	node = extent_tree_offset_first (off_tree);
	
	while (node) {
		next = node->offset_next;
		extent_tree_offset_remove (off_tree, node);
		free_node (node);
		node = next;
	}
}

__private_extern__ extent_node_t *
extent_tree_off_search(extent_tree_offset_t *tree, extent_node_t *key) {
	return extent_tree_offset_search(tree, key);
}

__private_extern__ extent_node_t *
extent_tree_off_search_next(extent_tree_offset_t *offset_tree, extent_node_t *key) {
	
	return extent_tree_offset_nsearch (offset_tree, key);
}

__private_extern__ extent_node_t *
extent_tree_off_search_nextWithSize (extent_tree_offset_t *offset_tree, extent_node_t *key) {
	
	extent_node_t *current;
	
	u_int32_t min_size = key->length;
	
	current = extent_tree_offset_nsearch (offset_tree, key);
	
	while (current) {
		if (current->length >= min_size) {
			return current;
		}
		current = current->offset_next;
	}
	
	
	return NULL;
}

__private_extern__ extent_node_t *
extent_tree_off_search_prev(extent_tree_offset_t *offset_tree, extent_node_t *key) {
	
	return extent_tree_offset_psearch (offset_tree, key);
}

__private_extern__ extent_node_t *
extent_tree_off_first (extent_tree_offset_t *offset_tree) {
	return extent_tree_offset_first(offset_tree);
}

__private_extern__ extent_node_t *
extent_tree_off_next(extent_tree_offset_t * tree, extent_node_t *node)
{
	return extent_tree_offset_next(tree, node);
}

__private_extern__ extent_node_t *
extent_tree_off_prev(extent_tree_offset_t * tree, extent_node_t *node)
{
	return extent_tree_offset_prev(tree, node);
}

static int32_t
extent_tree_internal_alloc_space(extent_tree_offset_t *offset_tree, u_int32_t size, 
								 u_int32_t offset, extent_node_t *node)
{
	if (node) {
		extent_node_t *prev = NULL;
		extent_node_t *next = NULL;
		
		if( ALLOC_DEBUG ) {
			assert ((size <= node->length));
			assert ((offset == node->offset));
		}
		
		prev = extent_tree_offset_prev(offset_tree, node);
		
		

		if (node->length == size) {
			next = node->offset_next;
			extent_tree_offset_remove(offset_tree, node);
			free_node(node);
			if (prev) {
				prev->offset_next = next;
			}
		}
		else {
			node->offset = node->offset + size;
			node->length -= size;
			
		}
		return 0;
	}	
	return -1;
}

__private_extern__ int32_t
extent_tree_offset_alloc_space(extent_tree_offset_t *offset_tree, u_int32_t size, u_int32_t offset) {
	extent_node_t search_sentinel = { .offset = offset };
	extent_node_t *node = extent_tree_offset_search(offset_tree, &search_sentinel);
	if (node && (node->length < size)) {
		
		if ( ALLOC_DEBUG ) { 
			printf("HFS Allocator: internal_alloc_space, ptr (%p) node->length (%d), node->offset (%d), off(%d), size (%d) \n", 
				   node, node->length, node->offset, offset, size);
		}
		return -1;		
	}
	return extent_tree_internal_alloc_space(offset_tree, size, offset, node);
}

__private_extern__ int32_t
extent_tree_offset_alloc_unaligned(extent_tree_offset_t *offset_tree, u_int32_t size, u_int32_t offset) {
	extent_node_t search_sentinel = { .offset = offset };
	extent_node_t *node= NULL;
	
	node = extent_tree_off_search_prev(offset_tree, &search_sentinel);
	
	if (node == NULL) {
		return -1;
	}
	
	if (node && (node->length < size)) {
		
		if ( ALLOC_DEBUG ) { 
			printf("HFS Allocator: internal_alloc_space, ptr (%p) node->length (%d), node->offset (%d), off(%d), size (%d) \n", 
				   node, node->length, node->offset, offset, size);
		}
		return -1;		
	}

	
	if (offset != node->offset) {
		
		if (ALLOC_DEBUG) {
			assert ((offset + size) <= (node->offset + node->length));
			if (node->offset_next) {
				assert ((offset > node->offset) && (offset < node->offset_next->offset));
			}
		}
		
		u_int32_t end = node->offset + node->length;
		node->length = offset - node->offset;
		
		

		
		if ((offset + size) < (end)) {
			u_int32_t newoff = offset + size;
			u_int32_t newlen = end - newoff;

			extent_node_t* newnode = alloc_node(newlen, newoff);
			extent_tree_offset_insert(offset_tree, newnode);
			
			extent_node_t *next = extent_tree_offset_next(offset_tree, newnode);
			newnode->offset_next = next;
			node->offset_next = newnode;
		}
		
		return 0;
	}
	else {
		return extent_tree_internal_alloc_space(offset_tree, size, offset, node);
	}
}

__private_extern__ extent_node_t *
extent_tree_free_space(extent_tree_offset_t *offset_tree, u_int32_t size, u_int32_t offset)
{
	extent_node_t *prev = NULL;
	extent_node_t *node = NULL;	
	extent_node_t *next = NULL;
	extent_node_t search_sentinel = { .offset = size + offset };
	
	node = extent_tree_offset_nsearch(offset_tree, &search_sentinel);
	
	
	if ((node) && (node->offset == search_sentinel.offset)) {
        node->offset = offset;
        node->length += size;
		next = node->offset_next;
    }
	else {
		node = alloc_node(size, offset);
        assert(node);
        extent_tree_offset_insert(offset_tree, node);
		
		
		next = extent_tree_offset_next(offset_tree, node);
		node->offset_next = next;
	}
	
	
	prev = extent_tree_offset_prev(offset_tree, node);
	if (prev && (prev->offset + prev->length) == offset) {
        extent_tree_offset_remove(offset_tree, prev);
        node->offset = prev->offset;
        node->length += prev->length;		
        free_node(prev);
		prev = extent_tree_offset_prev(offset_tree, node);
    }
	
	
	if (prev) {
		prev->offset_next = node;
	}
	
	return node;
}

__private_extern__ void 
extent_tree_remove_node (extent_tree_offset_t *offset_tree, extent_node_t * node) {
	
	if (node) {
		
		extent_tree_offset_remove(offset_tree, node);
	}
	return;
	
}

#if ALLOC_DEBUG 

__private_extern__ void
extent_tree_offset_print(extent_tree_offset_t *offset_tree)
{
	extent_node_t *node = NULL;
	
	node = extent_tree_offset_first(offset_tree);
	while (node) {
		printf("length: %u, offset: %u\n", node->length, node->offset);
		node = node->offset_next;
	}
}
#endif

#endif
