

#ifndef _IOKIT_IO_COMMAND_H_
#define _IOKIT_IO_COMMAND_H_

#if defined(KERNEL) && defined(__cplusplus)

#include <kern/queue.h>
#include <libkern/c++/OSObject.h>

 
class IOCommand : public OSObject
{
    OSDeclareDefaultStructors(IOCommand)
    
public:
    virtual bool init(void);
    

    queue_chain_t fCommandChain;	
};

#endif 

#endif	
