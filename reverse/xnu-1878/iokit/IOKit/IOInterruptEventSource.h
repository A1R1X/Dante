

#ifndef _IOKIT_IOINTERRUPTEVENTSOURCE_H
#define _IOKIT_IOINTERRUPTEVENTSOURCE_H

#include <IOKit/IOEventSource.h>

class IOService;

class IOInterruptEventSource : public IOEventSource
{
    OSDeclareDefaultStructors(IOInterruptEventSource)

public:

    typedef void (*Action)(OSObject *, IOInterruptEventSource *, int count);

#define IOInterruptEventAction IOInterruptEventSource::Action

protected:

    IOService *provider;

    int intIndex;

    volatile unsigned int producerCount;

    unsigned int consumerCount;

    bool autoDisable;

    bool explicitDisable;

    
    struct ExpansionData { };

    ExpansionData *reserved;

    virtual void free();

    virtual bool checkForWork();

    virtual void setWorkLoop(IOWorkLoop *inWorkLoop);

public:

    static IOInterruptEventSource *
	interruptEventSource(OSObject *owner,
			     Action action,
			     IOService *provider = 0,
			     int intIndex = 0);

    virtual bool init(OSObject *owner,
                      Action action,
		      IOService *provider = 0,
		      int intIndex = 0);

    virtual void enable();

    virtual void disable();

    virtual const IOService *getProvider() const;

    virtual int getIntIndex() const;

    virtual bool getAutoDisable() const;

    virtual void interruptOccurred(void *, IOService *nub, int ind);

    virtual void normalInterruptOccurred(void *, IOService *nub, int ind);

    virtual void disableInterruptOccurred(void *, IOService *nub, int ind);
    

    IOReturn warmCPU(uint64_t abstime);

private:
    IOReturn registerInterruptHandler(IOService *inProvider, int inIntIndex);

private:
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 0);
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 1);
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 2);
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 3);
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 4);
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 5);
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 6);
    OSMetaClassDeclareReservedUnused(IOInterruptEventSource, 7);
};

#endif 
