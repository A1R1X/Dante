

#ifndef _IOKIT_IONOTIFIER_H
#define _IOKIT_IONOTIFIER_H

#include <libkern/c++/OSObject.h>

class IONotifier : public OSObject
{
    OSDeclareAbstractStructors(IONotifier)

public:

    virtual void remove() = 0;

    virtual bool disable() = 0;
    

    virtual void enable( bool was ) = 0;

};

#endif 
