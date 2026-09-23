

#include <string.h>	

#include <mach/boolean.h>
#include <vm/vm_external.h>
#include <kern/kalloc.h>
#include <mach/vm_param.h>
#include <kern/assert.h>

#define	SMALL_SIZE	KALLOC_MINSIZE
#define	LARGE_SIZE	PAGE_SIZE

static vm_object_size_t power_of_2(vm_object_size_t size);

static vm_object_size_t
power_of_2(vm_object_size_t size)
{
	vm_object_size_t power;

	power = 2 * SMALL_SIZE;
	while (power < size) {
		power <<= 1;
	}
	return(power);
}

vm_external_map_t
vm_external_create(
	vm_object_offset_t	size)
{
	vm_object_size_t	bytes;
	vm_external_map_t	result = VM_EXTERNAL_NULL;

	bytes = stob(size);
	if (bytes <= SMALL_SIZE) {
		result = (vm_external_map_t)kalloc(SMALL_SIZE);
		if (result != NULL) {
			memset(result, 0, SMALL_SIZE);
		}
	} else if (bytes <= LARGE_SIZE) {
		bytes = power_of_2(bytes);

		assert((vm_size_t) bytes == bytes);
		result = (vm_external_map_t)kalloc((vm_size_t)bytes);
		if (result != NULL) {
			assert((size_t) bytes == bytes);
			memset(result, 0, (size_t) bytes);
		}
	}
	return(result);
}

void
vm_external_destroy(
	vm_external_map_t	map,
	vm_object_size_t	size)
{
	vm_object_size_t bytes;

	if (map == VM_EXTERNAL_NULL)
		return;

	bytes = stob(size);
	if (bytes <= SMALL_SIZE) {
		bytes = SMALL_SIZE;
	} else {
		bytes = power_of_2(bytes);
	}
	assert((vm_size_t) bytes == bytes);
	kfree(map, (vm_size_t) bytes);
}

vm_object_size_t
vm_external_map_size(
	vm_object_size_t	size)
{
	vm_object_size_t	bytes;

	bytes = stob(size);
	if (bytes != 0) {
	        if (bytes <= SMALL_SIZE) {
			bytes = SMALL_SIZE;
		} else {
			bytes = power_of_2(bytes);
		}
	}
	return bytes;
}

void
vm_external_copy(
	vm_external_map_t	old_map,
	vm_object_size_t	old_size,
	vm_external_map_t	new_map)
{
	vm_object_size_t	bytes;

	

	if ((old_map == VM_EXTERNAL_NULL) || (new_map == VM_EXTERNAL_NULL))
		return;

	

	bytes = stob(old_size);
	assert((size_t) bytes == bytes);
	memcpy(new_map, old_map, (size_t) bytes);
}

boolean_t
vm_external_within(
	vm_object_size_t	new_size,
	vm_object_size_t	old_size)
{
	vm_object_size_t 	new_bytes;
	vm_object_size_t 	old_bytes;

	assert(new_size >= old_size);

	

	old_bytes = stob(old_size);
	if (old_bytes <= SMALL_SIZE) old_bytes = SMALL_SIZE;
	else if (old_bytes <= LARGE_SIZE) old_bytes = power_of_2(old_bytes);

	

	new_bytes = stob(new_size);

	return(new_bytes <= old_bytes);
}

vm_external_state_t
_vm_external_state_get(
	vm_external_map_t	map,
	vm_object_offset_t	offset)
{
	uint64_t		bit, byte;

	assert (map != VM_EXTERNAL_NULL);

	bit = atop_64(offset);
	byte = bit >> 3;
	if (map[byte] & (1 << (bit & 07))) {
		return VM_EXTERNAL_STATE_EXISTS;
	} else {
		return VM_EXTERNAL_STATE_ABSENT;
	}
}

void
vm_external_state_set(
	vm_external_map_t	map,
	vm_object_offset_t	offset)
{
	uint64_t		bit, byte;

	if (map == VM_EXTERNAL_NULL)
		return;

	bit = atop_64(offset);
	byte = bit >> 3;
	map[byte] |= (1 << (bit & 07));
}

void
vm_external_state_clr(
	vm_external_map_t	map,
	vm_object_offset_t	offset)
{
	uint64_t		bit, byte;

	if (map == VM_EXTERNAL_NULL)
		return;

	bit = atop_64(offset);
	byte = bit >> 3;
	map[byte] &= ~(1 << (bit & 07));
}

void	
vm_external_module_initialize(void)
{
}
