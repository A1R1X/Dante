

#ifndef _IOTIMEREVENTSOURCE
#define _IOTIMEREVENTSOURCE

#include <sys/cdefs.h>

__BEGIN_DECLS
#include <kern/clock.h>
__END_DECLS

#include <IOKit/IOEventSource.h>
#include <IOKit/IOTypes.h>

class IOTimerEventSource : public IOEventSource
{
    OSDeclareDefaultStructors(IOTimerEventSource)

protected:

    void *calloutEntry;

    AbsoluteTime abstime;

    
    struct ExpansionData
    {
        SInt32	     calloutGeneration;
        IOWorkLoop * workLoop;
    };

    ExpansionData *reserved;

    static void timeout(void *self);

    virtual void setTimeoutFunc();

    virtual void free();

    virtual void setWorkLoop(IOWorkLoop *workLoop);

public:

    typedef void (*Action)(OSObject *owner, IOTimerEventSource *sender);

    static IOTimerEventSource *
	timerEventSource(OSObject *owner, Action action = 0);

    virtual bool init(OSObject *owner, Action action = 0);

    virtual void enable();

    virtual void disable();

    virtual IOReturn setTimeoutTicks(UInt32 ticks);

    virtual IOReturn setTimeoutMS(UInt32 ms);

    virtual IOReturn setTimeoutUS(UInt32 us);

    virtual IOReturn setTimeout(UInt32 interval,
				UInt32 scale_factor = kNanosecondScale);

#if !defined(__LP64__)
    virtual IOReturn setTimeout(mach_timespec_t interval)
	APPLE_KEXT_DEPRECATED;
#endif

    virtual IOReturn setTimeout(AbsoluteTime interval);

    virtual IOReturn wakeAtTimeTicks(UInt32 ticks);

    virtual IOReturn wakeAtTimeMS(UInt32 ms);

    virtual IOReturn wakeAtTimeUS(UInt32 us);

    virtual IOReturn wakeAtTime(UInt32 abstime,
				UInt32 scale_factor = kNanosecondScale);

#if !defined(__LP64__)
    virtual IOReturn wakeAtTime(mach_timespec_t abstime)
	APPLE_KEXT_DEPRECATED;
#endif

    virtual IOReturn wakeAtTime(AbsoluteTime abstime);

   virtual void cancelTimeout();

private:
    static void timeoutAndRelease(void *self, void *wl);

private:
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 0);
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 1);
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 2);
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 3);
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 4);
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 5);
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 6);
    OSMetaClassDeclareReservedUnused(IOTimerEventSource, 7);
};

#endif 
