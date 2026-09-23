

#ifndef _IOKIT_IOCOMMANDGATE_H
#define _IOKIT_IOCOMMANDGATE_H

#include <IOKit/IOEventSource.h>

class IOCommandGate : public IOEventSource
{
    OSDeclareDefaultStructors(IOCommandGate)

public:

    typedef IOReturn (*Action)(OSObject *owner,
			       void *arg0, void *arg1,
			       void *arg2, void *arg3);

protected:

    
    struct ExpansionData { };

    ExpansionData *reserved;

public:

    static IOCommandGate *commandGate(OSObject *owner, Action action = 0);

    virtual bool init(OSObject *owner, Action action = 0);

    
    virtual void free();
    virtual void setWorkLoop(IOWorkLoop *inWorkLoop);

    virtual IOReturn runCommand(void *arg0 = 0, void *arg1 = 0,
				void *arg2 = 0, void *arg3 = 0);

    virtual IOReturn runAction(Action action,
			       void *arg0 = 0, void *arg1 = 0,
			       void *arg2 = 0, void *arg3 = 0);

    virtual IOReturn attemptCommand(void *arg0 = 0, void *arg1 = 0,
                                    void *arg2 = 0, void *arg3 = 0);

    virtual IOReturn attemptAction(Action action,
                                   void *arg0 = 0, void *arg1 = 0,
                                   void *arg2 = 0, void *arg3 = 0);

    virtual IOReturn commandSleep(void *event,
                                  UInt32 interruptible = THREAD_ABORTSAFE);

    virtual void commandWakeup(void *event, bool oneThread = false);

    virtual void disable();

    virtual void enable();

    virtual IOReturn commandSleep(void *event,
								  AbsoluteTime deadline,
                                  UInt32 interruptible);

private:
#if __LP64__
    OSMetaClassDeclareReservedUnused(IOCommandGate, 0);
#else
    OSMetaClassDeclareReservedUsed(IOCommandGate, 0);
#endif
    OSMetaClassDeclareReservedUnused(IOCommandGate, 1);
    OSMetaClassDeclareReservedUnused(IOCommandGate, 2);
    OSMetaClassDeclareReservedUnused(IOCommandGate, 3);
    OSMetaClassDeclareReservedUnused(IOCommandGate, 4);
    OSMetaClassDeclareReservedUnused(IOCommandGate, 5);
    OSMetaClassDeclareReservedUnused(IOCommandGate, 6);
    OSMetaClassDeclareReservedUnused(IOCommandGate, 7);
};

#endif 
