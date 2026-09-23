

#include <IOKit/nvram/IONVRAMController.h>
#include <IOKit/IOPlatformExpert.h>

#define super IOService
OSDefineMetaClass(IONVRAMController, IOService);
OSDefineAbstractStructors(IONVRAMController, IOService);

bool IONVRAMController::start(IOService *provider)
{
  if(!super::start(provider)) return false;
  
  getPlatform()->registerNVRAMController(this);
  
  return true;
}

void IONVRAMController::sync(void)
{
}
