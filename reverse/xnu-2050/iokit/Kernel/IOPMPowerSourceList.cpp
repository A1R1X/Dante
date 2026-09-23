

#include <IOKit/pwr_mgt/IOPM.h>
#include <IOKit/pwr_mgt/IOPMPowerSourceList.h>
#include <IOKit/pwr_mgt/IOPMPowerSource.h>

#define super OSObject
OSDefineMetaClassAndStructors(IOPMPowerSourceList,OSObject)

void IOPMPowerSourceList::initialize ( void )
{
    firstItem = NULL;
    length = 0;
}

IOReturn IOPMPowerSourceList::addToList(IOPMPowerSource *newPowerSource)
{
    IOPMPowerSource * nextPowerSource;

    
    nextPowerSource = firstItem;
    while (  nextPowerSource != NULL ) 
    {
        if ( nextPowerSource == newPowerSource ) 
        {
            
            return IOPMNoErr;				
        }
        nextPowerSource = nextInList(nextPowerSource);
    }

    
    newPowerSource->nextInList = firstItem;
    firstItem = newPowerSource;
    length++;
    return IOPMNoErr;
}

IOPMPowerSource * IOPMPowerSourceList::firstInList ( void )
{
    return firstItem;
}

IOPMPowerSource * IOPMPowerSourceList::nextInList(IOPMPowerSource *currentItem)
{
    if ( currentItem != NULL ) {
       return (currentItem->nextInList);
    }
    return NULL;
}

unsigned long IOPMPowerSourceList::numberOfItems ( void )
{
    return length;
}

IOReturn IOPMPowerSourceList::removeFromList ( IOPMPowerSource * theItem )
{
    IOPMPowerSource * item = firstItem;
    IOPMPowerSource * temp;

    if ( NULL == item) goto exit;
    
    if ( item  == theItem ) {
        firstItem = item->nextInList;
        length--;
        item->release();
        return IOPMNoErr;
    }
    while ( item->nextInList != NULL ) {
        if ( item->nextInList == theItem ) {
            temp = item->nextInList;
            item->nextInList = temp->nextInList;
            length--;
            temp->release();
            return IOPMNoErr;
        }
        item = item->nextInList;
    }

exit:
    return IOPMNoErr;
}

void IOPMPowerSourceList::free (void )
{
    IOPMPowerSource * next = firstItem;

    while ( next != NULL ) {
        firstItem = next->nextInList;
        length--;
        next->release();
        next = firstItem;        
    }
    super::free();
}

