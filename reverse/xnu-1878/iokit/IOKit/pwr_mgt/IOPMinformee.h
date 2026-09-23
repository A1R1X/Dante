

#ifndef _IOKIT_IOPMINFORMEE_H
#define _IOKIT_IOPMINFORMEE_H

#include <IOKit/IOService.h>
#include <IOKit/IOReturn.h>

class IOPMinformee : public OSObject
{
    OSDeclareDefaultStructors(IOPMinformee)
    friend class IOPMinformeeList;
    
public:
    static IOPMinformee * withObject( IOService * theObject );

    void initialize( IOService * theObject );

    void free( void );

public:
    IOService *     whatObject;     
    int32_t         timer;          
    IOPMinformee *  nextInList;     
    AbsoluteTime    startTime;      
    bool            active;         
};

#endif 
