

#include <IOKit/IOLib.h>
#include <IOKit/IOInterleavedMemoryDescriptor.h>

#define super IOMemoryDescriptor
OSDefineMetaClassAndStructors(IOInterleavedMemoryDescriptor, IOMemoryDescriptor)

IOInterleavedMemoryDescriptor * IOInterleavedMemoryDescriptor::withCapacity(
                                  IOByteCount           capacity,
                                  IODirection           direction )
{
    
    
    
    
    

    IOInterleavedMemoryDescriptor * me = new IOInterleavedMemoryDescriptor;

    if ( me && !me->initWithCapacity(
                                   capacity,
                                   direction ))
    {
	    me->release();
	    me = 0;
    }

    return me;
}

bool IOInterleavedMemoryDescriptor::initWithCapacity(
                                  IOByteCount           capacity,
                                  IODirection           direction )
{
    
    
    
    
    

    assert(capacity);

    
    if ( super::init() == false )  return false;
    
    

    _flags                  = direction;
#ifndef __LP64__
    _direction              = (IODirection) (_flags & kIOMemoryDirectionMask);
#endif 
    _length                 = 0;
    _mappings               = 0;
    _tag                    = 0;
    _descriptorCount        = 0;
    _descriptors            = IONew(IOMemoryDescriptor *, capacity);
    _descriptorOffsets      = IONew(IOByteCount, capacity);
    _descriptorLengths      = IONew(IOByteCount, capacity);

    if ( (_descriptors == 0) || (_descriptorOffsets == 0) || (_descriptorLengths == 0) )
        return false;

    _descriptorCapacity     = capacity;

    return true;
}

void IOInterleavedMemoryDescriptor::clearMemoryDescriptors( IODirection direction )
{
    UInt32 index;

    for ( index = 0; index < _descriptorCount; index++ )
    {
        if ( _descriptorPrepared )
	    _descriptors[index]->complete(getDirection());

	_descriptors[index]->release();
	_descriptors[index] = 0;

	_descriptorOffsets[index] = 0;
	_descriptorLengths[index] = 0;
    }

    if ( direction != kIODirectionNone )
    {
        _flags = (_flags & ~kIOMemoryDirectionMask) | direction;
#ifndef __LP64__
        _direction = (IODirection) (_flags & kIOMemoryDirectionMask);
#endif 
    }

    _descriptorCount = 0;
    _length = 0;
    _mappings = 0;
    _tag = 0;

};

bool IOInterleavedMemoryDescriptor::setMemoryDescriptor(
                                             IOMemoryDescriptor * descriptor,
					     IOByteCount offset,
					     IOByteCount length )
{
    if ( _descriptorPrepared || (_descriptorCount == _descriptorCapacity) )
        return false;

    if ( (offset + length) > descriptor->getLength() )
        return false;

    descriptor->retain();
    _descriptors[_descriptorCount] = descriptor;
    _descriptorOffsets[_descriptorCount] = offset;
    _descriptorLengths[_descriptorCount] = length;

    _descriptorCount++;

    _length += length;

    return true;
}

void IOInterleavedMemoryDescriptor::free()
{
    
    
    

    if ( _descriptors )
    {
        for ( unsigned index = 0; index < _descriptorCount; index++ ) 
            _descriptors[index]->release();

        if ( _descriptors != 0 )
            IODelete(_descriptors, IOMemoryDescriptor *, _descriptorCapacity);

        if ( _descriptorOffsets != 0 )
            IODelete(_descriptorOffsets, IOMemoryDescriptor *, _descriptorCapacity);

        if ( _descriptorLengths != 0 )
            IODelete(_descriptorLengths, IOMemoryDescriptor *, _descriptorCapacity);
    }

    super::free();
}

IOReturn IOInterleavedMemoryDescriptor::prepare(IODirection forDirection)
{
    
    
    
    
    
    
    

    unsigned index;
    IOReturn status = kIOReturnSuccess;
    IOReturn statusUndo;

    if ( forDirection == kIODirectionNone )
    {
        forDirection = getDirection();
    }

    for ( index = 0; index < _descriptorCount; index++ ) 
    {
        status = _descriptors[index]->prepare(forDirection);
        if ( status != kIOReturnSuccess )  break;
    }

    if ( status != kIOReturnSuccess )
    {
        for ( unsigned indexUndo = 0; indexUndo < index; indexUndo++ )
        {
            statusUndo = _descriptors[index]->complete(forDirection);
            assert(statusUndo == kIOReturnSuccess);
        }
    }

    if ( status == kIOReturnSuccess ) _descriptorPrepared = true;

    return status;
}

IOReturn IOInterleavedMemoryDescriptor::complete(IODirection forDirection)
{
    
    
    
    
    
    
    

    IOReturn status;
    IOReturn statusFinal = kIOReturnSuccess;

    if ( forDirection == kIODirectionNone )
    {
        forDirection = getDirection();
    }

    for ( unsigned index = 0; index < _descriptorCount; index++ ) 
    {
        status = _descriptors[index]->complete(forDirection);
        if ( status != kIOReturnSuccess )  statusFinal = status;
        assert(status == kIOReturnSuccess);
    }

    _descriptorPrepared = false;

    return statusFinal;
}

addr64_t IOInterleavedMemoryDescriptor::getPhysicalSegment( 
                                                       IOByteCount   offset,
                                                       IOByteCount * length,
                                                       IOOptionBits  options )
{
    
    
    
    
    

    addr64_t pa;

    assert(offset <= _length);

    for ( unsigned index = 0; index < _descriptorCount; index++ ) 
    {
        if ( offset < _descriptorLengths[index] )
        {
            pa = _descriptors[index]->getPhysicalSegment(_descriptorOffsets[index] + offset, length, options);
	    if ((_descriptorLengths[index] - offset) < *length) *length = _descriptorLengths[index] - offset;
            return pa;
        }
        offset -= _descriptorLengths[index];
    }

    if ( length )  *length = 0;

    return 0;
}
