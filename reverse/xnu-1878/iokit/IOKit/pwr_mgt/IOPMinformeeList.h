

#include <libkern/c++/OSObject.h>
#include <IOKit/IOLocks.h>
#include <IOKit/IOReturn.h>

class IOPMinformee;
class IOService;

class IOPMinformeeList : public OSObject
{
OSDeclareDefaultStructors(IOPMinformeeList)
    friend class IOPMinformee;

private:
    
    IOPMinformee       *firstItem;
    
    unsigned long       length;

public:
    void initialize ( void );
    void free ( void );

    unsigned long numberOfItems ( void );

    IOPMinformee *appendNewInformee( IOService * newObject );
    
    
    
    IOReturn addToList ( IOPMinformee *   newInformee );
    IOReturn removeFromList ( IOService * theItem );
    
    IOPMinformee * firstInList ( void );
    IOPMinformee * nextInList ( IOPMinformee * currentItem );
    
    IOPMinformee * findItem ( IOService * driverOrChild );        

    
    static IORecursiveLock * getSharedRecursiveLock( void );
};

