

#ifndef _IOINTERLEAVEDMEMORYDESCRIPTOR_H
#define _IOINTERLEAVEDMEMORYDESCRIPTOR_H

#include <IOKit/IOMemoryDescriptor.h>

class IOInterleavedMemoryDescriptor : public IOMemoryDescriptor
{
    OSDeclareDefaultStructors(IOInterleavedMemoryDescriptor);

protected:

    IOByteCount           _descriptorCapacity;
    UInt32                _descriptorCount;
    IOMemoryDescriptor ** _descriptors;
    IOByteCount         * _descriptorOffsets;
    IOByteCount         * _descriptorLengths;
    bool                  _descriptorPrepared;

    virtual void free();

public:

    static IOInterleavedMemoryDescriptor * withCapacity( IOByteCount	       capacity,
                                                         IODirection           direction);

    virtual bool initWithCapacity( IOByteCount           capacity,
                                   IODirection           direction );

    virtual void clearMemoryDescriptors( IODirection direction = kIODirectionNone );

    virtual bool setMemoryDescriptor( IOMemoryDescriptor * descriptor,
                                      IOByteCount offset,
                                      IOByteCount length );

    virtual addr64_t getPhysicalSegment( IOByteCount   offset,
                                         IOByteCount * length,
                                         IOOptionBits  options = 0 );

    virtual IOReturn prepare(IODirection forDirection = kIODirectionNone);

    virtual IOReturn complete(IODirection forDirection = kIODirectionNone);
};

#endif 
