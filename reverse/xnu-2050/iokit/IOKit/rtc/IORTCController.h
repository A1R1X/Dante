

#include <IOKit/IOService.h>

typedef void (*RTC_tick_handler)( IOService * );

class IORTCController: public IOService
{
OSDeclareAbstractStructors(IORTCController)

public:

virtual IOReturn getRealTimeClock ( UInt8 * currentTime, IOByteCount * length ) = 0;
virtual IOReturn setRealTimeClock ( UInt8 * newTime ) = 0;
};

