

#include <IOKit/IOSubMemoryDescriptor.h>

#include "IOKitKernelInternal.h"

#define super IOMemoryDescriptor

OSDefineMetaClassAndStructors(IOSubMemoryDescriptor, IOMemoryDescriptor)

IOReturn IOSubMemoryDescriptor::redirect( task_t safeTask, bool doRedirect )
{
#ifdef __LP64__
    super::redirect( safeTask, doRedirect );
#endif 
    return( _parent->redirect( safeTask, doRedirect ));
}

IOSubMemoryDescriptor *
IOSubMemoryDescriptor::withSubRange(IOMemoryDescriptor *	of,
				IOByteCount		offset,
				IOByteCount		length,
				IOOptionBits		options)
{
    IOSubMemoryDescriptor *self = new IOSubMemoryDescriptor;

    if (self && !self->initSubRange(of, offset, length, (IODirection) options)) {
        self->release();
	self = 0;
    }
    return self;
}

bool IOSubMemoryDescriptor::initSubRange( IOMemoryDescriptor * parent,
					IOByteCount offset, IOByteCount length,
					IODirection direction )
{
    if( parent && ((offset + length) > parent->getLength()))
	return( false);

    

    if( !_parent) {
	if( !super::init())
	    return( false );
    } else {
	

	_parent->release();
    }

    if (parent) {
	parent->retain();
	_tag	= parent->getTag();
    }
    else {
        _tag    = 0;
    }
    _parent	= parent;
    _start	= offset;
    _length	= length;
    _flags	= direction;
#ifndef __LP64__
    _direction  = (IODirection) (_flags & kIOMemoryDirectionMask);
#endif 

    return( true );
}

void IOSubMemoryDescriptor::free( void )
{
    if( _parent)
	_parent->release();

    super::free();
}

addr64_t
IOSubMemoryDescriptor::getPhysicalSegment(IOByteCount offset, IOByteCount * length, IOOptionBits options)
{
    addr64_t	address;
    IOByteCount	actualLength;

    assert(offset <= _length);

    if( length)
        *length = 0;

    if( offset >= _length)
        return( 0 );

    address = _parent->getPhysicalSegment( offset + _start, &actualLength, options );

    if( address && length)
	*length = min( _length - offset, actualLength );

    return( address );
}

IOReturn IOSubMemoryDescriptor::setPurgeable( IOOptionBits newState,
                                    IOOptionBits * oldState )
{
    IOReturn err;

    err = _parent->setPurgeable( newState, oldState );

    return( err );
}

IOReturn IOSubMemoryDescriptor::prepare(
		IODirection forDirection)
{
    IOReturn	err;

    err = _parent->prepare( forDirection);

    return( err );
}

IOReturn IOSubMemoryDescriptor::complete(
		IODirection forDirection)
{
    IOReturn	err;

    err = _parent->complete( forDirection);

    return( err );
}

IOMemoryMap * IOSubMemoryDescriptor::makeMapping(
	IOMemoryDescriptor *	owner,
	task_t			intoTask,
	IOVirtualAddress	address,
	IOOptionBits		options,
	IOByteCount		offset,
	IOByteCount		length )
{
    IOMemoryMap * mapping = 0;

#ifndef __LP64__
    if (!(kIOMap64Bit & options))
    {
	panic("IOSubMemoryDescriptor::makeMapping !64bit");
    }
#endif 

    mapping = (IOMemoryMap *) _parent->makeMapping(
					owner,
					intoTask,
					address,
					options, _start + offset, length );

    return( mapping );
}

uint64_t
IOSubMemoryDescriptor::getPreparationID( void )
{
    uint64_t pID;

    if (!super::getKernelReserved())
        return (kIOPreparationIDUnsupported);    

    pID = _parent->getPreparationID();
    if (reserved->kernReserved[0] != pID)
    {
        reserved->kernReserved[0] = pID;
        reserved->preparationID   = kIOPreparationIDUnprepared;
        super::setPreparationID();
    }

    return (super::getPreparationID());    
}

