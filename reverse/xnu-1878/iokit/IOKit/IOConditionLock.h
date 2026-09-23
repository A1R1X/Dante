

#ifndef _IOKIT_IOCONDITIONLOCK_H
#define _IOKIT_IOCONDITIONLOCK_H

#include <libkern/c++/OSObject.h>
#include <IOKit/IOLib.h>
#include <IOKit/system.h>

#include <IOKit/IOLocks.h>

class IOConditionLock : public OSObject
{
    OSDeclareDefaultStructors(IOConditionLock)

private:
    IOLock *		cond_interlock;		
    volatile int	condition;

    IOLock *		sleep_interlock;	
    unsigned char	interruptible;
    volatile bool	want_lock;
    volatile bool	waiting;

public:
    static IOConditionLock *withCondition(int condition, bool inIntr = true);
    virtual bool initWithCondition(int condition, bool inIntr = true);
    virtual void free();

    virtual bool tryLock();	
    virtual int  lock();	
    virtual void unlock();	

    virtual bool getInterruptible() const;
    virtual int  getCondition() const;
    virtual int  setCondition(int condition);

    virtual int  lockWhen(int condition); 
    virtual void unlockWith(int condition); 
};

#endif 
