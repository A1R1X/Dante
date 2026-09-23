

 

#ifndef _IOPMROOTDOMAINIOCTLS_H_
#define _IOPMROOTDOMAINIOCTLS_H_

#include <sys/ioccom.h>
#include <i386/pmCPU.h>

#define PMIOCGETVARIDINFO	_IOW('P', 25, uint64_t)
#define PMIOCGETVARNAMEINFO	_IOW('P', 26, uint64_t)
#define PMIOCSETVARINFO		_IOW('P', 27, uint64_t)

#pragma pack(4)

#define PMVARNAMELEN	16

typedef enum
{
    vUnknown		= 0,		
    vBool		= 1,		
    vInt		= 2,		
    vUInt		= 3,		
    vChars		= 4,		
    vInvalid		= -1		
} pmioctlVarType_t;

typedef struct pmioctlVaribleInfo
{
    uint32_t		varID;		
    uint8_t		varName[PMVARNAMELEN+1];
    pmioctlVarType_t	varType;	
    uint64_t		varInitValue;	
    uint64_t		varCurValue;	
} pmioctlVariableInfo_t;

#pragma pack()

#endif 
