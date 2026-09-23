

#ifndef _OS_OSUNSERIALIZE_H
#define _OS_OSUNSERIALIZE_H

#include <sys/appleapiopts.h>

class OSObject;
class OSString;

 

extern OSObject * OSUnserializeXML(
    const char  * buffer,
    OSString   ** errorString = 0);

#ifdef __APPLE_API_OBSOLETE
extern OSObject* OSUnserialize(const char *buffer, OSString **errorString = 0);
#endif 

#endif 
