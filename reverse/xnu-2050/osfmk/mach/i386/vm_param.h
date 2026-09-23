

#ifndef	_MACH_I386_VM_PARAM_H_
#define _MACH_I386_VM_PARAM_H_

#define BYTE_SIZE		8		

#define I386_PGBYTES		4096		
#define I386_PGSHIFT		12		

#define	PAGE_SIZE		I386_PGBYTES
#define	PAGE_SHIFT		I386_PGSHIFT
#define	PAGE_MASK		(PAGE_SIZE - 1)

#define I386_LPGBYTES		2*1024*1024	
#define I386_LPGSHIFT		21		
#define I386_LPGMASK		(I386_LPGBYTES-1)

#define i386_btop(x)		((ppnum_t)((x) >> I386_PGSHIFT))
#define machine_btop(x)		i386_btop(x)
#define i386_ptob(x)		(((pmap_paddr_t)(x)) << I386_PGSHIFT)
#define machine_ptob(x)		i386_ptob(x)

#define i386_round_page(x)	((((pmap_paddr_t)(x)) + I386_PGBYTES - 1) & \
					~(I386_PGBYTES-1))
#define i386_trunc_page(x)	(((pmap_paddr_t)(x)) & ~(I386_PGBYTES-1))

#define VM_MIN_ADDRESS64	((user_addr_t) 0x0000000000000000ULL)

#define VM_USRSTACK64		((user_addr_t) 0x00007FFF5FC00000ULL)
#define VM_DYLD64		((user_addr_t) 0x00007FFF5FC00000ULL)
#define VM_LIB64_SHR_DATA	((user_addr_t) 0x00007FFF60000000ULL)
#define VM_LIB64_SHR_TEXT	((user_addr_t) 0x00007FFF80000000ULL)

#define VM_MAX_PAGE_ADDRESS	((user_addr_t) 0x00007FFFFFE00000ULL)

#define VM_MAX_USER_PAGE_ADDRESS ((user_addr_t)0x00007FFFFFFFF000ULL)

#define MACH_VM_MIN_ADDRESS		((mach_vm_offset_t) 0)
#define MACH_VM_MAX_ADDRESS		((mach_vm_offset_t) VM_MAX_PAGE_ADDRESS)

#define VM_MIN_ADDRESS		((vm_offset_t) 0)
#define VM_USRSTACK32		((vm_offset_t) 0xC0000000)	
#define VM_MAX_ADDRESS		((vm_offset_t) 0xFFE00000)

#ifdef	KERNEL_PRIVATE 

#define KB		(1024ULL)		
#define MB		(1024*KB)
#define GB		(1024*MB)

#define	K32_MAXMEM	(32*GB)
#define	K64_MAXMEM	(96*GB)
#if defined(__i386__)
#define KERNEL_MAXMEM	K32_MAXMEM
#else
#define KERNEL_MAXMEM	K64_MAXMEM
#endif

#if defined(__i386__)

#define KERNEL_IMAGE_TO_PHYS(x) (x)
#define VM_MIN_KERNEL_ADDRESS		((vm_offset_t) 0x00001000U)
#define VM_MIN_KERNEL_AND_KEXT_ADDRESS	VM_MIN_KERNEL_ADDRESS
#define VM_MAX_KERNEL_ADDRESS		((vm_offset_t) 0xFE7FFFFFU)

#elif defined(__x86_64__)

#define KERNEL_IMAGE_TO_PHYS(x) (x)
#define VM_MIN_KERNEL_ADDRESS		((vm_offset_t) 0xFFFFFF8000000000UL)
#define VM_MIN_KERNEL_PAGE		((ppnum_t)0)
#define VM_MIN_KERNEL_AND_KEXT_ADDRESS	(VM_MIN_KERNEL_ADDRESS - 0x80000000ULL)
#define VM_MAX_KERNEL_ADDRESS		((vm_offset_t) 0xFFFFFFFFFFFFEFFFUL)
#define VM_MAX_KERNEL_ADDRESS_EFI32	((vm_offset_t) 0xFFFFFF80FFFFEFFFUL)
#define KEXT_ALLOC_MAX_OFFSET (2 * 1024 * 1024 * 1024UL)
#define KEXT_ALLOC_BASE(x)  ((x) - KEXT_ALLOC_MAX_OFFSET)
#define KEXT_ALLOC_SIZE(x)  (KEXT_ALLOC_MAX_OFFSET - (x))

#define VM_KERNEL_IS_KEXT(_o)						       \
                (((vm_offset_t)(_o) >= VM_MIN_KERNEL_AND_KEXT_ADDRESS) &&      \
                 ((vm_offset_t)(_o) <  VM_MIN_KERNEL_ADDRESS))

#else
#error unsupported architecture
#endif

#define KERNEL_STACK_SIZE	(I386_PGBYTES*4)

#define VM_MAP_MIN_ADDRESS	MACH_VM_MIN_ADDRESS
#define VM_MAP_MAX_ADDRESS	MACH_VM_MAX_ADDRESS

#define	INTSTACK_SIZE	(I386_PGBYTES*4)

#ifdef	MACH_KERNEL_PRIVATE

#define VM32_SUPPORT			1
#define VM32_MIN_ADDRESS		((vm32_offset_t) 0)
#define VM32_MAX_ADDRESS		((vm32_offset_t) (VM_MAX_PAGE_ADDRESS & 0xFFFFFFFF))

#if defined(__i386__)

#define	KALLOC_MINSIZE		16	
#define	KALLOC_LOG2_MINALIGN	4	

#define LINEAR_KERNEL_ADDRESS	((vm_offset_t) 0x00000000)

#define VM_MIN_KERNEL_LOADED_ADDRESS	((vm_offset_t) 0x00000000U)
#define VM_MAX_KERNEL_LOADED_ADDRESS	((vm_offset_t) 0x1FFFFFFFU)

#define NCOPY_WINDOWS 4

#elif defined(__x86_64__)

#define	KALLOC_MINSIZE		16	
#define	KALLOC_LOG2_MINALIGN	4	

#define LINEAR_KERNEL_ADDRESS	((vm_offset_t) 0x00000000)

#define VM_MIN_KERNEL_LOADED_ADDRESS	((vm_offset_t) 0xFFFFFF8000000000UL)
#define VM_MAX_KERNEL_LOADED_ADDRESS	((vm_offset_t) 0xFFFFFF801FFFFFFFUL)

#define NCOPY_WINDOWS 0

#else
#error unsupported architecture
#endif

#define trunc_i386_to_vm(p)	(atop(trunc_page(i386_ptob(p))))
#define round_i386_to_vm(p)	(atop(round_page(i386_ptob(p))))
#define vm_to_i386(p)		(i386_btop(ptoa(p)))

#define PMAP_SET_CACHE_ATTR(mem, object, cache_attr, batch_pmap_op)	\
	MACRO_BEGIN							\
		pmap_set_cache_attributes((mem)->phys_page, (cache_attr));	\
		(object)->set_cache_attr = TRUE;				\
		(void) batch_pmap_op;					\
	MACRO_END							

#define PMAP_BATCH_SET_CACHE_ATTR(object, user_page_list, cache_attr, num_pages, batch_pmap_op)\
	MACRO_BEGIN							\
	(void) user_page_list;						\
	(void) num_pages;						\
	(void) batch_pmap_op;						\
	MACRO_END

#define IS_USERADDR64_CANONICAL(addr)			\
	((addr) < (VM_MAX_USER_PAGE_ADDRESS + PAGE_SIZE))

#endif	

#endif	

#endif	
