

#ifndef	_I386_SEG_H_
#define	_I386_SEG_H_
#ifdef MACH_KERNEL
#include <mach_kdb.h>
#else
#define	MACH_KDB 0
#endif	
#ifndef __ASSEMBLER__
#include <stdint.h>
#include <mach/vm_types.h>
#include <architecture/i386/sel.h>

static inline uint16_t
sel_to_selector(sel_t	sel)
{
    union {
	sel_t		sel;
	uint16_t	selector;
    } tconv;
    
    tconv.sel = sel;
    
    return (tconv.selector);
}

static inline sel_t
selector_to_sel(uint16_t selector)
{
    union {
	uint16_t	selector;
	sel_t		sel;
    } tconv;
    
    tconv.selector = selector;
    
    return (tconv.sel);
}

#define LDTSZ		8192		
#define	LDTSZ_MIN	SEL_TO_INDEX(USER_SETTABLE)
					

#if	MACH_KDB
#define	GDTSZ		20
#else
#define	GDTSZ		19
#endif

#ifdef __x86_64__
#define PROT_MODE_GDT_SIZE 48 
#endif

#define	IDTSZ		256

#include <sys/cdefs.h>

struct real_descriptor {
	uint32_t	limit_low:16,	
			base_low:16,	
			base_med:8,	
			access:8,	
			limit_high:4,	
			granularity:4,	
			base_high:8;	
};
struct real_descriptor64 {
	uint32_t	limit_low16:16,	
			base_low16:16,	
			base_med8:8,	
			access8:8,	
			limit_high4:4,	
			granularity4:4,	
			base_high8:8,	
			base_top32:32,	
			reserved32:32;	
};
struct real_gate {
	uint32_t	offset_low:16,	
			selector:16,
			word_count:8,
			access:8,
			offset_high:16;	
};
struct real_gate64 {
	uint32_t	offset_low16:16,	
			selector16:16,
			IST:3,
			zeroes5:5,
			access8:8,
			offset_high16:16,	
			offset_top32:32,	
			reserved32:32;		
};

#define MAKE_REAL_DESCRIPTOR(base,lim,gran,acc) { \
	.limit_low = lim & 0xffff, \
	.limit_high = (lim >> 16) & 0xf, \
	.base_low = base & 0xffff, \
	.base_med = (base >> 16) & 0xff, \
	.base_high = (base >> 24) & 0xff, \
	.access = acc, \
	.granularity = gran \
}

struct fake_descriptor {
	uint32_t	offset:32;		
	uint32_t	lim_or_seg:20;		
						
	uint32_t	size_or_wdct:4;		
						
	uint32_t	access:8;		
};
struct fake_descriptor64 {
	uint64_t	offset64;		
	uint32_t	lim_or_seg:20;		
						
	uint32_t	size_or_IST:4;		
						
	uint32_t	access:8;		
	uint32_t	reserved:32;		
};
#ifdef __i386__
#define	FAKE_UBER64(addr32)	{ (uint32_t) (addr32), KERNEL_UBER_BASE_HI32 }
#define	FAKE_COMPAT(addr32)	{ (uint32_t) (addr32), 0x0 }
#define	UBER64(addr32)		((addr64_t) (uintptr_t)addr32 + KERNEL_UBER_BASE)
#endif

extern struct fake_descriptor	master_idt[IDTSZ];
extern struct real_descriptor	master_gdt[GDTSZ];
extern struct real_descriptor	master_ldt[LDTSZ];
extern struct i386_tss		master_ktss;
extern struct sysenter_stack	master_sstk;

extern struct fake_descriptor64	master_idt64[IDTSZ];
extern struct x86_64_tss	master_ktss64;

__BEGIN_DECLS

extern char			df_task_stack[];
extern char			df_task_stack_end[];
extern struct i386_tss		master_dftss;
extern void			df_task_start(void);

extern char			mc_task_stack[];
extern char			mc_task_stack_end[];
extern struct i386_tss		master_mctss;
extern void			mc_task_start(void);

