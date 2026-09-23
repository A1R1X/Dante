

#ifndef _IOSYNCER_H
#define _IOSYNCER_H

#include <libkern/c++/OSObject.h>
#include <IOKit/IOTypes.h>
#include <IOKit/IOLocks.h>

class IOSyncer : public OSObject
{
    OSDeclareDefaultStructors(IOSyncer)

private:
    
    IOSimpleLock *guardLock;
    volatile bool threadMustStop;
    IOReturn fResult;
    virtual void free();
    virtual void privateSignal();

public:

    static IOSyncer * create(bool twoRetains = true)
	APPLE_KEXT_DEPRECATED;

    virtual bool init(bool twoRetains)
	APPLE_KEXT_DEPRECATED;
    virtual void reinit()
	APPLE_KEXT_DEPRECATED;
    virtual IOReturn wait(bool autoRelease = true)
	APPLE_KEXT_DEPRECATED;
    virtual void signal(IOReturn res = kIOReturnSuccess,
					bool autoRelease = true)
	APPLE_KEXT_DEPRECATED;
};

#endif 

