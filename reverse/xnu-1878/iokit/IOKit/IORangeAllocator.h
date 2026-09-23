

#ifndef _IOKIT_IORANGEALLOCATOR_H
#define _IOKIT_IORANGEALLOCATOR_H

#include <libkern/c++/OSObject.h>
#include <IOKit/IOTypes.h>

typedef IOByteCount IORangeScalar;

class IORangeAllocator : public OSObject {

    OSDeclareDefaultStructors(IORangeAllocator)

protected:
    UInt32		numElements;
    UInt32		capacity;
    UInt32		capacityIncrement;
    IORangeScalar	defaultAlignmentMask;
    IOOptionBits	options;

    struct IORangeAllocatorElement * 	elements;

private:
    virtual bool allocElement( UInt32 index );

    virtual void deallocElement( UInt32 index );

public:
    enum {
	kLocking	= 0x00000001
    };

    virtual bool init( IORangeScalar endOfRange,
			IORangeScalar defaultAlignment,
			UInt32 capacity,
			IOOptionBits options );

    static IORangeAllocator * withRange( IORangeScalar endOfRange,
					IORangeScalar defaultAlignment = 0,
					UInt32 capacity = 0,
					IOOptionBits options = 0 );

    virtual void free();
    virtual bool serialize(OSSerialize *s) const;

    virtual UInt32 getFragmentCount( void );

    virtual UInt32 getFragmentCapacity( void );

    virtual void setFragmentCapacityIncrement( UInt32 count );

    virtual IORangeScalar getFreeCount( void );

    virtual bool allocate( IORangeScalar size,
				 	    IORangeScalar * result,
				 	    IORangeScalar alignment = 0 );

    virtual bool allocateRange( IORangeScalar start,
						    IORangeScalar size );

    virtual void deallocate( IORangeScalar start,
			     		 IORangeScalar size );
};

#endif 
