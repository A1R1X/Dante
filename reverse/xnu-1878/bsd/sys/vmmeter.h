

#ifndef _SYS_VMMETER_H_
#define	_SYS_VMMETER_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

struct vmmeter {
	

	unsigned int v_swtch;		
	unsigned int v_trap;		
	unsigned int v_syscall;	
	unsigned int v_intr;		
	unsigned int v_soft;		
	unsigned int v_faults;		
	

	unsigned int v_lookups;	
	unsigned int v_hits;		
	unsigned int v_vm_faults;	
	unsigned int v_cow_faults;	
	unsigned int v_swpin;		
	unsigned int v_swpout;		
	unsigned int v_pswpin;		
	unsigned int v_pswpout;	
	unsigned int v_pageins;	
	unsigned int v_pageouts;	
	unsigned int v_pgpgin;		
	unsigned int v_pgpgout;	
	unsigned int v_intrans;	
	unsigned int v_reactivated;	
	unsigned int v_rev;		
	unsigned int v_scan;		
	unsigned int v_dfree;		
	unsigned int v_pfree;		
	unsigned int v_zfod;		
	unsigned int v_nzfod;		
	

	unsigned int v_page_size;	
	unsigned int v_kernel_pages;	
	unsigned int v_free_target;	
	unsigned int v_free_min;	
	unsigned int v_free_count;	
	unsigned int v_wire_count;	
	unsigned int v_active_count;	
	unsigned int v_inactive_target; 
	unsigned int v_inactive_count;  
};

struct vmtotal
{
	int16_t	t_rq;		
	int16_t	t_dw;		
	int16_t	t_pw;		
	int16_t	t_sl;		
	int16_t	t_sw;		
	int32_t	t_vm;		
	int32_t	t_avm;		
	int32_t	t_rm;		
	int32_t	t_arm;		
	int32_t	t_vmshr;	
	int32_t	t_avmshr;	
	int32_t	t_rmshr;	
	int32_t	t_armshr;	
	int32_t	t_free;		
};
#ifdef KERNEL
extern struct	vmtotal total;
#endif

#endif 

#endif 
