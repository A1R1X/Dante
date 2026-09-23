

#include "AppleCPU.h"

#undef super
#define super IOCPU

OSDefineMetaClassAndStructors(AppleCPU, IOCPU);

bool AppleCPU::start(IOService *provider)
{
  kern_return_t       result;
  ml_processor_info_t this_processor_info;
  
  if (!super::start(provider)) return false;
  
  cpuIC = new IOCPUInterruptController;
  if (cpuIC == 0) return false;
  
  if (cpuIC->initCPUInterruptController(1) != kIOReturnSuccess) return false;
  cpuIC->attach(this);
  
  cpuIC->registerCPUInterruptController();
  
  this_processor_info.cpu_id           = (cpu_id_t)this;
  this_processor_info.boot_cpu         = true;
  this_processor_info.start_paddr      = 0;
  this_processor_info.supports_nap     = false;
  this_processor_info.l2cr_value       = 0;
  this_processor_info.time_base_enable = 0;
  
  
  result = ml_processor_register(
				&this_processor_info,
				&machProcessor,
				&ipi_handler);
  if (result == KERN_FAILURE) return false;
  
  setCPUState(kIOCPUStateUninitalized);
  
  processor_start(machProcessor);
  
  registerService();
  
  return true;
}

void AppleCPU::initCPU(bool boot)
{
  if (boot) {
    cpuIC->enableCPUInterrupt(this);
  }
  
  setCPUState(kIOCPUStateRunning);
}

void AppleCPU::quiesceCPU(void)
{
  
}

kern_return_t AppleCPU::startCPU(vm_offset_t ,
				 vm_offset_t )
{
  return KERN_FAILURE;
}

void AppleCPU::haltCPU(void)
{
  
}

const OSSymbol *AppleCPU::getCPUName(void)
{
  return OSSymbol::withCStringNoCopy("Primary0");
}

