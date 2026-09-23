

#ifndef _IOKIT_IO_COMMAND_POOL_H_
#define _IOKIT_IO_COMMAND_POOL_H_

#if defined(KERNEL) && defined(__cplusplus)

#include <kern/kern_types.h>
#include <kern/queue.h>
#include <IOKit/IOCommand.h>
#include <IOKit/IOCommandGate.h>
#include <IOKit/IOService.h>
#include <IOKit/IOWorkLoop.h>

class IOCommandPool : public OSObject
{
	
    OSDeclareDefaultStructors(IOCommandPool)
    
    
protected:

    queue_head_t fQueueHead;	
    UInt32 fSleepers;		
    IOCommandGate *fSerializer;	

    
    struct ExpansionData { };

    ExpansionData *reserved;

    

    static const UInt32 kIOCommandPoolDefaultSize = 2;
    
    

    virtual void free(void);
    
    
public:

    

    virtual bool initWithWorkLoop(IOWorkLoop *workLoop);

    

    static IOCommandPool *withWorkLoop(IOWorkLoop *inWorkLoop);

    

    virtual bool init(IOService *inOwner,
                      IOWorkLoop *inWorkLoop,
                      UInt32 inSize = kIOCommandPoolDefaultSize);

    

    static IOCommandPool *commandPool(IOService *inOwner,
                                        IOWorkLoop *inWorkLoop,
                                        UInt32 inSize = kIOCommandPoolDefaultSize);
    
    
    

    virtual IOCommand *getCommand(bool blockForCommand = true);
    
    

    
    virtual void returnCommand(IOCommand *command);
    
protected:
    
    

    virtual IOReturn gatedGetCommand(IOCommand **command, bool blockForCommand);
    
    

    virtual IOReturn gatedReturnCommand(IOCommand *command);

private:
    OSMetaClassDeclareReservedUnused(IOCommandPool, 0);
    OSMetaClassDeclareReservedUnused(IOCommandPool, 1);
    OSMetaClassDeclareReservedUnused(IOCommandPool, 2);
    OSMetaClassDeclareReservedUnused(IOCommandPool, 3);
    OSMetaClassDeclareReservedUnused(IOCommandPool, 4);
    OSMetaClassDeclareReservedUnused(IOCommandPool, 5);
    OSMetaClassDeclareReservedUnused(IOCommandPool, 6);
    OSMetaClassDeclareReservedUnused(IOCommandPool, 7);
};

#endif	

#endif	
