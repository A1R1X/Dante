

#ifndef _HFSUNICODEWRAPPERS_
#define _HFSUNICODEWRAPPERS_

#include <sys/appleapiopts.h>

#ifdef KERNEL
#ifdef __APPLE_API_PRIVATE

#include "../../hfs_macos_defs.h"
#include "../../hfs_format.h"

extern OSErr ConvertUnicodeToUTF8Mangled ( ByteCount srcLen,
									ConstUniCharArrayPtr srcStr,
									ByteCount maxDstLen,
					 				ByteCount *actualDstLen,
									unsigned char* dstStr ,
									HFSCatalogNodeID cnid);

extern int32_t FastUnicodeCompare(register ConstUniCharArrayPtr str1, register ItemCount length1,
								 register ConstUniCharArrayPtr str2, register ItemCount length2);

extern int32_t FastRelString( ConstStr255Param str1, ConstStr255Param str2 );

extern HFSCatalogNodeID GetEmbeddedFileID( ConstStr31Param filename, u_int32_t length, u_int32_t *prefixLength );
extern u_int32_t CountFilenameExtensionChars( const unsigned char * filename, u_int32_t length );

#endif 
#endif 
#endif 
