

#ifndef _IOKIT_APPLENMI_H
#define _IOKIT_APPLENMI_H

#include <IOKit/IOService.h>
#include <IOKit/IOInterrupts.h>

enum
{
    kExtInt9_NMIIntSource      = 0x800506E0,
    kNMIIntLevelMask           = 0x00004000,
    kNMIIntMask                = 0x00000080
};

class AppleNMI : public IOService
{
  OSDeclareDefaultStructors(AppleNMI);

private:
  bool enable_debugger;
  bool mask_NMI;

  struct ExpansionData { };
  ExpansionData * reserved;	

public:
  IOService *rootDomain;
  virtual bool start(IOService *provider);
  virtual IOReturn initNMI(IOInterruptController *parentController, OSData *parentSource);
  virtual IOReturn handleInterrupt(void *refCon, IOService *nub, int source);

  
  virtual IOReturn powerStateWillChangeTo(IOPMPowerFlags, unsigned long, IOService*);

  OSMetaClassDeclareReservedUnused(AppleNMI,  0);
  OSMetaClassDeclareReservedUnused(AppleNMI,  1);
  OSMetaClassDeclareReservedUnused(AppleNMI,  2);
  OSMetaClassDeclareReservedUnused(AppleNMI,  3);
};

#endif 
