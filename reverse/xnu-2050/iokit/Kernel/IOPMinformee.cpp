

#include <IOKit/pwr_mgt/IOPMinformee.h>

#define super OSObject

OSDefineMetaClassAndStructors(IOPMinformee, OSObject)

IOPMinformee *IOPMinformee::withObject( IOService *theObject )
{
    IOPMinformee        *newInformee = new IOPMinformee;
    
    if (!newInformee) return NULL;
    newInformee->init();
    newInformee->initialize( theObject );
 
    return newInformee;
}

void IOPMinformee::initialize ( IOService * theObject )
{
   whatObject = theObject;
   timer = 0;
   active = true;
   whatObject->retain();
}

void IOPMinformee::free (void )
{
    whatObject->release();
    super::free();
}

