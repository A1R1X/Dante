

 
#ifndef _IOPMPOWERSTATEQUEUE_H_
#define _IOPMPOWERSTATEQUEUE_H_
 
#include <IOKit/IOEventSource.h>
#include <IOKit/IOLocks.h>
#include <kern/queue.h>

typedef void (*IOPMPowerStateQueueAction)(OSObject *, uint32_t event, void *, uint64_t);

class IOPMPowerStateQueue : public IOEventSource
{
    OSDeclareDefaultStructors(IOPMPowerStateQueue)

private:
    struct PowerEventEntry {
        queue_chain_t   chain;
        uint32_t        eventType;
        void *          arg0;
        uint64_t        arg1;
    };

    queue_head_t    queueHead;
    IOLock *        queueLock;

protected:
    virtual bool checkForWork( void );
    virtual bool init( OSObject * owner, Action action );

public:
    static IOPMPowerStateQueue * PMPowerStateQueue( OSObject * owner, Action action );

    bool submitPowerEvent( uint32_t eventType, void * arg0 = 0, uint64_t arg1 = 0 );
};

#endif 
