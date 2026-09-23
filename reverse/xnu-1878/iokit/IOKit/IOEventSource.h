

#ifndef _IOKIT_IOEVENTSOURCE_H
#define _IOKIT_IOEVENTSOURCE_H

#include <sys/cdefs.h>

#include <libkern/c++/OSObject.h>

#include <IOKit/IOLib.h>
#include <IOKit/system.h>
#include <IOKit/IOWorkLoop.h>

#if IOKITSTATS
#include <IOKit/IOStatisticsPrivate.h>
#endif

__BEGIN_DECLS
#include <mach/clock_types.h>
#include <kern/clock.h>
__END_DECLS

class IOEventSource : public OSObject
{
    OSDeclareAbstractStructors(IOEventSource)
    friend class IOWorkLoop;
#if IOKITSTATS
    friend class IOStatistics;
#endif

public:

    typedef void (*Action)(OSObject *owner, ...);

 #define IOEventSourceAction IOEventSource::Action

protected:

    IOEventSource *eventChainNext;

    OSObject *owner;

    Action action;

    bool enabled;

    IOWorkLoop *workLoop;

    void *refcon;

    
    struct ExpansionData {
#if IOKITSTATS
	    struct IOEventSourceCounter *counter;
#else
	    void *iokitstatsReserved;
#endif
	};

    ExpansionData *reserved;

    virtual bool init(OSObject *owner, IOEventSource::Action action = 0);

    virtual void free( void );

    virtual bool checkForWork();

    virtual void setWorkLoop(IOWorkLoop *workLoop);

    virtual void setNext(IOEventSource *next);

    virtual IOEventSource *getNext() const;

protected:
    
    void signalWorkAvailable();
    void openGate();
    void closeGate();
    bool tryCloseGate();
    int sleepGate(void *event, UInt32 type);
	int sleepGate(void *event, AbsoluteTime deadline, UInt32 type);
    void wakeupGate(void *event, bool oneThread);

public:

    virtual void setAction(IOEventSource::Action action);

    virtual IOEventSource::Action getAction() const;

    virtual void enable();

    virtual void disable();

    virtual bool isEnabled() const;

    virtual IOWorkLoop *getWorkLoop() const;

    virtual bool onThread() const;

private:
    OSMetaClassDeclareReservedUnused(IOEventSource, 0);
    OSMetaClassDeclareReservedUnused(IOEventSource, 1);
    OSMetaClassDeclareReservedUnused(IOEventSource, 2);
    OSMetaClassDeclareReservedUnused(IOEventSource, 3);
    OSMetaClassDeclareReservedUnused(IOEventSource, 4);
    OSMetaClassDeclareReservedUnused(IOEventSource, 5);
    OSMetaClassDeclareReservedUnused(IOEventSource, 6);
    OSMetaClassDeclareReservedUnused(IOEventSource, 7);
};

#endif 
