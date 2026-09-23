

#ifndef	_BTREESCANNER_H_
#define _BTREESCANNER_H_

#include <sys/appleapiopts.h>

#ifdef KERNEL
#ifdef __APPLE_API_PRIVATE
#include <sys/time.h>

#include "FileMgrInternal.h"
#include "BTreesPrivate.h"

enum { kMaxMicroSecsInKernel = (1000 * 100) };	

enum { kCatSearchBufferSize = (32 * 1024) };

struct CatPosition 
{
  u_int32_t		writeCount;    	
                              	
                             	
  u_int32_t     nextNode;     	
  u_int32_t   	nextRecord;  	
  u_int32_t   	recordsFound; 	
};
typedef struct CatPosition              CatPosition;

struct BTScanState 
{
	
	
	u_int32_t			bufferSize;
	struct buf *		bufferPtr;
	BTreeControlBlock *	btcb;
	
	
	u_int32_t			nodeNum;			
	u_int32_t			recordNum;			
	BTNodeDescriptor *	currentNodePtr;		
	u_int32_t			nodesLeftInBuffer;	
	u_int32_t			recordsFound;		
	struct timeval		startTime;			
};
typedef struct BTScanState BTScanState;

int	BTScanInitialize(	const FCB *		btreeFile,
						u_int32_t		startingNode,
						u_int32_t		startingRecord,
						u_int32_t		recordsFound,
						u_int32_t		bufferSize,
						BTScanState	*	scanState     );
							
int BTScanNextRecord(	BTScanState *	scanState,
						Boolean			avoidIO,
						void * *		key,
						void * *		data,
						u_int32_t *		dataSize  );

int	BTScanTerminate(	BTScanState *	scanState,
						u_int32_t *		startingNode,
						u_int32_t *		startingRecord,
						u_int32_t *		recordsFound	);

#endif 
#endif 
#endif 
