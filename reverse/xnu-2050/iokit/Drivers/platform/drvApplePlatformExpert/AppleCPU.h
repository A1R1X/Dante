

#ifndef _IOKIT_APPLECPU_H
#define _IOKIT_APPLECPU_H

#include <IOKit/IOCPU.h>

class AppleCPU : public IOCPU
{
  OSDeclareDefaultStructors(AppleCPU);
  
private:
  IOCPUInterruptController *cpuIC;
  
public:
  virtual bool             start(IOService *provider);
  virtual void             initCPU(bool boot);
  virtual void             quiesceCPU(void);
  virtual kern_return_t    startCPU(vm_offset_t start_paddr,
				    vm_offset_t arg_paddr);
  virtual void             haltCPU(void);
  virtual const OSSymbol   *getCPUName(void);
};

#endif 
