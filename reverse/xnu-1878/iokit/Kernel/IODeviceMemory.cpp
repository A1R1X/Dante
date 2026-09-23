

#include <IOKit/IODeviceMemory.h>
#include <IOKit/IOSubMemoryDescriptor.h>

IODeviceMemory * IODeviceMemory::withRange( 
	IOPhysicalAddress	start,
	IOPhysicalLength	length )
{
    return( (IODeviceMemory *) IOMemoryDescriptor::withAddressRange(
			start, length, kIODirectionNone | kIOMemoryMapperNone, NULL ));
}

IODeviceMemory * IODeviceMemory::withSubRange( 
	IODeviceMemory *	of,
	IOPhysicalAddress	offset,
	IOPhysicalLength	length )
{
    return( (IODeviceMemory *) IOSubMemoryDescriptor::withSubRange(
		of, offset, length, kIODirectionNone ));
}

OSArray * IODeviceMemory::arrayFromList(
	InitElement		list[],
	IOItemCount		count )
{
    OSArray *		array;
    IODeviceMemory *	range;
    IOItemCount		i;

    array = OSArray::withCapacity( count );
    if( 0 == array )
	return( 0);

    for( i = 0; i < count; i++) {
	range = IODeviceMemory::withRange( list[i].start, list[i].length );
	if( range) {
	    range->setTag( list[i].tag );
	    array->setObject( range);
	    range->release();
	} else {
	    array->release();
	    array = 0;
	    break;
	}
    }

    return( array );
}

