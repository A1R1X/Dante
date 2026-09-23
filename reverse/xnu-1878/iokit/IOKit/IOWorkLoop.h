

#ifndef __IOKIT_IOWORKLOOP_H
#define __IOKIT_IOWORKLOOP_H

#include <libkern/c++/OSObject.h>
#include <IOKit/IOReturn.h>
#include <IOKit/IOLib.h>
#include <IOKit/IOLocks.h>

#include <IOKit/system.h>

#if IOKITSTATS
#include <IOKit/IOStatisticsPrivate.h>
#endif

class IOEventSource;
class IOTimerEventSource;
class IOCommandGate;

class IOWorkLoop : public OSObject
{
    OSDeclareDefaultStructors(IOWorkLoop)

public:

    typedef IOReturn (*Action)(OSObject *target,
			       void *arg0, void *arg1,
			       void *arg2, void *arg3);
    enum {
	kPreciousStack = 0x00000001
    };

private:

    static void threadMainContinuation(IOWorkLoop *self);
	

	bool eventSourcePerformsWork(IOEventSource *inEventSource);
	
protected:

    
    typedef enum { mAddEvent, mRemoveEvent } maintCommandEnum;

    IORecursiveLock *gateLock;

    IOEventSource *eventChain;

    IOCommandGate *controlG;

    IOSimpleLock *workToDoLock;

    IOThread workThread;

    volatile bool workToDo;

    bool loopRestart;

    
    struct ExpansionData {
	IOOptionBits options;
	IOEventSource *passiveEventChain;
#if DEBUG
	void * allocationBacktrace[16];
#endif 
#if IOKITSTATS
	struct IOWorkLoopCounter *counter;
#else
	void *iokitstatsReserved;
#endif
    };

    ExpansionData *reserved;

    virtual IOReturn _maintRequest(void *command, void *data, void *, void *);

    virtual void free();

    virtual void threadMain();

public:

    static IOWorkLoop *workLoop();

    static IOWorkLoop *workLoopWithOptions(IOOptionBits options);

    virtual bool init();

    virtual IOThread getThread() const;

    virtual bool onThread() const;

    virtual bool inGate() const;
    

    virtual IOReturn addEventSource(IOEventSource *newEvent);

    virtual IOReturn removeEventSource(IOEventSource *toRemove);

    virtual void enableAllEventSources() const;

    virtual void disableAllEventSources() const;

    virtual void enableAllInterrupts() const;

    virtual void disableAllInterrupts() const;

protected:
    
    friend class IOEventSource;
    friend class IOTimerEventSource;
#if IOKITSTATS
    friend class IOStatistics;
#endif
    virtual void signalWorkAvailable();
    virtual void openGate();
    virtual void closeGate();
    virtual bool tryCloseGate();
    virtual int  sleepGate(void *event, UInt32 interuptibleType);
    virtual void wakeupGate(void *event, bool oneThread);

public:
    

    virtual IOReturn runAction(Action action, OSObject *target,
			       void *arg0 = 0, void *arg1 = 0,
			       void *arg2 = 0, void *arg3 = 0);

    virtual bool runEventSources();

protected:
    
    virtual int sleepGate(void *event, AbsoluteTime deadline, UInt32 interuptibleType);

protected:
#if __LP64__
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 0);
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 1);
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 2);
#else
    OSMetaClassDeclareReservedUsed(IOWorkLoop, 0);
    OSMetaClassDeclareReservedUsed(IOWorkLoop, 1);
    OSMetaClassDeclareReservedUsed(IOWorkLoop, 2);
#endif
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 3);
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 4);
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 5);
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 6);
    OSMetaClassDeclareReservedUnused(IOWorkLoop, 7);
};

#endif 