#if	MACH_KDB
extern char			db_task_stack_store[];
extern struct i386_tss		master_dbtss;
extern void			db_task_start(void);
#endif	

__END_DECLS

#endif	

#define	SZ_64		0x2			
#define	SZ_32		0x4			
#define	SZ_G		0x8			

#define	ACC_A		0x01			
#define	ACC_TYPE	0x1e			

#define	ACC_TYPE_SYSTEM	0x00			

#define	ACC_LDT		0x02			    
#define	ACC_CALL_GATE_16 0x04			    
#define	ACC_TASK_GATE	0x05			    
#define	ACC_TSS		0x09			    
#define	ACC_CALL_GATE	0x0c			    
#define	ACC_INTR_GATE	0x0e			    
#define	ACC_TRAP_GATE	0x0f			    

#define	ACC_TSS_BUSY	0x02			    

#define	ACC_TYPE_USER	0x10			

#define	ACC_DATA	0x10			    
#define	ACC_DATA_W	0x12			    
#define	ACC_DATA_E	0x14			    
#define	ACC_DATA_EW	0x16			    

#define	ACC_CODE	0x18			    
#define	ACC_CODE_R	0x1a			    
#define	ACC_CODE_C	0x1c			    
#define	ACC_CODE_CR	0x1e			    

#define	ACC_PL		0x60			
#define	ACC_PL_K	0x00			
#define	ACC_PL_U	0x60			
#define	ACC_P		0x80			

#define	SEL_LDTS	0x04			
#define	SEL_PL		0x03			
#define	SEL_PL_K	0x00			    
#define	SEL_PL_U	0x03			    

#define	sel_idx(sel)	(selector_to_sel(sel).index)
#define SEL_TO_INDEX(s)	((s)>>3)

#define NULL_SEG	0

#ifdef __i386__

#define	SYSENTER_CS	0x07		
#define	SYSENTER_DS	0x0f		
#define	USER_CS		0x17		

#define SYSENTER_TF_CS	(USER_CS|0x10000)
#define	USER_DS		0x1f		

#define	USER64_CS	0x27		

#define	USER64_DS	USER_DS		
#define	SYSCALL_CS	0x2f		
#define	USER_CTHREAD	0x37		
#define	USER_SETTABLE	0x3f		

#define	KERNEL32_CS	0x08		
#define	KERNEL_DS	0x10		
#define	KERNEL_LDT	0x18		
#define	KERNEL_LDT_2	0x20		
#define	KERNEL_TSS	0x28		
#define	KERNEL_TSS_2	0x30		

#define	MC_TSS		0x38		

#define	CPU_DATA_GS	0x48		

#define	DF_TSS		0x50		

#define	USER_LDT	0x58
#define	USER_TSS	0x60
#define	FPE_CS		0x68

#else 

#define KERNEL64_CS 	0x08		
#define SYSENTER_CS 	0x0b 		
#define	KERNEL64_SS	0x10		
#define USER_CS		0x1b		
#define USER_DS		0x23		
#define USER64_CS	0x2b		
#define USER64_DS	USER_DS		
#define KERNEL_LDT	0x30		
					
#define KERNEL_TSS	0x40		
					
#define KERNEL32_CS	0x50		
#define USER_LDT	0x58		
					
#define KERNEL_DS	0x68		

#endif

#ifdef __i386__
#if !defined(USER_WINDOW_SEL)
#define USER_WINDOW_SEL	0x70		
#define PHYS_WINDOW_SEL	0x78		
#endif
#define	KERNEL64_CS	0x80		
#define	KERNEL64_SS	0x88		
#else 
#define SYSENTER_TF_CS	(USER_CS|0x10000)
#define	SYSENTER_DS	KERNEL64_SS	
#endif

#if	MACH_KDB
#define	DEBUG_TSS	0x90		
#endif

#ifdef __x86_64__

#define	SYSCALL_CS	0x07		
#define	USER_CTHREAD	0x0f		
#define	USER_SETTABLE	0x1f		
#endif

#endif	
