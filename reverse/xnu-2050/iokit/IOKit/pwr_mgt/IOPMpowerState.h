

#include <IOKit/pwr_mgt/IOPM.h>

struct IOPMPowerState
{
    unsigned long	version;
    IOPMPowerFlags	capabilityFlags;
    IOPMPowerFlags	outputPowerCharacter;
    IOPMPowerFlags	inputPowerRequirement;
    unsigned long	staticPower;
    unsigned long	unbudgetedPower;
    unsigned long	powerToAttain;
    unsigned long	timeToAttain;
    unsigned long	settleUpTime;
    unsigned long	timeToLower;
    unsigned long	settleDownTime;
    unsigned long	powerDomainBudget;
};

typedef struct IOPMPowerState IOPMPowerState;

enum {
    kIOPMPowerStateVersion1 = 1
};
