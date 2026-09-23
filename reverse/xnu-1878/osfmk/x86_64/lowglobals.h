

#ifndef	_LOW_MEMORY_GLOBALS_H_
#define	_LOW_MEMORY_GLOBALS_H_

#include <mach/mach_types.h>
#include <mach/vm_types.h>
#include <mach/machine/vm_types.h>
#include <mach/vm_prot.h>

#ifndef __x86_64__
#error	Wrong architecture - this file is meant for x86_64
#endif

 

 
#pragma pack(8)		
typedef struct lowglo {

	unsigned char	lgVerCode[8];		
	uint64_t	lgZero[2];				
	uint64_t	lgRsv010;				
	uint64_t	lgCHUDXNUfnStart;		
	uint64_t	lgRsv018;				
	uint64_t	lgVersion;				
	uint64_t	lgRsv020[280];			
	uint64_t	lgKmodptr;				
	uint64_t	lgTransOff;				
	uint64_t	lgReadIO;				
	uint64_t	lgDevSlot1;				
	uint64_t	lgDevSlot2;				
	uint64_t	lgOSVersion;			
	uint64_t	lgRebootFlag;			
	uint64_t	lgManualPktAddr;		

	uint64_t	lgRsv49C[217];			
} lowglo;
#pragma pack()
extern lowglo lowGlo;
#endif 
