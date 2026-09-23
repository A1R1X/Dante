

#ifndef _IOKIT_GENERICINTERRUPTCONTROLLER_H
#define _IOKIT_GENERICINTERRUPTCONTROLLER_H

#include <IOKit/IOInterrupts.h>
#include <IOKit/IOInterruptController.h>

class GenericInterruptController : public IOInterruptController
{
  IODeclareDefaultStructors(GenericInterruptController);
  
public:
  
  
  virtual bool start(IOService *provider);
  
  
  
  virtual IOReturn getInterruptType(IOService *nub, int source,
				    int *interruptType);
  
  
  
  virtual IOInterruptAction getInterruptHandlerAddress(void);
  
  
  virtual IOReturn handleInterrupt(void *refCon,
				   IOService *nub, int source);
  
  
  
  
  
  
  virtual bool vectorCanBeShared(long vectorNumber, IOInterruptVector *vector);
  
  
  
  virtual void initVector(long vectorNumber, IOInterruptVector *vector);
  
  
  virtual void disableVectorHard(long vectorNumber, IOInterruptVector *vector);
  
  
  virtual void enableVector(long vectorNumber, IOInterruptVector *vector);
  
  
  virtual void causeVector(long vectorNumber, IOInterruptVector *vector);
};

#endif 
