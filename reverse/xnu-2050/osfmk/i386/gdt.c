

#include <i386/seg.h>

struct real_descriptor master_gdt[GDTSZ]
#if __x86_64__
	__attribute__((section("__HIB,__desc")))
#else
	__attribute__((section("__INITGDT,__DATA")))
#endif
	__attribute__((aligned(CPU_CACHE_SIZE))) = {
	[SEL_TO_INDEX(KERNEL32_CS)] = MAKE_REAL_DESCRIPTOR(	 
		0,
		0xfffff,
		SZ_32|SZ_G,
		ACC_P|ACC_PL_K|ACC_CODE_R
	),
	[SEL_TO_INDEX(KERNEL_DS)] = MAKE_REAL_DESCRIPTOR(	
		0,
		0xfffff,
		SZ_32|SZ_G,
		ACC_P|ACC_PL_K|ACC_DATA_W
	),
	[SEL_TO_INDEX(KERNEL64_CS)] = MAKE_REAL_DESCRIPTOR(	 
		0,
		0xfffff,
		SZ_64|SZ_G,
		ACC_P|ACC_PL_K|ACC_CODE_R
	),
	[SEL_TO_INDEX(KERNEL64_SS)] = MAKE_REAL_DESCRIPTOR(	 
		0,
		0xfffff,
		SZ_32|SZ_G,
		ACC_P|ACC_PL_K|ACC_DATA_W
	),
#ifdef __x86_64__
	[SEL_TO_INDEX(USER_CS)] = MAKE_REAL_DESCRIPTOR(	
		0,
		0xfffff,
 		SZ_32|SZ_G,
		ACC_P|ACC_PL_U|ACC_CODE_R
	),
	[SEL_TO_INDEX(USER_DS)] = MAKE_REAL_DESCRIPTOR(	
		0,
		0xfffff,
		SZ_32|SZ_G,
		ACC_P|ACC_PL_U|ACC_DATA_W
	),
	[SEL_TO_INDEX(USER64_CS)] = MAKE_REAL_DESCRIPTOR(	
		0,
		0xfffff,
		SZ_64|SZ_G,
		ACC_P|ACC_PL_U|ACC_CODE_R
	),
#endif
};
