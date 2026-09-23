

#ifndef _IOKIT_IONVRAMCONTROLLER_H
#define _IOKIT_IONVRAMCONTROLLER_H

#include <IOKit/IOService.h>

class IONVRAMController: public IOService
{
  OSDeclareAbstractStructors(IONVRAMController);
  
public:
  virtual bool start(IOService *provider);
  
  virtual void sync(void);
  
  virtual IOReturn read(IOByteCount offset, UInt8 *buffer,
			IOByteCount length) = 0;
  virtual IOReturn write(IOByteCount offset, UInt8 *buffer,
			 IOByteCount length) = 0;
};

#endif 
