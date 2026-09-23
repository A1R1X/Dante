

#ifndef _PEXPERT_DEVICE_TREE_H_
#define _PEXPERT_DEVICE_TREE_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE

#ifdef __cplusplus
extern "C" {
#endif

enum {
	kDTPathNameSeparator	= '/'				
};

enum {
	kDTMaxPropertyNameLength=31	
};

typedef char DTPropertyNameBuf[32];

enum {
	kDTMaxEntryNameLength		= 63	
};

typedef char DTEntryNameBuf[kDTMaxEntryNameLength+1];

typedef struct OpaqueDTEntry* DTEntry;

typedef struct OpaqueDTEntryIterator* DTEntryIterator;

typedef struct OpaqueDTPropertyIterator* DTPropertyIterator;

enum {
		kError = -1,
		kIterationDone = 0,
		kSuccess = 1
};

#define kPropNameLength	32

typedef struct DeviceTreeNodeProperty {
    char		name[kPropNameLength];	
    uint32_t		length;		

					
} DeviceTreeNodeProperty;

typedef struct OpaqueDTEntry {
    uint32_t		nProperties;	
    uint32_t		nChildren;	

} DeviceTreeNode;

#ifndef	__MWERKS__

void DTInit(void *base);

extern int DTEntryIsEqual(const DTEntry ref1, const DTEntry ref2);

extern int DTFindEntry(const char *propName, const char *propValue, DTEntry *entryH);

extern int DTLookupEntry(const DTEntry searchPoint, const char *pathName, DTEntry *foundEntry);

extern int DTCreateEntryIterator(const DTEntry startEntry, DTEntryIterator *iterator);

extern int DTDisposeEntryIterator(DTEntryIterator iterator);

extern int DTEnterEntry(DTEntryIterator iterator, DTEntry childEntry);

extern int DTExitEntry(DTEntryIterator iterator, DTEntry *currentPosition);

extern int DTIterateEntries(DTEntryIterator iterator, DTEntry *nextEntry);

extern int DTRestartEntryIteration(DTEntryIterator iterator);

extern int DTGetProperty(const DTEntry entry, const char *propertyName, void **propertyValue, unsigned int *propertySize);

extern int DTCreatePropertyIterator(const DTEntry entry,
					DTPropertyIterator *iterator);

extern int DTDisposePropertyIterator(DTPropertyIterator iterator);

extern int DTIterateProperties(DTPropertyIterator iterator,
						char **foundProperty);

extern int DTRestartPropertyIteration(DTPropertyIterator iterator);

#ifdef __cplusplus
}
#endif

#endif 

#endif 

#endif 
