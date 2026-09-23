

 
#ifndef _I386_VMX_CPU_H_
#define _I386_VMX_CPU_H_

#include <mach/machine/vm_types.h>
#include <mach/boolean.h>
#include <i386/vmx/vmx_asm.h>

typedef struct vmx_specs {
	boolean_t	initialized;	
	boolean_t	vmx_present;	
	uint32_t	vmcs_id;	
	uint8_t		vmcs_mem_type;	
	uint16_t	vmcs_size;	
	boolean_t	act_halt;	
	boolean_t	act_shutdown;	
	boolean_t	act_SIPI;	
	boolean_t	act_CSTATE;	
	uint8_t		cr3_targs;	
	uint32_t	max_msrs;	
	uint32_t	mseg_id;	
	

	uint32_t	pin_exctls_0;	
	uint32_t	pin_exctls_1;	
	
	uint32_t	proc_exctls_0;	
	uint32_t	proc_exctls_1;	
	
	uint32_t	sec_exctls_0;	
	uint32_t	sec_exctls_1;	
	
	uint32_t	exit_ctls_0;	
	uint32_t	exit_ctls_1;	
	
	uint32_t	enter_ctls_0;	
	uint32_t	enter_ctls_1;	

	

	uint32_t	cr0_fixed_0;	
	uint32_t	cr0_fixed_1;	
	
	uint32_t	cr4_fixed_0;	
	uint32_t	cr4_fixed_1;	
} vmx_specs_t;

typedef struct vmx_cpu {
	vmx_specs_t	specs;		
	void		*vmxon_region;	
} vmx_cpu_t;

void vmx_get_specs(void);
void vmx_resume(void);
void vmx_suspend(void);

extern int __vmxoff(void);

extern int __vmxon(addr64_t v);

#endif	
