

#ifndef _I386_LOWMEM_H_
#define _I386_LOWMEM_H_

#ifdef __APPLE_API_PRIVATE

#define I386_KERNEL_IMAGE_BASE_PAGE	0x100

#if defined(__i386__)
#define I386_LOWMEM_RESERVED		0x18

#define I386_HIB_PAGETABLE		0x13
#define I386_HIB_PAGETABLE_COUNT	5

#elif defined(__x86_64__)

#define I386_LOWMEM_RESERVED		3
#endif

#endif 

#endif 
