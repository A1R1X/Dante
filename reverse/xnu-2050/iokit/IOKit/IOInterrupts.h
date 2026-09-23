

#ifndef _IOKIT_IOINTERRUPTS_H
#define _IOKIT_IOINTERRUPTS_H

#define kIOInterruptTypeEdge  (0)
#define kIOInterruptTypeLevel (1)

#ifdef __cplusplus

class OSData;
class IOInterruptController;

struct IOInterruptSource {
  IOInterruptController *interruptController;
  OSData                *vectorData;
};
typedef struct IOInterruptSource IOInterruptSource;

#endif 

typedef void (*IOInterruptHandler)(void *target, void *refCon,
				   void *nub, int source);

#endif 
