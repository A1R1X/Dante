

#include <i386/tss.h>
#include <i386/pmap.h>
#include <mach_kdb.h>

#ifdef __i386__
struct i386_tss	master_ktss
	__attribute__ ((section ("__DESC, master_ktss")))
	__attribute__ ((aligned (4096))) = {
	0,				
	0,				
	KERNEL_DS,			
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	KERNEL_LDT,			
	0,				
	0x0FFF				

};
#endif

struct sysenter_stack master_sstk
	__attribute__ ((section ("__DESC, master_sstk")))
	__attribute__ ((aligned (16)))  = { {0}, 0 };

#ifdef X86_64
struct x86_64_tss master_ktss64 __attribute__ ((aligned (4096))) = {
	.io_bit_map_offset = 0x0FFF,
};
#endif	

#ifdef __i386__

struct i386_tss	master_dftss
	__attribute__ ((section ("__DESC, master_dftss")))
	__attribute__ ((aligned (4096))) = {
	0,				
	(int) &df_task_stack_end - 4,	
	KERNEL_DS,			
	0,				
	0,				
	0,				
	0,				
	(int) IdlePDPT,				
	(int) &df_task_start,		
	0,				
	0,				
	0,				
	0,				
	0,				
	(int) &df_task_stack_end - 4,	
	0,				
	0,				
	0,				
	KERNEL_DS,			
	KERNEL32_CS,			
	KERNEL_DS,			
	KERNEL_DS,			
	KERNEL_DS,			
	CPU_DATA_GS,			
	KERNEL_LDT,			
	0,				
	0x0FFF				

};

struct i386_tss	master_mctss
	__attribute__ ((section ("__DESC, master_mctss")))
	__attribute__ ((aligned (4096))) = {
	0,				
	(int) &mc_task_stack_end - 4,	
	KERNEL_DS,			
	0,				
	0,				
	0,				
	0,				
	(int) IdlePDPT,				
	(int) &mc_task_start,		
	0,				
	0,				
	0,				
	0,				
	0,				
	(int) &mc_task_stack_end - 4,	
	0,				
	0,				
	0,				
	KERNEL_DS,			
	KERNEL32_CS,			
	KERNEL_DS,			
	KERNEL_DS,			
	KERNEL_DS,			
	CPU_DATA_GS,			
	KERNEL_LDT,			
	0,				
	0x0FFF				

};

#if	MACH_KDB

struct i386_tss	master_dbtss
	__attribute__ ((section ("__DESC, master_dbtss")))
	__attribute__ ((aligned (4096))) = {
	0,				
	0,				
	KERNEL_DS,			
	0,				
	0,				
	0,				
	0,				
	(int) IdlePDPT,		
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	0,				
	KERNEL_DS,			
	KERNEL32_CS,			
	KERNEL_DS,			
	KERNEL_DS,			
	KERNEL_DS,			
	KERNEL_DS,			
	KERNEL_LDT,			
	0,				
	0x0FFF				

};

#endif	
#endif
