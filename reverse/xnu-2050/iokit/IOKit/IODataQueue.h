

#ifndef _IOKIT_IODATAQUEUE_H
#define _IOKIT_IODATAQUEUE_H

#include <libkern/c++/OSObject.h>
#include <libkern/OSTypes.h>
#include <mach/port.h>
#include <mach/message.h>

typedef struct _IODataQueueMemory IODataQueueMemory;
class IOMemoryDescriptor;

struct _notifyMsg {
    mach_msg_header_t h;
};

class IODataQueue : public OSObject
{
    OSDeclareDefaultStructors(IODataQueue)

protected:
    IODataQueueMemory *	dataQueue;

    void *		notifyMsg;

    virtual void free();

    

    virtual void sendDataAvailableNotification();

public:
    

    static IODataQueue *withCapacity(UInt32 size);

    

    static IODataQueue *withEntries(UInt32 numEntries, UInt32 entrySize);

    

    virtual Boolean initWithCapacity(UInt32 size);

    

    virtual Boolean initWithEntries(UInt32 numEntries, UInt32 entrySize);

    

    virtual Boolean enqueue(void *data, UInt32 dataSize);

    

    virtual void setNotificationPort(mach_port_t port);

    

    virtual IOMemoryDescriptor *getMemoryDescriptor();
};

#endif 
