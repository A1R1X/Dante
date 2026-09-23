

#include <IOKit/nvram/IONVRAMController.h>

enum {
  kNVRAMTypeNone = 0,
  kNVRAMTypeIOMem,
  kNVRAMTypePort,
  
  kNVRAMImageSize = 0x2000
};

class AppleNVRAM : public IONVRAMController
{
  OSDeclareDefaultStructors(AppleNVRAM);
  
private:
  UInt32         _nvramType;
  volatile UInt8 *_nvramData;
  volatile UInt8 *_nvramPort;
  
public:
  bool start(IOService *provider);
  
  virtual IOReturn read(IOByteCount offset, UInt8 *buffer,
			IOByteCount length);
  virtual IOReturn write(IOByteCount offset, UInt8 *buffer,
			 IOByteCount length);
};
