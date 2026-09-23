

#include <IOKit/pwr_mgt/IOPowerConnection.h>

#define super IOService
OSDefineMetaClassAndStructors(IOPowerConnection,IOService)

void IOPowerConnection::setDesiredDomainState (unsigned long stateNumber )
{
    desiredDomainState = stateNumber;
}

unsigned long IOPowerConnection::getDesiredDomainState ( void )
{
    return desiredDomainState;
}

void IOPowerConnection::setChildHasRequestedPower ( void )
{
    requestFlag = true;
}

bool IOPowerConnection::childHasRequestedPower ( void )
{
    return requestFlag;
}

void IOPowerConnection::setPreventIdleSleepFlag ( unsigned long flag )
{
    preventIdleSleepFlag = (flag != 0);
}

bool IOPowerConnection::getPreventIdleSleepFlag ( void )
{
    return preventIdleSleepFlag;
}

void IOPowerConnection::setPreventSystemSleepFlag ( unsigned long flag )
{
    preventSystemSleepFlag = (flag != 0);
}

bool IOPowerConnection::getPreventSystemSleepFlag ( void )
{
    return preventSystemSleepFlag;
}

void IOPowerConnection::setParentKnowsState (bool flag )
{
    stateKnown = flag;
}

void IOPowerConnection::setParentCurrentPowerFlags (IOPMPowerFlags flags )
{
    currentPowerFlags = flags;
}

bool IOPowerConnection::parentKnowsState (void )
{
    return stateKnown;
}

IOPMPowerFlags IOPowerConnection::parentCurrentPowerFlags (void )
{
    return currentPowerFlags;
}

void IOPowerConnection::setAwaitingAck ( bool value )
{
    awaitingAck = value;
}

bool IOPowerConnection::getAwaitingAck ( void )
{
    return awaitingAck;
}

void IOPowerConnection::setReadyFlag( bool flag )
{
	readyFlag = flag;
}

bool IOPowerConnection::getReadyFlag( void ) const
{
	return readyFlag;
}
