

#ifndef _IOKIT_IOSHAREDDATAQUEUE_H
#define _IOKIT_IOSHAREDDATAQUEUE_H

#ifdef dequeue
#undef dequeue
#endif

#include <IOKit/IODataQueue.h>

typedef struct _IODataQueueEntry IODataQueueEntry;

class IOSharedDataQueue : public IODataQueue
{
    OSDeclareDefaultStructors(IOSharedDataQueue)

    struct ExpansionData { 
    };
    

    ExpansionData * _reserved;

protected:
    virtual void free();

public:
    

    static IOSharedDataQueue *withCapacity(UInt32 size);

    

    static IOSharedDataQueue *withEntries(UInt32 numEntries, UInt32 entrySize);

    

    virtual Boolean initWithCapacity(UInt32 size);

    

    virtual IOMemoryDescriptor *getMemoryDescriptor();

    

    virtual IODataQueueEntry * peek();

    

    virtual Boolean dequeue(void *data, UInt32 *dataSize);

    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 0);
    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 1);
    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 2);
    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 3);
    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 4);
    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 5);
    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 6);
    OSMetaClassDeclareReservedUnused(IOSharedDataQueue, 7);
};

#endif 
