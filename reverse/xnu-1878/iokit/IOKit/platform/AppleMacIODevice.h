

#ifndef _IOKIT_APPLEMACIODEVICE_H
#define _IOKIT_APPLEMACIODEVICE_H

#include <IOKit/IOService.h>

class AppleMacIODevice : public IOService
{
  OSDeclareDefaultStructors(AppleMacIODevice);

private:  
  struct ExpansionData { };
  ExpansionData *reserved;

public:
  virtual bool compareName( OSString * name, OSString ** matched = 0 ) const;
  virtual IOService *matchLocation(IOService *client);
  virtual IOReturn getResources( void );
    
  OSMetaClassDeclareReservedUnused(AppleMacIODevice,  0);
  OSMetaClassDeclareReservedUnused(AppleMacIODevice,  1);
  OSMetaClassDeclareReservedUnused(AppleMacIODevice,  2);
  OSMetaClassDeclareReservedUnused(AppleMacIODevice,  3);
};

#endif 
