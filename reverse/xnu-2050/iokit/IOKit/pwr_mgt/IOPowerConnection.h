

#ifndef _IOKIT_IOPOWERCONNECTION_H
#define _IOKIT_IOPOWERCONNECTION_H

#include <IOKit/IOService.h>
#include <IOKit/pwr_mgt/IOPM.h>

class IOPowerConnection : public IOService
{
    OSDeclareDefaultStructors(IOPowerConnection)

protected:
    

    bool            stateKnown;

    

    IOPMPowerFlags 	currentPowerFlags;

    

    unsigned long	desiredDomainState;

    
    bool            requestFlag;

    

    unsigned long	preventIdleSleepFlag;

    

    unsigned long	preventSystemSleepFlag;

    

    bool            awaitingAck;

    

	bool            readyFlag;

#ifdef XNU_KERNEL_PRIVATE
public:
    bool            delayChildNotification;
#endif

public:
    

    void setParentKnowsState (bool );

    

    void setParentCurrentPowerFlags (IOPMPowerFlags );

    

    bool parentKnowsState (void );

    

    IOPMPowerFlags parentCurrentPowerFlags (void );

    

    void setDesiredDomainState (unsigned long );

    

    unsigned long getDesiredDomainState ( void );

    

    void setChildHasRequestedPower ( void );

    

    bool childHasRequestedPower ( void );
    
    

    void setPreventIdleSleepFlag (unsigned long );

    

    bool getPreventIdleSleepFlag ( void );
    
    

    void setPreventSystemSleepFlag (unsigned long );

    

    bool getPreventSystemSleepFlag ( void );
    
    

    void setAwaitingAck ( bool );

    

    bool getAwaitingAck ( void );

    

	void setReadyFlag( bool flag );

    

	bool getReadyFlag( void ) const;
};

#endif 

