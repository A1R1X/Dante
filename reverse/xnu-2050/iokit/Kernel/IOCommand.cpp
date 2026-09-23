

#include <IOKit/IOCommand.h>

#define super OSObject
OSDefineMetaClassAndStructors(IOCommand, OSObject);

bool IOCommand::init(void)
{
    if (super::init()) {
        queue_init(&fCommandChain);
        return true;
    }
    else
        return false;
}
