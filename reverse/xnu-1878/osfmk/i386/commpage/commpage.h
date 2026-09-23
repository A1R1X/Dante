

#ifndef _I386_COMMPAGE_H
#define _I386_COMMPAGE_H

#ifndef	__ASSEMBLER__
#include <stdint.h>
#include <mach/boolean.h>
#include <mach/vm_types.h>
#include <machine/cpu_capabilities.h>
#endif 

#define	MP_SPIN_TRIES	1000

#define	_COMM_PAGE_32_TO_64( ADDRESS )	( ADDRESS + _COMM_PAGE64_START_ADDRESS - _COMM_PAGE32_START_ADDRESS )

#ifdef	__ASSEMBLER__

#define COMMPAGE_DESCRIPTOR_NAME(label)  _commpage_ ## label

#if defined (__i386__)

#define COMMPAGE_DESCRIPTOR_FIELD_POINTER .long
#define COMMPAGE_DESCRIPTOR_REFERENCE(label) \
	.long COMMPAGE_DESCRIPTOR_NAME(label)

#elif defined (__x86_64__)

#define COMMPAGE_DESCRIPTOR_FIELD_POINTER .quad
#define COMMPAGE_DESCRIPTOR_REFERENCE(label) \
	.quad COMMPAGE_DESCRIPTOR_NAME(label)

#else
#error unsupported architecture
#endif

#define COMMPAGE_FUNCTION_START(label,codetype,alignment) \
.text								;\
.code ## codetype						;\
.align alignment, 0x90						;\
L ## label ## :

#define	COMMPAGE_DESCRIPTOR(label,address,must,cant)	\
L ## label ## _end:						;\
.set L ## label ## _size, L ## label ## _end - L ## label	;\
.const_data							;\
.private_extern COMMPAGE_DESCRIPTOR_NAME(label)			;\
COMMPAGE_DESCRIPTOR_NAME(label) ## :				;\
    COMMPAGE_DESCRIPTOR_FIELD_POINTER	L ## label 		;\
    .long				L ## label ## _size	;\
    .long				address			;\
    .long				must			;\
    .long				cant			;\
.text

#define COMMPAGE_CALL(target,from,start)			\
	COMMPAGE_CALL_INTERNAL(target,from,start,__LINE__)

#define COMMPAGE_CALL_INTERNAL(target,from,start,unique)	\
	.byte 0xe8						;\
.set UNIQUEID(unique), L ## start - . + target - from - 4	;\
	.long	UNIQUEID(unique)

#define UNIQUEID(name)	L ## name

#else 

 
typedef	struct	commpage_descriptor	{
    void		*code_address;				
    uint32_t	 	code_length;				
    uint32_t		commpage_address;			
    uint32_t		musthave;				
    uint32_t		canthave;				
} commpage_descriptor;

typedef	volatile struct	commpage_time_data	{
	uint64_t	nt_tsc_base;				
	uint32_t	nt_scale;				
	uint32_t	nt_shift;				
	uint64_t	nt_ns_base;				
	uint32_t	nt_generation;				
	uint32_t	gtod_generation;			
	uint64_t	gtod_ns_base;				
	uint64_t	gtod_sec_base;				
} commpage_time_data;

extern	char	*commPagePtr32;				
extern	char	*commPagePtr64;				

extern	void	commpage_set_timestamp(uint64_t abstime, uint64_t secs);
extern	void	commpage_disable_timestamp( void );
extern  void	commpage_set_nanotime(uint64_t tsc_base, uint64_t ns_base, uint32_t scale, uint32_t shift);
extern	void	commpage_set_memory_pressure(unsigned int  pressure);
extern	void	commpage_set_spin_count(unsigned int  count);
extern	void	commpage_sched_gen_inc(void);
extern	void	commpage_update_active_cpus(void);

extern	uint32_t	commpage_is_in_pfz32(uint32_t);
extern	uint32_t	commpage_is_in_pfz64(addr64_t);

#endif	

#endif 
