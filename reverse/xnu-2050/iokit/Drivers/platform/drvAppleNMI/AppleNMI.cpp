

#include <IOKit/IOTypes.h>
#include <IOKit/IOLib.h>
#include <IOKit/pwr_mgt/RootDomain.h>

#include <IOKit/platform/AppleNMI.h>

extern "C" {
#include <pexpert/pexpert.h>
}

bool RootRegistered( OSObject * us, void *, IOService * yourDevice, __unused IONotifier * yourNotifier );

#define super IOService

OSDefineMetaClassAndStructors(AppleNMI, IOService);
OSMetaClassDefineReservedUnused(AppleNMI,  0);
OSMetaClassDefineReservedUnused(AppleNMI,  1);
OSMetaClassDefineReservedUnused(AppleNMI,  2);
OSMetaClassDefineReservedUnused(AppleNMI,  3);

bool AppleNMI::start(IOService *provider)
{
  if (!super::start(provider)) return false;

  enable_debugger = FALSE;
  mask_NMI = FALSE;

  if (provider->getProperty("enable_debugger"))
      enable_debugger = TRUE;  

  if (provider->getProperty("mask_NMI"))
      mask_NMI = TRUE;         

  
  addMatchingNotification( gIOPublishNotification, serviceMatching("IOPMrootDomain"), (IOServiceMatchingNotificationHandler) RootRegistered, this, 0 );

  
  IOInterruptAction handler = OSMemberFunctionCast(IOInterruptAction,
	  				this, &AppleNMI::handleInterrupt);
  provider->registerInterrupt(0, this, handler, 0);
  provider->enableInterrupt(0);

  return true;
}

bool RootRegistered( OSObject * us, void *, IOService * yourDevice, __unused IONotifier * yourNotifier)
{
    if ( yourDevice != NULL ) {
        ((AppleNMI *)us)->rootDomain = yourDevice;
        ((IOPMrootDomain *)yourDevice)->registerInterestedDriver((IOService *) us);
    }
    
    return true;
}

IOReturn AppleNMI::initNMI(IOInterruptController *parentController, OSData *parentSource)
{
  return kIOReturnSuccess;
}

IOReturn AppleNMI::handleInterrupt(void * , IOService * , int )
{
    if(enable_debugger == TRUE)
        Debugger("NMI");                         
    else
        PE_enter_debugger("NMI");                

    return kIOReturnSuccess;
}

IOReturn AppleNMI::powerStateWillChangeTo ( IOPMPowerFlags theFlags, unsigned long, IOService*)
{
    volatile unsigned long *nmiIntSourceAddr;
    unsigned long nmiIntSource;

    if (mask_NMI == TRUE)
    {
        if ( ! (theFlags & IOPMPowerOn) )
        {
            
            nmiIntSourceAddr = (volatile unsigned long *)kExtInt9_NMIIntSource;
            nmiIntSource = ml_phys_read((vm_address_t)nmiIntSourceAddr);
            nmiIntSource |= kNMIIntLevelMask;
            ml_phys_write((vm_address_t)nmiIntSourceAddr, nmiIntSource);
            eieio();
            nmiIntSource |= kNMIIntMask;
            ml_phys_write((vm_address_t)nmiIntSourceAddr, nmiIntSource);
            eieio();
        }
        else
        {
            
            nmiIntSourceAddr = (volatile unsigned long *)kExtInt9_NMIIntSource;
            nmiIntSource = ml_phys_read((vm_address_t)nmiIntSourceAddr);
            nmiIntSource &= ~kNMIIntLevelMask;
            ml_phys_write((vm_address_t)nmiIntSourceAddr, nmiIntSource);
            eieio();
            nmiIntSource &= ~kNMIIntMask;
            ml_phys_write((vm_address_t)nmiIntSourceAddr, nmiIntSource);
            eieio();
        }
    }
    
    return IOPMAckImplied;
}
