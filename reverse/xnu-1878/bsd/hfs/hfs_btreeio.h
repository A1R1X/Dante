

#ifndef _HFS_BTREEIO_H_
#define _HFS_BTREEIO_H_

#include <sys/appleapiopts.h>

#ifdef KERNEL
#ifdef __APPLE_API_PRIVATE

#include "hfs.h"
#include "hfscommon/headers/BTreesInternal.h"

extern OSStatus SetBTreeBlockSize(FileReference vp, ByteCount blockSize, 
				ItemCount minBlockCount);

extern OSStatus GetBTreeBlock(FileReference vp, u_int32_t blockNum, 
				GetBlockOptions options, BlockDescriptor *block);

extern OSStatus ReleaseBTreeBlock(FileReference vp, BlockDescPtr blockPtr, 
				ReleaseBlockOptions options);

extern OSStatus ExtendBTreeFile(FileReference vp, FSSize minEOF, FSSize maxEOF);

extern void ModifyBlockStart(FileReference vp, BlockDescPtr blockPtr);

int hfs_create_attr_btree(struct hfsmount *hfsmp, u_int32_t nodesize, u_int32_t nodecnt);

u_int16_t get_btree_nodesize(struct vnode *vp);

#endif 
#endif 
#endif 
