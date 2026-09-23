

#include <IOKit/IOService.h>
#include <IOKit/IOLib.h>

class testlibkmod : public IOService {
	OSDeclareDefaultStructors(testlibkmod);
    
	virtual IOService * probe(
							  IOService *provider, 
							  SInt32 *score );
    
};