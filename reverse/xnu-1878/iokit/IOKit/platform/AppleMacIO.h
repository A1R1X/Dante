

#ifndef _IOKIT_APPLEMACIO_H
#define _IOKIT_APPLEMACIO_H

#include <IOKit/IOService.h>

#include <IOKit/platform/AppleMacIODevice.h>

class AppleMacIO : public IOService
{
    OSDeclareAbstractStructors(AppleMacIO);

    IOService *		fNub;
    IOMemoryMap *	fMemory;

    struct ExpansionData { };
    ExpansionData *fReserved;
    
protected:
    virtual bool selfTest( void );

public:
    virtual bool start(	IOService * provider );

    virtual IOService * createNub( IORegistryEntry * from );

    virtual void processNub( IOService * nub );

    virtual void publishBelow( IORegistryEntry * root );

    virtual const char * deleteList( void );
    virtual const char * excludeList( void );

    virtual bool compareNubName( const IOService * nub, OSString * name,
				 OSString ** matched = 0 ) const;

    virtual IOReturn getNubResources( IOService * nub );

    OSMetaClassDeclareReservedUnused(AppleMacIO,  0);
    OSMetaClassDeclareReservedUnused(AppleMacIO,  1);
    OSMetaClassDeclareReservedUnused(AppleMacIO,  2);
    OSMetaClassDeclareReservedUnused(AppleMacIO,  3);
};

#endif 
