

#ifndef	_LOW_MEMORY_GLOBALS_H_
#define	_LOW_MEMORY_GLOBALS_H_

#if defined(__x86_64__)
#include <x86_64/lowglobals.h>
#elif !defined(__i386__)
#error	Wrong architecture - this file is meant for i386
#endif

#include <mach/mach_types.h>
#include <mach/vm_types.h>
#include <mach/machine/vm_types.h>
#include <mach/vm_prot.h>

 

 
#pragma pack(4)		
typedef struct lowglo {

	unsigned char	lgVerCode[8];		
	unsigned long long lgZero;		
	uint32_t	lgRsv010;		
	uint32_t	lgCHUDXNUfnStart;	

	uint32_t	lgRsv018;		
	uint32_t	lgVersion;		
	uint32_t	lgRsv020[280];		
	uint32_t	lgKmodptr;		
	uint32_t	lgTransOff;		
	uint32_t	lgReadIO;		
	uint32_t	lgDevSlot1;		
	uint32_t	lgDevSlot2;		
	uint32_t	lgOSVersion;		
	uint32_t	lgRebootFlag;		
	uint32_t        lgManualPktAddr;        
	uint32_t	lgRsv49C[728];		
} lowglo;
#pragma pack()
extern lowglo lowGlo;
#endif 
