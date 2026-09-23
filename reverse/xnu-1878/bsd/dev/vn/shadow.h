

#ifndef __VN_SHADOW_H__
#define __VN_SHADOW_H__

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE

typedef struct shadow_map shadow_map_t;

boolean_t
shadow_map_read(shadow_map_t * map, uint32_t block_offset, uint32_t block_count,
		uint32_t * incr_block_offset, uint32_t * incr_block_count);
boolean_t
shadow_map_write(shadow_map_t * map, uint32_t block_offset, uint32_t block_count,
		 uint32_t * incr_block_offset, uint32_t * incr_block_count);
boolean_t
shadow_map_is_written(shadow_map_t * map, uint32_t block_offset);

uint32_t
shadow_map_shadow_size(shadow_map_t * map);

shadow_map_t *
shadow_map_create(off_t file_size, off_t shadow_size, 
		  uint32_t band_size, uint32_t block_size);
void
shadow_map_free(shadow_map_t * map);

#endif 
#endif 

