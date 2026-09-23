

#ifndef _IOWATCHDOGTIMER_H
#define _IOWATCHDOGTIMER_H

#include <IOKit/IOService.h>

class IOWatchDogTimer : public IOService
{
  OSDeclareAbstractStructors(IOWatchDogTimer);
  
protected:
  IONotifier *notifier;
  struct ExpansionData { };
  ExpansionData *reserved;
  
public:
  virtual bool start(IOService *provider);
  virtual void stop(IOService *provider);
  virtual IOReturn setProperties(OSObject *properties);
  virtual void setWatchDogTimer(UInt32 timeOut) = 0;
  
  OSMetaClassDeclareReservedUnused(IOWatchDogTimer,  0);
  OSMetaClassDeclareReservedUnused(IOWatchDogTimer,  1);
  OSMetaClassDeclareReservedUnused(IOWatchDogTimer,  2);
  OSMetaClassDeclareReservedUnused(IOWatchDogTimer,  3);
};

#endif 
