

#ifndef	_I386_POSTCODE_H_
#define	_I386_POSTCODE_H_

#define	POSTPORT 0x80

#define	SPINCOUNT	300000000
#define CPU_PAUSE()	rep; nop

#if DEBUG

#if POSTCODE_DELAY
#define POSTCODE_AL			\
        outb    %al,$(POSTPORT);	\
	movl	$(SPINCOUNT), %eax;	\
1:					\
	CPU_PAUSE();			\
	decl	%eax;			\
	jne	1b
#define POSTCODE_AX			\
        outw    %ax,$(POSTPORT);	\
	movl	$(SPINCOUNT), %eax;	\
1:					\
	CPU_PAUSE();			\
	decl	%eax;			\
	jne	1b
#else
#define POSTCODE_AL			\
        outb    %al,$(POSTPORT)
#define POSTCODE_AX			\
        outw    %ax,$(POSTPORT)
#endif 

#define POSTCODE(XX)			\
	mov	$(XX), %al;		\
	POSTCODE_AL

#define POSTCODE2(XXXX)			\
	mov	$(XXXX), %ax;		\
	POSTCODE_AX

 
#define	POSTCODE_SAVE_EAX(XX)		\
	push	%eax;			\
	POSTCODE(XX);			\
	pop	%eax

 
#define POSTCODE32_EBX			\
	roll	$8, %ebx;		\
	movl	%ebx, %eax;		\
	POSTCODE_AL;			\
					\
	roll	$8, %ebx;		\
	movl	%ebx, %eax;		\
	POSTCODE_AL;			\
					\
	roll	$8, %ebx;		\
	movl	%ebx, %eax;		\
	POSTCODE_AL;			\
					\
	roll	$8, %ebx;		\
	movl	%ebx, %eax;		\
	POSTCODE_AL

#else	
#define POSTCODE_AL
#define POSTCODE_AX
#define POSTCODE(X)
#define POSTCODE2(X)
#define POSTCODE_SAVE_EAX(X)
#define POSTCODE32_EBX
#endif	

#define	_PSTART_ENTRY			0xFF
#define	_PSTART_RELOC			0xFE
#define	PSTART_ENTRY			0xFD
#define PSTART_PAGE_TABLES		0xFC
#if defined(__x86_64__)
#define PSTART_BEFORE_ID_MAP		0xFB
#else
#define PSTART_BEFORE_PAGING		0xFB
#endif
#define VSTART_ENTRY			0xFA
#define VSTART_STACK_SWITCH		0xF9
#define VSTART_BEFORE_PAGING		0xF8
#define VSTART_EXIT			0xF7
#define	I386_INIT_ENTRY			0xF6
#define	CPU_INIT_D			0xF5
#define	PE_INIT_PLATFORM_D		0xF4

#define	SLAVE_RSTART_ENTRY		0xEF
#define	SLAVE_REAL_TO_PROT_ENTRY	0xEE
#define	SLAVE_REAL_TO_PROT_EXIT		0xED
#define	SLAVE_STARTPROG_ENTRY		0xEC
#define	SLAVE_STARTPROG_EXIT		0xEB
#define	SLAVE_PSTART_ENTRY		0xEA
#define	SLAVE_PSTART_EXIT		0xE9
#if defined(__i386__)
#define	SLAVE_VSTART_ENTRY		0xE8
#define	SLAVE_VSTART_DESC_INIT		0xE7
#define	SLAVE_VSTART_STACK_SWITCH	0xE6
#define	SLAVE_VSTART_EXIT		0xE5
#endif
#define	I386_INIT_SLAVE			0xE4

#define	PANIC_DOUBLE_FAULT		0xDF	
#define	PANIC_MACHINE_CHECK		0xDE	
#define	MP_KDP_ENTER			0xDB	
#define	PANIC_HLT			0xD1	 
#define	NO_64BIT			0x64	

#define ACPI_WAKE_START_ENTRY		0xCF
#define ACPI_WAKE_PROT_ENTRY		0xCE
#define ACPI_WAKE_PAGED_ENTRY		0xCD

#define	CPU_IA32_ENABLE_ENTRY		0xBF
#define	CPU_IA32_ENABLE_EXIT		0xBE
#define ML_LOAD_DESC64_ENTRY		0xBD
#define ML_LOAD_DESC64_GDT		0xBC
#define ML_LOAD_DESC64_IDT		0xBB
#define ML_LOAD_DESC64_LDT		0xBA
#define ML_LOAD_DESC64_EXIT		0xB9
#define	CPU_IA32_DISABLE_ENTRY		0xB8
#define	CPU_IA32_DISABLE_EXIT		0xB7

#ifndef ASSEMBLER
inline static void
_postcode_delay(uint32_t	spincount)
{
	asm volatile("1:			\n\t"
	             "  rep; nop;		\n\t"	
		     "  decl %%eax;		\n\t"
		     "  jne 1b"
		     : : "a" (spincount));
}
inline static void
_postcode(uint8_t	xx)
{
	asm volatile("outb %0, %1" : : "a" (xx), "N" (POSTPORT));
}
inline static void
_postcode2(uint16_t	xxxx)
{
	asm volatile("outw %0, %1" : : "a" (xxxx), "N" (POSTPORT));
}
#if	DEBUG
inline static void
postcode(uint8_t	xx)
{
	_postcode(xx);
#if	POSTCODE_DELAY
	_postcode_delay(SPINCOUNT);
#endif
}
inline static void
postcode2(uint8_t	xxxx)
{
	_postcode2(xxxx);
#if	POSTCODE_DELAY
	_postcode_delay(SPINCOUNT);
#endif
}
#else
#define postcode(xx) do {} while(0)
#define postcode2(xxxx) do {} while(0)
#endif
#endif

#endif 
