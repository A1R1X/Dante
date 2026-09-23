

#include "dev/random/YarrowCoreLib/include/yarrowUtils.h"
#include <string.h>

void 
trashMemory(void* mem, int len)

{
	if(len == 0) {
		
		return;
	}
	
	
	
	memset(mem,0x00,len);
	memset(mem,0xFF,len);
	memset(mem,0x00,len);
}

