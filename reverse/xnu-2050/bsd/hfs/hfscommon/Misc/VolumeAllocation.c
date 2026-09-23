

#include "../../hfs_macos_defs.h"

#include <sys/types.h>
#include <sys/buf.h>
#include <sys/systm.h>
#include <sys/sysctl.h>
#include <sys/disk.h>
#include <sys/ubc.h>
#include <sys/uio.h>
#include <kern/kalloc.h>

#include <libkern/libkern.h>

#include "../../hfs.h"
#include "../../hfs_dbg.h"
#include "../../hfs_format.h"
#include "../../hfs_endian.h"
#include "../../hfs_macos_defs.h"
#include "../headers/FileMgrInternal.h"
#include "../headers/HybridAllocator.h"
#include "../../hfs_kdebug.h"

#include <vfs/vfs_journal.h>
#include <sys/disk.h>

#ifndef CONFIG_HFS_TRIM
#define CONFIG_HFS_TRIM 0
#endif

static int hfs_kdebug_allocation = 0;
SYSCTL_DECL(_vfs_generic);
SYSCTL_NODE(_vfs_generic, OID_AUTO, hfs, CTLFLAG_RW|CTLFLAG_LOCKED, 0, "HFS file system");
SYSCTL_NODE(_vfs_generic_hfs, OID_AUTO, kdebug, CTLFLAG_RW|CTLFLAG_LOCKED, 0, "HFS kdebug");
SYSCTL_INT(_vfs_generic_hfs_kdebug, OID_AUTO, allocation, CTLFLAG_RW|CTLFLAG_LOCKED, &hfs_kdebug_allocation, 0, "Enable kdebug logging for HFS allocations");
enum {
	

	HFSDBG_ALLOC_ENABLED		= 1,
	HFSDBG_EXT_CACHE_ENABLED	= 2,
	HFSDBG_UNMAP_ENABLED		= 4,
	HFSDBG_BITMAP_ENABLED		= 8
};

enum {
	kBytesPerWord			=	4,
	kBitsPerByte			=	8,
	kBitsPerWord			=	32,

	kBitsWithinWordMask		=	kBitsPerWord-1
};

#define kLowBitInWordMask	0x00000001ul
#define kHighBitInWordMask	0x80000000ul
#define kAllBitsSetInWord	0xFFFFFFFFul

#define ALLOC_DEBUG 0

static OSErr ReadBitmapBlock(
	ExtendedVCB		*vcb,
	u_int32_t		bit,
	u_int32_t		**buffer,
	uintptr_t		*blockRef);

static OSErr ReleaseBitmapBlock(
	ExtendedVCB		*vcb,
	uintptr_t		blockRef,
	Boolean			dirty);

static OSErr BlockAllocateAny(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		endingBlock,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks);

static OSErr BlockAllocateAnyBitmap(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		endingBlock,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks);

static OSErr BlockAllocateContig(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		minBlocks,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks);

static OSErr BlockAllocateContigBitmap(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		minBlocks,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks);

static OSErr BlockFindContiguous(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		endingBlock,
	u_int32_t		minBlocks,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks);

static OSErr BlockAllocateKnown(
	ExtendedVCB		*vcb,
	u_int32_t		maxBlocks,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks);

static OSErr BlockMarkAllocatedInternal (
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	register u_int32_t	numBlocks);

static OSErr BlockMarkFreeInternal(
	ExtendedVCB	*vcb,
	u_int32_t	startingBlock,
	u_int32_t	numBlocks, 
	Boolean 	do_validate);

static OSErr ReleaseScanBitmapBlock( struct buf *bp );

static int hfs_track_unmap_blocks (struct hfsmount *hfsmp, u_int32_t offset, 
                             u_int32_t numBlocks, struct jnl_trim_list *list);

static int hfs_issue_unmap (struct hfsmount *hfsmp, struct jnl_trim_list *list);

static int hfs_alloc_scan_block(struct hfsmount *hfsmp, 
								u_int32_t startbit, 
								u_int32_t endBit, 
								u_int32_t *bitToScan,
                                struct jnl_trim_list *list);

int hfs_isallocated_scan (struct hfsmount *hfsmp,
								 u_int32_t startingBlock,
								 u_int32_t *bp_buf);

#if CONFIG_HFS_ALLOC_RBTREE
static OSErr BlockAllocateAnyRBTree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks);

static OSErr BlockAllocateContigRBTree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		minBlocks,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks,
	u_int32_t 		forceContig);

static OSErr BlockMarkAllocatedRBTree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t	numBlocks);
	
static OSErr BlockMarkFreeRBTree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t	numBlocks);

static int
hfs_isrbtree_allocated (struct hfsmount * hfsmp, 
	u_int32_t startBlock, 
	u_int32_t numBlocks,
	extent_node_t** node1);

extern void
hfs_validate_rbtree (struct hfsmount *hfsmp, 
					 u_int32_t start, 
					 u_int32_t end);

static void hfs_checktreelinks (struct hfsmount *hfsmp);

void check_rbtree_extents (struct hfsmount *hfsmp,
	u_int32_t start,
	u_int32_t numBlocks,
	int shouldBeFree);

#define ASSERT_FREE 1
#define ASSERT_ALLOC 0
								
#endif 

static void remove_free_extent_cache(struct hfsmount *hfsmp, u_int32_t startBlock, u_int32_t blockCount);
static Boolean add_free_extent_cache(struct hfsmount *hfsmp, u_int32_t startBlock, u_int32_t blockCount);
static void sanity_check_free_ext(struct hfsmount *hfsmp, int check_allocated);

#if ALLOC_DEBUG

int trim_validate_bitmap (struct hfsmount *hfsmp);
int trim_validate_bitmap (struct hfsmount *hfsmp) {
	u_int64_t blockno_offset;
	u_int64_t numblocks;
	int i;
	int count;
	u_int32_t startblk;
	u_int32_t blks;
	int err = 0;
	uint32_t alloccount = 0;

	if (hfsmp->jnl) {
		struct journal *jnl = (struct journal*)hfsmp->jnl;
		if (jnl->active_tr) {
			struct jnl_trim_list *trim = &(jnl->active_tr->trim);
			count = trim->extent_count;
			for (i = 0; i < count; i++) {
				blockno_offset = trim->extents[i].offset;
				blockno_offset = blockno_offset - (uint64_t)hfsmp->hfsPlusIOPosOffset;
				blockno_offset = blockno_offset / hfsmp->blockSize;
				numblocks = trim->extents[i].length / hfsmp->blockSize;

				startblk = (u_int32_t)blockno_offset;
				blks = (u_int32_t) numblocks;
				err = hfs_count_allocated (hfsmp, startblk, blks, &alloccount);

				if (err == 0 && alloccount != 0) {
					panic ("trim_validate_bitmap: %d blocks @ ABN %d are allocated!", alloccount, startblk);
				}
			}
		}
	}
	return 0;
}

#endif

static void hfs_unmap_free_extent(struct hfsmount *hfsmp, u_int32_t startingBlock, u_int32_t numBlocks)
{
	u_int64_t offset;
	u_int64_t length;
	u_int64_t device_sz;
	int err = 0;
			
	if (hfs_kdebug_allocation & HFSDBG_UNMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_UNMAP_FREE | DBG_FUNC_START, startingBlock, numBlocks, 0, 0, 0);
	
	if (ALLOC_DEBUG) {
		if (hfs_isallocated(hfsmp, startingBlock, numBlocks)) {
			panic("hfs: %p: (%u,%u) unmapping allocated blocks", hfsmp, startingBlock, numBlocks);
		}
	}
	
	if (hfsmp->jnl != NULL) {
		device_sz = hfsmp->hfs_logical_bytes;
		offset = (u_int64_t) startingBlock * hfsmp->blockSize + (u_int64_t) hfsmp->hfsPlusIOPosOffset;
		length = (u_int64_t) numBlocks * hfsmp->blockSize;

		
		if ((offset >= device_sz) || ((offset + length) > device_sz)) {
			printf("hfs_unmap_free_ext: ignoring trim @ off %lld len %lld \n", offset, length);
			err = EINVAL;
		}

		if (err == 0) {
			err = journal_trim_add_extent(hfsmp->jnl, offset, length);
			if (err) {
				printf("hfs_unmap_free_extent: error %d from journal_trim_add_extent", err);
			}
		}
	}
	
	if (hfs_kdebug_allocation & HFSDBG_UNMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_UNMAP_FREE | DBG_FUNC_END, err, 0, 0, 0, 0);
}

static int hfs_track_unmap_blocks (struct hfsmount *hfsmp, u_int32_t start, 
                              u_int32_t numBlocks, struct jnl_trim_list *list) {
    
    u_int64_t offset;
    u_int64_t length;
    int error = 0;
    
    if ((hfsmp->hfs_flags & HFS_UNMAP) && (hfsmp->jnl != NULL)) {
        int extent_no = list->extent_count;
        offset = (u_int64_t) start * hfsmp->blockSize + (u_int64_t) hfsmp->hfsPlusIOPosOffset;
        length = (u_int64_t) numBlocks * hfsmp->blockSize;
        
        
        list->extents[extent_no].offset = offset;
        list->extents[extent_no].length = length;
        list->extent_count++;
        if (list->extent_count == list->allocated_count) {
            error = hfs_issue_unmap (hfsmp, list);
        }
    }

    return error;
}

static int hfs_issue_unmap (struct hfsmount *hfsmp, struct jnl_trim_list *list) {
    dk_unmap_t unmap;
    int error = 0;
    
    if (list->extent_count > 0) {
        bzero(&unmap, sizeof(unmap));
        unmap.extents = list->extents;
        unmap.extentsCount = list->extent_count;
        
        
        error = VNOP_IOCTL(hfsmp->hfs_devvp, DKIOCUNMAP, (caddr_t)&unmap, 0, vfs_context_kernel());
        
        bzero (list->extents, (list->allocated_count * sizeof(dk_extent_t)));
        list->extent_count = 0;
    }
    return error;
}

static void hfs_unmap_alloc_extent(struct hfsmount *hfsmp, u_int32_t startingBlock, u_int32_t numBlocks)
{
	u_int64_t offset;
	u_int64_t length;
	int err;
	
	if (hfs_kdebug_allocation & HFSDBG_UNMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_UNMAP_ALLOC | DBG_FUNC_START, startingBlock, numBlocks, 0, 0, 0);
	
	if (hfsmp->jnl != NULL) {
		offset = (u_int64_t) startingBlock * hfsmp->blockSize + (u_int64_t) hfsmp->hfsPlusIOPosOffset;
		length = (u_int64_t) numBlocks * hfsmp->blockSize;
		
		err = journal_trim_remove_extent(hfsmp->jnl, offset, length);
		if (err) {
			printf("hfs_unmap_alloc_extent: error %d from journal_trim_remove_extent", err);
		}
	}
	
	if (hfs_kdebug_allocation & HFSDBG_UNMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_UNMAP_ALLOC | DBG_FUNC_END, err, 0, 0, 0, 0);
}

__private_extern__ void
hfs_trim_callback(void *arg, uint32_t extent_count, const dk_extent_t *extents)
{
	uint32_t i;
	uint32_t startBlock, numBlocks;
	struct hfsmount *hfsmp = arg;
	
	if (hfs_kdebug_allocation & HFSDBG_UNMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_UNMAP_CALLBACK | DBG_FUNC_START, 0, extent_count, 0, 0, 0);
	
	for (i=0; i<extent_count; ++i) {
		
		startBlock = (extents[i].offset - hfsmp->hfsPlusIOPosOffset) / hfsmp->blockSize;
		numBlocks = extents[i].length / hfsmp->blockSize;
		(void) add_free_extent_cache(hfsmp, startBlock, numBlocks);
	}

	if (hfs_kdebug_allocation & HFSDBG_UNMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_UNMAP_CALLBACK | DBG_FUNC_END, 0, 0, 0, 0, 0);
}

__private_extern__
u_int32_t UnmapBlocks (struct hfsmount *hfsmp) {
	u_int32_t blocks_scanned = 0;
	int error = 0;
    struct jnl_trim_list trimlist;
    
    

    bzero (&trimlist, sizeof(trimlist));
    if (CONFIG_HFS_TRIM) {
        int alloc_count = PAGE_SIZE / sizeof(dk_extent_t);
        void *extents = kalloc (alloc_count * sizeof(dk_extent_t));
        if (extents == NULL) {
            return ENOMEM;
        }
        trimlist.extents = (dk_extent_t*)extents;
        trimlist.allocated_count = alloc_count;
        trimlist.extent_count = 0;
        
        
        
        while ((blocks_scanned < hfsmp->totalBlocks) && (error == 0)){
            error = hfs_alloc_scan_block (hfsmp, blocks_scanned, hfsmp->totalBlocks, 
                                          &blocks_scanned, &trimlist);
            if (error) {
                printf("HFS: bitmap unmap scan error: %d\n", error);
                break;
            }
        }
        if (error == 0) {
            hfs_issue_unmap(hfsmp, &trimlist);
        }
        if (trimlist.extents) {
            kfree (trimlist.extents, (trimlist.allocated_count * sizeof(dk_extent_t)));
        }
	}
	return error;
}

OSErr BlockAllocate (
	ExtendedVCB		*vcb,				
	u_int32_t		startingBlock,		
	u_int32_t		minBlocks,		
	u_int32_t		maxBlocks,		
	u_int32_t		flags,			
	u_int32_t		*actualStartBlock,	
	u_int32_t		*actualNumBlocks)	
							
{
	u_int32_t  freeBlocks;
	OSErr			err;
	Boolean			updateAllocPtr = false;		
	struct hfsmount	*hfsmp;
	Boolean useMetaZone;
	Boolean forceContiguous;

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_BLOCK_ALLOCATE | DBG_FUNC_START, startingBlock, minBlocks, maxBlocks, flags, 0);
	
	if (flags & HFS_ALLOC_FORCECONTIG) {
		forceContiguous = true;
	} else {
		forceContiguous = false;
	}

	if (flags & HFS_ALLOC_METAZONE) {
		useMetaZone = true;
	} else {
		useMetaZone = false;
	}

	
	
	
	
	
	

	
	
	
	
	*actualStartBlock = 0;
	*actualNumBlocks = 0;
	hfsmp = VCBTOHFS (vcb);
	freeBlocks = hfs_freeblks(hfsmp, 0);
	
	
	

	if ((flags & HFS_ALLOC_SKIPFREEBLKS) == 0) {
		
		if (freeBlocks == 0) {
			err = dskFulErr;
			goto Exit;
		}
		if (forceContiguous && freeBlocks < minBlocks) {
			err = dskFulErr;
			goto Exit;
		}

		

		if (minBlocks > freeBlocks) {
			minBlocks = freeBlocks;
		}
		if (maxBlocks > freeBlocks) {
			maxBlocks = freeBlocks;
		}
	}

	
	
	
	
	if (startingBlock == 0) {
		HFS_MOUNT_LOCK(vcb, TRUE);
		
		
		if (vcb->hfs_flags & HFS_HAS_SPARSE_DEVICE) {
			startingBlock = vcb->sparseAllocation;
		} 
		else {
			startingBlock = vcb->nextAllocation;
		}
		HFS_MOUNT_UNLOCK(vcb, TRUE);
		updateAllocPtr = true;
	}
	
	
	if (startingBlock >= vcb->allocLimit) {
		startingBlock = 0; 
	}

	
	
	
	
	if (forceContiguous) {
		err = BlockAllocateContig(vcb, startingBlock, minBlocks, maxBlocks,
		                          useMetaZone, actualStartBlock, actualNumBlocks);
		

		if ((err == noErr) &&
		    (*actualStartBlock > startingBlock) &&
		    ((*actualStartBlock < VCBTOHFS(vcb)->hfs_metazone_start) ||
	    	     (*actualStartBlock > VCBTOHFS(vcb)->hfs_metazone_end))) {
			updateAllocPtr = true;
		}
	} else {
#if CONFIG_HFS_ALLOC_RBTREE
		

		if (hfs_isrbtree_active(VCBTOHFS(vcb))) {
			
			err = BlockAllocateAny(vcb, startingBlock, vcb->allocLimit,
								   maxBlocks, useMetaZone, actualStartBlock,
								   actualNumBlocks);
			
			

			if (err == noErr || err == dskFulErr) {
				goto Exit; 
			}
			else {
				
				
				
				if (hfsmp->extent_tree_flags & HFS_ALLOC_RB_ACTIVE) {
					hfsmp->extent_tree_flags |= HFS_ALLOC_RB_ERRORED;
					DestroyTrees(hfsmp);
					ResetVCBFreeExtCache(hfsmp);				
				}
				else {
					goto Exit;
				}
				
			}
		}
#endif
					
		

		
		err = BlockAllocateKnown(vcb, maxBlocks, actualStartBlock, actualNumBlocks);
		

		if (err == dskFulErr) {
			

			err = BlockAllocateAny(vcb, startingBlock, vcb->allocLimit,
			                       maxBlocks, useMetaZone, actualStartBlock,
			                       actualNumBlocks);
		}
		if (err == dskFulErr) {
			

			err = BlockAllocateAny(vcb, 1, startingBlock, maxBlocks,
			                       useMetaZone, actualStartBlock,
			                       actualNumBlocks);
		}
	}

Exit:
	
	
	
	
	
	if (*actualNumBlocks != 0) {
		
		
		
		
		
		
		
		
		HFS_MOUNT_LOCK(vcb, TRUE);

		lck_spin_lock(&hfsmp->vcbFreeExtLock);
		if (vcb->vcbFreeExtCnt == 0 && vcb->hfs_freed_block_count == 0) {
			vcb->sparseAllocation = *actualStartBlock;
		}
		lck_spin_unlock(&hfsmp->vcbFreeExtLock);
		if (*actualNumBlocks < vcb->hfs_freed_block_count) {
			vcb->hfs_freed_block_count -= *actualNumBlocks;
		} else {
			vcb->hfs_freed_block_count = 0;
		}

		if (updateAllocPtr &&
				((*actualStartBlock < VCBTOHFS(vcb)->hfs_metazone_start) ||
				 (*actualStartBlock > VCBTOHFS(vcb)->hfs_metazone_end))) {
			HFS_UPDATE_NEXT_ALLOCATION(vcb, *actualStartBlock);
		}

		(void) remove_free_extent_cache(hfsmp, *actualStartBlock, *actualNumBlocks);

		

		if ((flags & HFS_ALLOC_SKIPFREEBLKS) == 0) {
			vcb->freeBlocks -= *actualNumBlocks;
		}
		MarkVCBDirty(vcb);
		HFS_MOUNT_UNLOCK(vcb, TRUE);

		hfs_generate_volume_notifications(VCBTOHFS(vcb));
	}
	
	if (ALLOC_DEBUG) {
		if (err == noErr) {
			if (*actualStartBlock >= hfsmp->totalBlocks) {
				panic ("BlockAllocate: vending invalid blocks!");
			}
			if (*actualStartBlock >= hfsmp->allocLimit) {
				panic ("BlockAllocate: vending block past allocLimit!");
			}
			
			if ((*actualStartBlock + *actualNumBlocks) >= hfsmp->totalBlocks) {	
				panic ("BlockAllocate: vending too many invalid blocks!");
			}
			
			if ((*actualStartBlock + *actualNumBlocks) >= hfsmp->allocLimit) {	
				panic ("BlockAllocate: vending too many invalid blocks past allocLimit!");
			}
		}
	}
	
	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_BLOCK_ALLOCATE | DBG_FUNC_END, err, *actualStartBlock, *actualNumBlocks, 0, 0);

	return err;
}

OSErr BlockDeallocate (
	ExtendedVCB		*vcb,			
	u_int32_t		firstBlock,		
	u_int32_t		numBlocks, 		
	u_int32_t 		flags)
{
	OSErr			err;
	struct hfsmount *hfsmp;
	hfsmp = VCBTOHFS(vcb);
	
	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_BLOCK_DEALLOCATE | DBG_FUNC_START, firstBlock, numBlocks, flags, 0, 0);

	
	
	
	if (numBlocks == 0) {
		err = noErr;
		goto Exit;
	}
	
	
	if (ALLOC_DEBUG) {
		if (firstBlock >= hfsmp->totalBlocks) {
			panic ("BlockDeallocate: freeing invalid blocks!");
		}
		
		if ((firstBlock + numBlocks) >= hfsmp->totalBlocks) {	
			panic ("BlockDeallocate: freeing too many invalid blocks!");
		}			
	}
	
	
	

	

#if CONFIG_HFS_ALLOC_RBTREE
	if (hfs_isrbtree_active(VCBTOHFS(vcb))) {
		

		
		
		err = BlockMarkFreeRBTree(vcb, firstBlock, numBlocks);
		adjustFreeExtCache = 0;
	}
	else {
		err = BlockMarkFreeInternal(vcb, firstBlock, numBlocks, true);
	}

#else
	err = BlockMarkFreeInternal(vcb, firstBlock, numBlocks, true);
#endif
	if (err)
		goto Exit;

	
	
	
	HFS_MOUNT_LOCK(vcb, TRUE);
	
	

	if ((flags & HFS_ALLOC_SKIPFREEBLKS) == 0) {
		vcb->freeBlocks += numBlocks;
	}

	vcb->hfs_freed_block_count += numBlocks;

	if (vcb->nextAllocation == (firstBlock + numBlocks)) {
		HFS_UPDATE_NEXT_ALLOCATION(vcb, (vcb->nextAllocation - numBlocks));
	}

	if (hfsmp->jnl == NULL) {
		

		(void) add_free_extent_cache(vcb, firstBlock, numBlocks);
		
		

		if (firstBlock < vcb->sparseAllocation) {
			vcb->sparseAllocation = firstBlock;
		}
	}
	
	MarkVCBDirty(vcb);
  	HFS_MOUNT_UNLOCK(vcb, TRUE); 

	hfs_generate_volume_notifications(VCBTOHFS(vcb));
Exit:

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_BLOCK_DEALLOCATE | DBG_FUNC_END, err, 0, 0, 0, 0);

	return err;
}

u_int8_t freebitcount[16] = {
	4, 3, 3, 2, 3, 2, 2, 1,  
	3, 2, 2, 1, 2, 1, 1, 0,  
};

u_int32_t
MetaZoneFreeBlocks(ExtendedVCB *vcb)
{
	u_int32_t freeblocks;
	u_int32_t *currCache;
	uintptr_t blockRef;
	u_int32_t bit;
	u_int32_t lastbit;
	int bytesleft;
	int bytesperblock;
	u_int8_t byte;
	u_int8_t *buffer;

	blockRef = 0;
	bytesleft = freeblocks = 0;
	buffer = NULL;
	bit = VCBTOHFS(vcb)->hfs_metazone_start;
	if (bit == 1)
		bit = 0;
	
	lastbit = VCBTOHFS(vcb)->hfs_metazone_end;
	bytesperblock = vcb->vcbVBMIOSize;

	

	while (bit < lastbit) {
		

		if (bytesleft == 0) {
			if (blockRef) {
				(void) ReleaseBitmapBlock(vcb, blockRef, false);
				blockRef = 0;
			}
			if (ReadBitmapBlock(vcb, bit, &currCache, &blockRef) != 0) {
				return (0);
			}
			buffer = (u_int8_t *)currCache;
			bytesleft = bytesperblock;
		}
		byte = *buffer++;
		freeblocks += freebitcount[byte & 0x0F];
		freeblocks += freebitcount[(byte >> 4) & 0x0F];
		bit += kBitsPerByte;
		--bytesleft;
	}
	if (blockRef)
		(void) ReleaseBitmapBlock(vcb, blockRef, false);

	return (freeblocks);
}

static u_int32_t NextBitmapBlock(
	ExtendedVCB		*vcb,
	u_int32_t		bit)
{
	struct  hfsmount *hfsmp = VCBTOHFS(vcb);

	if ((hfsmp->hfs_flags & HFS_METADATA_ZONE) == 0)
		return (bit);
	

	if ((bit >= hfsmp->hfs_metazone_start) &&
	    (bit <= hfsmp->hfs_metazone_end)) {
		bit = hfsmp->hfs_metazone_end + 1;
	}
	return (bit);
}

static OSErr ReadBitmapBlock(
	ExtendedVCB		*vcb,
	u_int32_t		bit,
	u_int32_t		**buffer,
	uintptr_t		*blockRef)
{
	OSErr			err;
	struct buf *bp = NULL;
	struct vnode *vp = NULL;
	daddr64_t block;
	u_int32_t blockSize;

	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_READ_BITMAP_BLOCK | DBG_FUNC_START, bit, 0, 0, 0, 0);

	

	REQUIRE_FILE_LOCK(vcb->hfs_allocation_vp, false);	

	blockSize = (u_int32_t)vcb->vcbVBMIOSize;
	block = (daddr64_t)(bit / (blockSize * kBitsPerByte));

	if (vcb->vcbSigWord == kHFSPlusSigWord) {
		vp = vcb->hfs_allocation_vp;	

	} else  {
		vp = VCBTOHFS(vcb)->hfs_devvp;	
		block += vcb->vcbVBMSt;			
	}

	err = (int)buf_meta_bread(vp, block, blockSize, NOCRED, &bp);

	if (bp) {
		if (err) {
			buf_brelse(bp);
			*blockRef = 0;
			*buffer = NULL;
		} else {
			*blockRef = (uintptr_t)bp;
			*buffer = (u_int32_t *)buf_dataptr(bp);
		}
	}

	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_READ_BITMAP_BLOCK | DBG_FUNC_END, err, 0, 0, 0, 0);

	return err;
}

static OSErr ReleaseBitmapBlock(
	ExtendedVCB		*vcb,
	uintptr_t		blockRef,
	Boolean			dirty)
{
	struct buf *bp = (struct buf *)blockRef;
	
	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_RELEASE_BITMAP_BLOCK | DBG_FUNC_START, dirty, 0, 0, 0, 0);

	if (blockRef == 0) {
		if (dirty)
			panic("hfs: ReleaseBitmapBlock: missing bp");
		return (0);
	}

	if (bp) {
		if (dirty) {
			
			struct hfsmount *hfsmp = VCBTOHFS(vcb);
			
			if (hfsmp->jnl) {
				journal_modify_block_end(hfsmp->jnl, bp, NULL, NULL);
			} else {
				buf_bdwrite(bp);
			}
		} else {
			buf_brelse(bp);
		}
	}

	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_RELEASE_BITMAP_BLOCK | DBG_FUNC_END, 0, 0, 0, 0, 0);

	return (0);
}

static OSErr ReleaseScanBitmapBlock(struct buf *bp ) {
	
	if (bp == NULL) {
		return (0);
	}
	
	if (bp) {
		
		if ((buf_flags(bp) & B_LOCKED) == 0) {
			buf_markinvalid(bp);
		}
		buf_brelse(bp);
	}
	
	return (0);
	
	
}

static OSErr BlockAllocateContig(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		minBlocks,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks)
{

#if CONFIG_HFS_ALLOC_RBTREE
	if (hfs_isrbtree_active(VCBTOHFS(vcb))) {
		return BlockAllocateContigRBTree(vcb, startingBlock, minBlocks, maxBlocks, useMetaZone, 
				actualStartBlock, actualNumBlocks, 1);
	}
#endif
	return BlockAllocateContigBitmap(vcb, startingBlock, minBlocks, 
			maxBlocks, useMetaZone, actualStartBlock, actualNumBlocks);	
}

static OSErr BlockAllocateContigBitmap(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		minBlocks,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks)
{
	OSErr	err;

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ALLOC_CONTIG_BITMAP | DBG_FUNC_START, startingBlock, minBlocks, maxBlocks, useMetaZone, 0);

	
	
	
	
	

	

	err = BlockFindContiguous(vcb, startingBlock, vcb->allocLimit, minBlocks,
	                          maxBlocks, useMetaZone, actualStartBlock, actualNumBlocks);
	if (err == dskFulErr && startingBlock != 0) {
		

		err = BlockFindContiguous(vcb, 1, startingBlock, minBlocks, maxBlocks,
		                          useMetaZone, actualStartBlock, actualNumBlocks);
	}
	
	
	
	if (err == noErr)
		err = BlockMarkAllocatedInternal(vcb, *actualStartBlock, *actualNumBlocks);
	
	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ALLOC_CONTIG_BITMAP | DBG_FUNC_END, err, *actualStartBlock, *actualNumBlocks, 0, 0);

	return err;
}

#if CONFIG_HFS_ALLOC_RBTREE

static OSErr BlockAllocateContigRBTree(
						  ExtendedVCB		*vcb,
						  u_int32_t		startingBlock,
						  u_int32_t		minBlocks,
						  u_int32_t		maxBlocks,
						  Boolean			useMetaZone,
						  u_int32_t		*actualStartBlock,
						  u_int32_t		*actualNumBlocks,
						  u_int32_t 	forceContig)
{
	OSErr	err;
	struct hfsmount *hfsmp = VCBTOHFS(vcb);
	extent_node_t search_sentinel;
	extent_node_t *node = NULL;
	extent_node_t tempnode;
	
	bzero (&tempnode, sizeof(extent_node_t));
	
	
	memset (&search_sentinel, 0, sizeof(extent_node_t));
	search_sentinel.offset = startingBlock;
	
	*actualStartBlock = 0;
	*actualNumBlocks = 0;
	
	

	node = extent_tree_off_search_next(&hfsmp->offset_tree, &search_sentinel);
	
	if (node) {
		*actualStartBlock = node->offset;
		*actualNumBlocks = node->length;
	}
	
	 

	if (*actualNumBlocks >= minBlocks) {
		if (*actualNumBlocks > maxBlocks) {
			*actualNumBlocks = maxBlocks;
		}
		
		
		
		if (ALLOC_DEBUG) {
			REQUIRE_FILE_LOCK(vcb->hfs_allocation_vp, false);
			if (hfs_isallocated(hfsmp, *actualStartBlock, *actualNumBlocks)) {
				printf("bad node: %p, offset %d, length %d\n", node, node->offset,node->length);
				panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks in use already\n",
					   *actualStartBlock, *actualNumBlocks);
			}
		}
		
		

		err = BlockMarkAllocatedRBTree(vcb, *actualStartBlock, *actualNumBlocks);
		if (err == noErr) {
			
			if ( ALLOC_DEBUG ) {
				REQUIRE_FILE_LOCK(vcb->hfs_allocation_vp, false);
				if (!hfs_isallocated(hfsmp, *actualStartBlock, *actualNumBlocks)) {
					panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks not in use yet\n",
						   *actualStartBlock, *actualNumBlocks);
				}
				check_rbtree_extents (VCBTOHFS(vcb), *actualStartBlock, *actualNumBlocks, ASSERT_ALLOC);		
			}		
			
			return err;
		}
	}
	
	

	search_sentinel.offset = hfsmp->hfs_metazone_end;
	search_sentinel.length = minBlocks;
	
	if ((vcb->hfs_flags & HFS_HAS_SPARSE_DEVICE) && (forceContig == 0)) {
		
		node = extent_tree_off_search_next(&hfsmp->offset_tree, &search_sentinel);		
	}
	else {
		

		node = extent_tree_off_search_nextWithSize (&hfsmp->offset_tree, &search_sentinel);
		
		if (node == NULL) {
			extent_node_t *metaend_node;
			

			metaend_node = extent_tree_off_search_prev(&hfsmp->offset_tree, &search_sentinel);
			
			if ((metaend_node) && (metaend_node->offset < hfsmp->hfs_metazone_end)) {
				u_int32_t node_end = metaend_node->offset + metaend_node->length;
				if (node_end > hfsmp->hfs_metazone_end) {
					u_int32_t modified_length = node_end - hfsmp->hfs_metazone_end;
					if (modified_length >= minBlocks) {
						

						tempnode.offset = hfsmp->hfs_metazone_end;
						tempnode.length = MIN(minBlocks, node_end - tempnode.offset);
						node = &tempnode;
					}
				}
			}
		}
	}
	
	 
	
	if ((!node) && useMetaZone) {
		search_sentinel.offset = 0;
		search_sentinel.length = minBlocks;
		node = extent_tree_off_search_nextWithSize (&hfsmp->offset_tree, &search_sentinel);
	}
	
	
	if ((node) && (node->length >= minBlocks)) {
		*actualStartBlock = node->offset;
		if (node->length >= maxBlocks) {
			*actualNumBlocks = maxBlocks;
		}
		else {
			*actualNumBlocks = node->length;
		}

		err = BlockMarkAllocatedRBTree(vcb, *actualStartBlock, *actualNumBlocks);
		
		if (err == noErr) {
			if ( ALLOC_DEBUG ) {
				REQUIRE_FILE_LOCK(vcb->hfs_allocation_vp, false);
				if (!hfs_isallocated(hfsmp, *actualStartBlock, *actualNumBlocks)) {
					panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks not in use yet\n",
						   *actualStartBlock, *actualNumBlocks);
				}
				check_rbtree_extents (VCBTOHFS(vcb), *actualStartBlock, *actualNumBlocks, ASSERT_ALLOC);		
			}
		}
	}
	else {
		int destroy_trees = 0;
		

		if (destroy_trees) {
			DestroyTrees(VCBTOHFS(vcb));
			
			ResetVCBFreeExtCache(VCBTOHFS(vcb));
		}
		
		if (ALLOC_DEBUG) {
			printf("HFS allocator: No space on FS (%s). Node  %p Start %d Min %d, Max %d, Tree still alive.\n", 
				   hfsmp->vcbVN, node, startingBlock, minBlocks, maxBlocks);
			
			
			extent_tree_offset_print(&hfsmp->offset_tree);
			
			printf("HFS allocator: Done printing list on FS (%s). Min %d, Max %d, Tree still alive.\n", 
				   hfsmp->vcbVN, minBlocks, maxBlocks);

			
		}
		err = dskFulErr;
	}
	
	if (err == noErr) {
		if (ALLOC_DEBUG) {
			if ((*actualStartBlock + *actualNumBlocks) > vcb->allocLimit)
				panic("hfs: BlockAllocateAny: allocation overflow on \"%s\"", vcb->vcbVN);
		}
	}
	else {
		*actualStartBlock = 0;
		*actualNumBlocks = 0;
	}
	
	return err;
	
}
#endif

static OSErr BlockAllocateAny(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	register u_int32_t	endingBlock,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks)
{
	
#if CONFIG_HFS_ALLOC_RBTREE
	if (hfs_isrbtree_active(VCBTOHFS(vcb))) {
		return BlockAllocateAnyRBTree(vcb, startingBlock, maxBlocks, useMetaZone, actualStartBlock, actualNumBlocks);
	}
#endif
	return BlockAllocateAnyBitmap(vcb, startingBlock, endingBlock, maxBlocks, useMetaZone, actualStartBlock, actualNumBlocks);

}

#if CONFIG_HFS_ALLOC_RBTREE

static OSErr BlockAllocateAnyRBTree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks)
{	
	OSErr err;
	
	

	
	err = BlockAllocateContigRBTree(vcb, startingBlock, 1, maxBlocks, useMetaZone, 
									actualStartBlock, actualNumBlocks, 0);
	return err;
	
}
#endif

static OSErr BlockAllocateAnyBitmap(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	register u_int32_t	endingBlock,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks)
{
	OSErr			err;
	register u_int32_t	block;			
	register u_int32_t	currentWord;	
	register u_int32_t	bitMask;		
	register u_int32_t	wordsLeft;		
	u_int32_t  *buffer = NULL;
	u_int32_t  *currCache = NULL;
	uintptr_t  blockRef;
	u_int32_t  bitsPerBlock;
	u_int32_t  wordsPerBlock;
	Boolean dirty = false;
	struct hfsmount *hfsmp = VCBTOHFS(vcb);

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ALLOC_ANY_BITMAP | DBG_FUNC_START, startingBlock, endingBlock, maxBlocks, useMetaZone, 0);

	

	if (!useMetaZone && (vcb->hfs_flags & HFS_METADATA_ZONE)) {
		if (startingBlock <= vcb->hfs_metazone_end) {
			if (endingBlock > (vcb->hfs_metazone_end + 2))
				startingBlock = vcb->hfs_metazone_end + 1;
			else {
				err = dskFulErr;
				goto Exit;
			}
		}
	}

	
	if (maxBlocks > (endingBlock - startingBlock)) {
		maxBlocks = endingBlock - startingBlock;
	}

	
	
	
	err = ReadBitmapBlock(vcb, startingBlock, &currCache, &blockRef);
	if (err != noErr) goto Exit;
	buffer = currCache;

	
	
	
	{
		u_int32_t wordIndexInBlock;
		
		bitsPerBlock  = vcb->vcbVBMIOSize * kBitsPerByte;
		wordsPerBlock = vcb->vcbVBMIOSize / kBytesPerWord;

		wordIndexInBlock = (startingBlock & (bitsPerBlock-1)) / kBitsPerWord;
		buffer += wordIndexInBlock;
		wordsLeft = wordsPerBlock - wordIndexInBlock;
		currentWord = SWAP_BE32 (*buffer);
		bitMask = kHighBitInWordMask >> (startingBlock & kBitsWithinWordMask);
	}
	
	
	
	
	block=startingBlock;
	while (block < endingBlock) {
		if ((currentWord & bitMask) == 0)
			break;

		
		++block;
		bitMask >>= 1;
		if (bitMask == 0) {
			
			bitMask = kHighBitInWordMask;
			++buffer;

			if (--wordsLeft == 0) {
				
				buffer = currCache = NULL;
				err = ReleaseBitmapBlock(vcb, blockRef, false);
				if (err != noErr) goto Exit;

				

				if (!useMetaZone) {
					block = NextBitmapBlock(vcb, block);
				}
				if (block >= endingBlock) {
					err = dskFulErr;
					goto Exit;
				}

				err = ReadBitmapBlock(vcb, block, &currCache, &blockRef);
				if (err != noErr) goto Exit;
				buffer = currCache;

				wordsLeft = wordsPerBlock;
			}
			currentWord = SWAP_BE32 (*buffer);
		}
	}

	
	
	if (block >= endingBlock) {
		err = dskFulErr;
		goto Exit;
	}

	
	*actualStartBlock = block;
	dirty = true;
	
	
	
	
	
	if (block < (endingBlock-maxBlocks)) {
		endingBlock = block + maxBlocks;	
	}
	
	
	if (hfsmp->jnl) {
		journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
	}

	
	
	
	while ((currentWord & bitMask) == 0) {
		
		currentWord |= bitMask;
		
		
		++block;
		if (block == endingBlock)
			break;

		
		bitMask >>= 1;
		if (bitMask == 0) {
			*buffer = SWAP_BE32 (currentWord);					
			
			
			bitMask = kHighBitInWordMask;
			++buffer;
			
			if (--wordsLeft == 0) {
				
				buffer = currCache = NULL;
				err = ReleaseBitmapBlock(vcb, blockRef, true);
				if (err != noErr) goto Exit;

				

				if (!useMetaZone) {
					u_int32_t nextBlock;

					nextBlock = NextBitmapBlock(vcb, block);
					if (nextBlock != block) {
						goto Exit;  
					}
				}

				err = ReadBitmapBlock(vcb, block, &currCache, &blockRef);
				if (err != noErr) goto Exit;
				buffer = currCache;

				
				if (hfsmp->jnl) {
					journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
				}
				
				wordsLeft = wordsPerBlock;
			}
			
			currentWord = SWAP_BE32 (*buffer);
		}
	}
	*buffer = SWAP_BE32 (currentWord);							

Exit:
	if (err == noErr) {
		*actualNumBlocks = block - *actualStartBlock;

		
		if ((*actualStartBlock + *actualNumBlocks) > vcb->allocLimit) {
			panic("hfs: BlockAllocateAny: allocation overflow on \"%s\"", vcb->vcbVN);
		}
		
		

		hfs_unmap_alloc_extent (vcb, *actualStartBlock, *actualNumBlocks);
	}
	else {
		*actualStartBlock = 0;
		*actualNumBlocks = 0;
	}

	if (currCache)
		(void) ReleaseBitmapBlock(vcb, blockRef, dirty);

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ALLOC_ANY_BITMAP | DBG_FUNC_END, err, *actualStartBlock, *actualNumBlocks, 0, 0);

	return err;
}

static OSErr BlockAllocateKnown(
	ExtendedVCB		*vcb,
	u_int32_t		maxBlocks,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks)
{
	OSErr			err;	
	u_int32_t		foundBlocks;

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ALLOC_KNOWN_BITMAP | DBG_FUNC_START, 0, 0, maxBlocks, 0, 0);

	HFS_MOUNT_LOCK(vcb, TRUE);
	lck_spin_lock(&vcb->vcbFreeExtLock);
	if ((hfs_isrbtree_active(vcb) == true) || 
		vcb->vcbFreeExtCnt == 0 || 
	    vcb->vcbFreeExt[0].blockCount == 0) {
		lck_spin_unlock(&vcb->vcbFreeExtLock);
		HFS_MOUNT_UNLOCK(vcb, TRUE);
		if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
			KERNEL_DEBUG_CONSTANT(HFSDBG_ALLOC_KNOWN_BITMAP | DBG_FUNC_END, dskFulErr, *actualStartBlock, *actualNumBlocks, 0, 0);
		return dskFulErr;
	}
	lck_spin_unlock(&vcb->vcbFreeExtLock);
	HFS_MOUNT_UNLOCK(vcb, TRUE);

	lck_spin_lock(&vcb->vcbFreeExtLock);

	
	*actualStartBlock = vcb->vcbFreeExt[0].startBlock;
	foundBlocks = vcb->vcbFreeExt[0].blockCount;
	if (foundBlocks > maxBlocks)
		foundBlocks = maxBlocks;
	*actualNumBlocks = foundBlocks;
	
	lck_spin_unlock(&vcb->vcbFreeExtLock);

	remove_free_extent_cache(vcb, *actualStartBlock, *actualNumBlocks);
	
	
	if ((*actualStartBlock + *actualNumBlocks) > vcb->allocLimit) 
	{
		printf ("hfs: BlockAllocateKnown() found allocation overflow on \"%s\"", vcb->vcbVN);
		hfs_mark_volume_inconsistent(vcb);
		*actualStartBlock = 0;
		*actualNumBlocks = 0;
		err = EIO;
	} 
	else 
	{
		
		
		
		err = BlockMarkAllocatedInternal(vcb, *actualStartBlock, *actualNumBlocks);
	}

	sanity_check_free_ext(vcb, 0);

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ALLOC_KNOWN_BITMAP | DBG_FUNC_END, err, *actualStartBlock, *actualNumBlocks, 0, 0);

	return err;
}

OSErr BlockMarkAllocated(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	register u_int32_t	numBlocks)
{
	struct hfsmount *hfsmp;
	
	hfsmp = VCBTOHFS(vcb);
#if CONFIG_HFS_ALLOC_RBTREE
	if (hfs_isrbtree_active(hfsmp)) {
		int err;
		
		if ((startingBlock >= hfsmp->offset_block_end) && 
			(hfsmp->hfs_flags & HFS_RESIZE_IN_PROGRESS)) {
			

			goto justbitmap;
		}
		
		err = BlockMarkAllocatedRBTree(vcb, startingBlock, numBlocks);
		if (err == noErr) {
			if ( ALLOC_DEBUG ) {
				REQUIRE_FILE_LOCK(hfsmp->hfs_allocation_vp, false);
				if (!hfs_isallocated(hfsmp, startingBlock, numBlocks)) {
					panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks not in use yet\n",
						   startingBlock, numBlocks);
				}
				check_rbtree_extents (hfsmp, startingBlock, numBlocks, ASSERT_ALLOC);		
			}
		}
		return err;

	}
justbitmap:
#endif

	return BlockMarkAllocatedInternal(vcb, startingBlock, numBlocks);
	
}

static 
OSErr BlockMarkAllocatedInternal (
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	register u_int32_t	numBlocks)
{
	OSErr			err;
	register u_int32_t	*currentWord;	
	register u_int32_t	wordsLeft;		
	register u_int32_t	bitMask;		
	u_int32_t		firstBit;		
	u_int32_t		numBits;		
	u_int32_t		*buffer = NULL;
	uintptr_t  blockRef;
	u_int32_t  bitsPerBlock;
	u_int32_t  wordsPerBlock;
	
	struct hfsmount *hfsmp = VCBTOHFS(vcb);

	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_MARK_ALLOC_BITMAP | DBG_FUNC_START, startingBlock, numBlocks, 0, 0, 0);

	hfs_unmap_alloc_extent(vcb, startingBlock, numBlocks);
	
	
	
	

	err = ReadBitmapBlock(vcb, startingBlock, &buffer, &blockRef);
	if (err != noErr) goto Exit;
	
	
	
	{
		u_int32_t wordIndexInBlock;
		
		bitsPerBlock  = vcb->vcbVBMIOSize * kBitsPerByte;
		wordsPerBlock = vcb->vcbVBMIOSize / kBytesPerWord;

		wordIndexInBlock = (startingBlock & (bitsPerBlock-1)) / kBitsPerWord;
		currentWord = buffer + wordIndexInBlock;
		wordsLeft = wordsPerBlock - wordIndexInBlock;
	}
	
	
	if (hfsmp->jnl) {
		journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
	}

	
	
	
	
	

	firstBit = startingBlock % kBitsPerWord;
	if (firstBit != 0) {
		bitMask = kAllBitsSetInWord >> firstBit;	
		numBits = kBitsPerWord - firstBit;			
		if (numBits > numBlocks) {
			numBits = numBlocks;					
			bitMask &= ~(kAllBitsSetInWord >> (firstBit + numBits));	
		}
#if DEBUG_BUILD
		if ((*currentWord & SWAP_BE32 (bitMask)) != 0) {
			panic("hfs: BlockMarkAllocatedInternal: blocks already allocated!");
		}
#endif
		*currentWord |= SWAP_BE32 (bitMask);		
		numBlocks -= numBits;						

		++currentWord;								
		--wordsLeft;								
	}

	
	
	

	bitMask = kAllBitsSetInWord;					
	while (numBlocks >= kBitsPerWord) {
		if (wordsLeft == 0) {
			
			startingBlock += bitsPerBlock;			
			
			buffer = NULL;
			err = ReleaseBitmapBlock(vcb, blockRef, true);
			if (err != noErr) goto Exit;

			err = ReadBitmapBlock(vcb, startingBlock, &buffer, &blockRef);
			if (err != noErr) goto Exit;

			
			if (hfsmp->jnl) {
				journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
			}

			
			currentWord = buffer;
			wordsLeft = wordsPerBlock;
		}
#if DEBUG_BUILD
		if (*currentWord != 0) {
			panic("hfs: BlockMarkAllocatedInternal: blocks already allocated!");
		}
#endif
		*currentWord = SWAP_BE32 (bitMask);
		numBlocks -= kBitsPerWord;

		++currentWord;								
		--wordsLeft;								
	}
	
	
	
	
	
	if (numBlocks != 0) {
		bitMask = ~(kAllBitsSetInWord >> numBlocks);	
		if (wordsLeft == 0) {
			
			startingBlock += bitsPerBlock;				
			
			buffer = NULL;
			err = ReleaseBitmapBlock(vcb, blockRef, true);
			if (err != noErr) goto Exit;

			err = ReadBitmapBlock(vcb, startingBlock, &buffer, &blockRef);
			if (err != noErr) goto Exit;

			
			if (hfsmp->jnl) {
				journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
			}
			
			
			currentWord = buffer;
			wordsLeft = wordsPerBlock;
		}
#if DEBUG_BUILD
		if ((*currentWord & SWAP_BE32 (bitMask)) != 0) {
			panic("hfs: BlockMarkAllocatedInternal: blocks already allocated!");
		}
#endif
		*currentWord |= SWAP_BE32 (bitMask);			

		
	}

Exit:

	if (buffer)
		(void)ReleaseBitmapBlock(vcb, blockRef, true);

	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_MARK_ALLOC_BITMAP | DBG_FUNC_END, err, 0, 0, 0, 0);

	return err;
}

#if CONFIG_HFS_ALLOC_RBTREE

static OSErr BlockMarkAllocatedRBTree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		numBlocks)
{
	OSErr err;
	struct hfsmount *hfsmp  = VCBTOHFS(vcb);
	int rb_err = 0;

	
	if (ALLOC_DEBUG) {
		REQUIRE_FILE_LOCK(vcb->hfs_allocation_vp, false);
		if (hfs_isallocated(hfsmp, startingBlock, numBlocks)) {
			panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks in use already\n",
				   startingBlock, numBlocks);
		}
		check_rbtree_extents (VCBTOHFS(vcb), startingBlock, numBlocks, ASSERT_FREE);		
	}
	
	err = BlockMarkAllocatedInternal (vcb, startingBlock, numBlocks);
	
	if (err == noErr) {

		if (ALLOC_DEBUG) {
			if (!hfs_isallocated(hfsmp, startingBlock, numBlocks)) {
				panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks not in use yet!\n",
					   startingBlock, numBlocks);
			}
		}
		
		

		rb_err = extent_tree_offset_alloc_space(&hfsmp->offset_tree, numBlocks, startingBlock);
		if (rb_err) {
			if (ALLOC_DEBUG) {
				printf("HFS RBTree Allocator: Could not mark blocks as in-use! %d \n", rb_err);
			}
			
			

			extent_node_t *node = NULL;
			extent_node_t search_sentinel;
			search_sentinel.offset = startingBlock;
			
			node = extent_tree_off_search_prev(&hfsmp->offset_tree, &search_sentinel);
			
			if (node) {
				rb_err = extent_tree_offset_alloc_unaligned (&hfsmp->offset_tree, numBlocks, startingBlock);
			}
			
			if (ALLOC_DEBUG) {
				if (rb_err) {
					printf ("HFS RBTree Allocator: Still Couldn't mark blocks as in-use! %d\n", rb_err);
				}
			}
		}
		if (ALLOC_DEBUG) {
			check_rbtree_extents (VCBTOHFS(vcb), startingBlock, numBlocks, ASSERT_ALLOC);		
		}
	}
	
	

	if (rb_err) {
		
		hfsmp->extent_tree_flags |= HFS_ALLOC_RB_ERRORED;
		DestroyTrees(hfsmp);
		
		ResetVCBFreeExtCache(hfsmp);
		printf("HFS: Red-Black Allocator Tree BlockMarkAllocated error\n");
	}
	
	return err;
}
#endif

OSErr BlockMarkFree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	register u_int32_t	numBlocks)
{
	struct hfsmount *hfsmp;
	hfsmp = VCBTOHFS(vcb);
#if CONFIG_HFS_ALLOC_RBTREE		
	if (hfs_isrbtree_active(hfsmp)) {		
		int err;
		
		if ((startingBlock >= hfsmp->offset_block_end) && 
			(hfsmp->hfs_flags & HFS_RESIZE_IN_PROGRESS)) {
			

			goto justbitmap;
		}
		
		err = BlockMarkFreeRBTree(vcb, startingBlock, numBlocks);
		if (err == noErr) {
			if ( ALLOC_DEBUG ) {
				REQUIRE_FILE_LOCK(hfsmp->hfs_allocation_vp, false);
				if (hfs_isallocated(hfsmp, startingBlock, numBlocks)) {
					panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks in use!\n",
						   startingBlock, numBlocks);
				}
				check_rbtree_extents (hfsmp, startingBlock, numBlocks, ASSERT_FREE);		
			}
		}
		return err;
	}
justbitmap:
#endif
	return BlockMarkFreeInternal(vcb, startingBlock, numBlocks, true);
	
}

OSErr BlockMarkFreeUnused(ExtendedVCB *vcb, u_int32_t startingBlock, register u_int32_t	numBlocks)
{
	int error = 0;
	struct hfsmount *hfsmp = VCBTOHFS(vcb);
	u_int32_t curNumBlocks;
	u_int32_t  bitsPerBlock;
	u_int32_t lastBit;

	
	bitsPerBlock  = hfsmp->vcbVBMIOSize * kBitsPerByte;

	

	lastBit = ((startingBlock + (bitsPerBlock - 1))/bitsPerBlock) * bitsPerBlock;
	curNumBlocks = lastBit - startingBlock;
	if (curNumBlocks > numBlocks) {
		curNumBlocks = numBlocks;
	}
	error = BlockMarkFreeInternal(vcb, startingBlock, curNumBlocks, false);
	if (error) {
		return error;
	}
	startingBlock += curNumBlocks;
	numBlocks -= curNumBlocks;

	

	while (numBlocks) {
		if (numBlocks >= bitsPerBlock) {
			curNumBlocks = bitsPerBlock;
		} else {
			curNumBlocks = numBlocks;
		}
		if (hfs_isallocated(hfsmp, startingBlock, curNumBlocks) == true) {
			error = BlockMarkFreeInternal(vcb, startingBlock, curNumBlocks, false);
			if (error) {
				return error;
			}
		}
		startingBlock += curNumBlocks;
		numBlocks -= curNumBlocks;
	}

	return error;
}

static 
OSErr BlockMarkFreeInternal(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock_in,
	register u_int32_t	numBlocks_in,
	Boolean 		do_validate)
{
	OSErr		err;
	u_int32_t	startingBlock = startingBlock_in;
	u_int32_t	numBlocks = numBlocks_in;
	uint32_t	unmapStart = startingBlock_in;
	uint32_t	unmapCount = numBlocks_in;
	uint32_t	wordIndexInBlock;
	u_int32_t	*currentWord;	
	u_int32_t	wordsLeft;		
	u_int32_t	bitMask;		
	u_int32_t	currentBit;		
	u_int32_t	numBits;		
	u_int32_t	*buffer = NULL;
	uintptr_t	blockRef;
	u_int32_t	bitsPerBlock;
	u_int32_t	wordsPerBlock;
    
	struct hfsmount *hfsmp = VCBTOHFS(vcb);
	
	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_MARK_FREE_BITMAP | DBG_FUNC_START, startingBlock_in, numBlocks_in, do_validate, 0, 0);

	

	if ((do_validate == true) && 
	    (startingBlock + numBlocks > vcb->totalBlocks)) {
		if (ALLOC_DEBUG) {
			panic ("BlockMarkFreeInternal() free non-existent blocks at %u (numBlock=%u) on vol %s\n", startingBlock, numBlocks, vcb->vcbVN);
		}
		
		printf ("hfs: BlockMarkFreeInternal() trying to free non-existent blocks starting at %u (numBlock=%u) on volume %s\n", startingBlock, numBlocks, vcb->vcbVN);
		hfs_mark_volume_inconsistent(vcb);
		err = EIO;
		goto Exit;
	}
	
	
	
	
	
	err = ReadBitmapBlock(vcb, startingBlock, &buffer, &blockRef);
	if (err != noErr) goto Exit;
	
	if (hfsmp->jnl) {
		journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
	}
	
	
	
	
	bitsPerBlock  = vcb->vcbVBMIOSize * kBitsPerByte;
	wordsPerBlock = vcb->vcbVBMIOSize / kBytesPerWord;
	wordIndexInBlock = (startingBlock & (bitsPerBlock-1)) / kBitsPerWord;
	
	
	
	
	
	
	currentWord = buffer + wordIndexInBlock;
	currentBit = startingBlock % kBitsPerWord;
	bitMask = kHighBitInWordMask >> currentBit;
	while (true) {
		
		bitMask <<= 1;
		if (bitMask == 0) {
			if (--currentWord < buffer)
				break;
			bitMask = kLowBitInWordMask;
		}
		
		if (*currentWord & SWAP_BE32(bitMask))
			break;	
		--unmapStart;
		++unmapCount;
	}
	
	
	
	
	
	
	
	currentWord = buffer + wordIndexInBlock;
	wordsLeft = wordsPerBlock - wordIndexInBlock;
	currentBit = startingBlock % kBitsPerWord;
	if (currentBit != 0) {
		bitMask = kAllBitsSetInWord >> currentBit;	
		numBits = kBitsPerWord - currentBit;		
		if (numBits > numBlocks) {
			numBits = numBlocks;					
			bitMask &= ~(kAllBitsSetInWord >> (currentBit + numBits));	
		}
		if ((do_validate == true) && 
		    (*currentWord & SWAP_BE32 (bitMask)) != SWAP_BE32 (bitMask)) {
			goto Corruption;
		}
		*currentWord &= SWAP_BE32 (~bitMask);		
		numBlocks -= numBits;						
		
		++currentWord;								
		--wordsLeft;								
	}
	
	
	
	
	
	while (numBlocks >= kBitsPerWord) {
		if (wordsLeft == 0) {
			
			startingBlock += bitsPerBlock;			
			
			buffer = NULL;
			err = ReleaseBitmapBlock(vcb, blockRef, true);
			if (err != noErr) goto Exit;
			
			err = ReadBitmapBlock(vcb, startingBlock, &buffer, &blockRef);
			if (err != noErr) goto Exit;
			
			
			if (hfsmp->jnl) {
				journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
			}
			
			
			currentWord = buffer;
			wordsLeft = wordsPerBlock;
		}
		if ((do_validate == true) && 
		    (*currentWord != SWAP_BE32 (kAllBitsSetInWord))) {
			goto Corruption;
		}
		*currentWord = 0;							
		numBlocks -= kBitsPerWord;
		
		++currentWord;								
		--wordsLeft;									
	}
	
	
	
	
	
	if (numBlocks != 0) {
		bitMask = ~(kAllBitsSetInWord >> numBlocks);	
		if (wordsLeft == 0) {
			
			startingBlock += bitsPerBlock;				
			
			buffer = NULL;
			err = ReleaseBitmapBlock(vcb, blockRef, true);
			if (err != noErr) goto Exit;
			
			err = ReadBitmapBlock(vcb, startingBlock, &buffer, &blockRef);
			if (err != noErr) goto Exit;
			
			
			if (hfsmp->jnl) {
				journal_modify_block_start(hfsmp->jnl, (struct buf *)blockRef);
			}
			
			
			currentWord = buffer;
			wordsLeft = wordsPerBlock;
		}
		if ((do_validate == true) && 
		    (*currentWord & SWAP_BE32 (bitMask)) != SWAP_BE32 (bitMask)) {
			goto Corruption;
		}
		*currentWord &= SWAP_BE32 (~bitMask);			
		
		
	}
	
	
	
	
	
	wordIndexInBlock = ((startingBlock_in + numBlocks_in - 1) & (bitsPerBlock-1)) / kBitsPerWord;
	wordsLeft = wordsPerBlock - wordIndexInBlock;
	currentWord = buffer + wordIndexInBlock;
	currentBit = (startingBlock_in + numBlocks_in - 1) % kBitsPerWord;
	bitMask = kHighBitInWordMask >> currentBit;
	while (true) {
		
		bitMask >>= 1;
		if (bitMask == 0) {
			if (--wordsLeft == 0)
				break;
			++currentWord;
			bitMask = kHighBitInWordMask;
		}
		
		if (*currentWord & SWAP_BE32(bitMask))
			break;	
		++unmapCount;
	}
	
Exit:
	
	if (buffer)
		(void)ReleaseBitmapBlock(vcb, blockRef, true);
	
	if (err == noErr) {
		hfs_unmap_free_extent(vcb, unmapStart, unmapCount);
	}

	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_MARK_FREE_BITMAP | DBG_FUNC_END, err, 0, 0, 0, 0);

	return err;
	
Corruption:
#if DEBUG_BUILD
	panic("hfs: BlockMarkFreeInternal: blocks not allocated!");
#else
	printf ("hfs: BlockMarkFreeInternal() trying to free unallocated blocks on volume %s\n", vcb->vcbVN);
	hfs_mark_volume_inconsistent(vcb);
	err = EIO;
	goto Exit;
#endif
}

#if CONFIG_HFS_ALLOC_RBTREE

OSErr BlockMarkFreeRBTree(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	register u_int32_t	numBlocks)
{
	OSErr err;
	struct hfsmount *hfsmp  = VCBTOHFS(vcb);
	int rb_err = 0;
	
	if (ALLOC_DEBUG) {
		REQUIRE_FILE_LOCK(vcb->hfs_allocation_vp, false);
		if (!hfs_isallocated(hfsmp, startingBlock, numBlocks)) {
			panic ("HFS RBTree Allocator: Trying to free blocks starting @ %x for %x but blocks not in use! \n",
				   startingBlock, numBlocks);
		}
		check_rbtree_extents (VCBTOHFS(vcb), startingBlock, numBlocks, ASSERT_ALLOC);		
	}	
	
	err = BlockMarkFreeInternal(vcb, startingBlock, numBlocks, true);
	
	if (err == noErr) {
		
		

		if ((startingBlock >= hfsmp->offset_block_end) && 
			(hfsmp->hfs_flags & HFS_RESIZE_IN_PROGRESS)) {
			goto free_error;
		}
		
		extent_node_t *newnode;
		
		if (ALLOC_DEBUG) {
			

			if (hfs_isallocated(hfsmp, startingBlock, numBlocks)) {
				panic ("HFS RBTree Allocator: Blocks starting @ %x for %x blocks still marked in-use!\n",
					   startingBlock, numBlocks);
			}
		}		
		
		if ((hfsmp->extent_tree_flags & HFS_ALLOC_RB_ACTIVE) == 0) {
			if (startingBlock >= hfsmp->offset_block_end) {
				

							
				rb_err = 0;
				goto free_error;
			}
		}
		
		newnode = extent_tree_free_space(&hfsmp->offset_tree, numBlocks, startingBlock);
		if (newnode == NULL) {
			rb_err = 1;
			goto free_error;
		}
		
		if (ALLOC_DEBUG) {
			check_rbtree_extents (VCBTOHFS(vcb), startingBlock, numBlocks, ASSERT_FREE);
		}
		
	}
	
free_error:
	

	if (rb_err) {
		
		hfsmp->extent_tree_flags |= HFS_ALLOC_RB_ERRORED;
		DestroyTrees(hfsmp);
		
		ResetVCBFreeExtCache(hfsmp);
		printf("HFS: Red-Black Allocator Tree BlockMarkFree error\n");
	}
	
	
	return err;
	
}
#endif

static OSErr BlockFindContiguous(
	ExtendedVCB		*vcb,
	u_int32_t		startingBlock,
	u_int32_t		endingBlock,
	u_int32_t		minBlocks,
	u_int32_t		maxBlocks,
	Boolean			useMetaZone,
	u_int32_t		*actualStartBlock,
	u_int32_t		*actualNumBlocks)
{
	OSErr			err;
	register u_int32_t	currentBlock;		
	u_int32_t			firstBlock;			
	u_int32_t			stopBlock;			
	u_int32_t			foundBlocks;		
	u_int32_t			*buffer = NULL;
	register u_int32_t	*currentWord;
	register u_int32_t	bitMask;
	register u_int32_t	wordsLeft;
	register u_int32_t	tempWord;
	uintptr_t  blockRef;
	u_int32_t  wordsPerBlock;
	u_int32_t  updated_free_extent = 0;

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_BLOCK_FIND_CONTIG | DBG_FUNC_START, startingBlock, endingBlock, minBlocks, maxBlocks, 0);

	

	if (!useMetaZone && (vcb->hfs_flags & HFS_METADATA_ZONE)) {
		if (startingBlock <= vcb->hfs_metazone_end) {
			if (endingBlock > (vcb->hfs_metazone_end + 2))
				startingBlock = vcb->hfs_metazone_end + 1;
			else
				goto DiskFull;
		}
	}

	if ((endingBlock - startingBlock) < minBlocks)
	{
		
		
		goto DiskFull;
	}

	stopBlock = endingBlock - minBlocks + 1;
	currentBlock = startingBlock;
	firstBlock = 0;

	

	if (!useMetaZone)
		currentBlock = NextBitmapBlock(vcb, currentBlock);

	
	
	
	err = ReadBitmapBlock(vcb, currentBlock, &buffer, &blockRef);
	if ( err != noErr ) goto ErrorExit;

	
	
	
	wordsPerBlock = vcb->vcbVBMIOSize / kBytesPerWord;

	wordsLeft = (currentBlock / kBitsPerWord) & (wordsPerBlock-1);	
	currentWord = buffer + wordsLeft;
	wordsLeft = wordsPerBlock - wordsLeft;
	
	do
	{
		foundBlocks = 0;
		
		
		
		

		
		
		
		bitMask = currentBlock & kBitsWithinWordMask;
		if (bitMask)
		{			
			tempWord = SWAP_BE32(*currentWord);			
			bitMask = kHighBitInWordMask >> bitMask;
			while (tempWord & bitMask)
			{
				bitMask >>= 1;
				++currentBlock;
			}

			
			if (bitMask)
				goto FoundUnused;

			
			++currentWord;
			--wordsLeft;
		}

		
		
		
		while (currentBlock < stopBlock)
		{
			
			if (wordsLeft == 0)
			{
				buffer = NULL;
				err = ReleaseBitmapBlock(vcb, blockRef, false);
				if (err != noErr) goto ErrorExit;

				

				if (!useMetaZone) {
					currentBlock = NextBitmapBlock(vcb, currentBlock);
					if (currentBlock >= stopBlock) {
						goto LoopExit;
					}
				}

				err = ReadBitmapBlock(vcb, currentBlock, &buffer, &blockRef);
				if ( err != noErr ) goto ErrorExit;
				
				currentWord = buffer;
				wordsLeft = wordsPerBlock;
			}
			
			
			if ((tempWord = SWAP_BE32(*currentWord)) + 1)	
			{
				
				bitMask = kHighBitInWordMask;
				while (tempWord & bitMask)
				{
					bitMask >>= 1;
					++currentBlock;
				}
				
				break;		
			}

			
			currentBlock += kBitsPerWord;
			++currentWord;
			--wordsLeft;
		}

FoundUnused:
		
		if (currentBlock >= stopBlock)
		{
			break;
		}

		
		firstBlock = currentBlock;

		
		
		

		
		
		
		bitMask = currentBlock & kBitsWithinWordMask;
		if (bitMask)
		{
			tempWord = SWAP_BE32(*currentWord);			
			bitMask = kHighBitInWordMask >> bitMask;
			while (bitMask && !(tempWord & bitMask))
			{
				bitMask >>= 1;
				++currentBlock;
			}

			
			if (bitMask)
				goto FoundUsed;

			
			++currentWord;
			--wordsLeft;
		}
		
		
		
		
		while (currentBlock < endingBlock)
		{
			
			if (wordsLeft == 0)
			{
				buffer = NULL;
				err = ReleaseBitmapBlock(vcb, blockRef, false);
				if (err != noErr) goto ErrorExit;

				

				if (!useMetaZone) {
					u_int32_t nextBlock;

					nextBlock = NextBitmapBlock(vcb, currentBlock);
					if (nextBlock != currentBlock) {
						goto LoopExit;  
					}
				}

				err = ReadBitmapBlock(vcb, currentBlock, &buffer, &blockRef);
				if ( err != noErr ) goto ErrorExit;
				
				currentWord = buffer;
				wordsLeft = wordsPerBlock;
			}
			
			
			if ((tempWord = SWAP_BE32(*currentWord)) != 0)
			{
				
				bitMask = kHighBitInWordMask;
				while (!(tempWord & bitMask))
				{
					bitMask >>= 1;
					++currentBlock;
				}
				
				break;		
			}

			
			currentBlock += kBitsPerWord;
			++currentWord;
			--wordsLeft;
			
			
			if ((currentBlock - firstBlock) >= maxBlocks)
				break;
		}

FoundUsed:
		
		
		if (currentBlock > endingBlock)
			currentBlock = endingBlock;

		
		
		foundBlocks = currentBlock - firstBlock;
		if (foundBlocks > maxBlocks)
			foundBlocks = maxBlocks;
		if (foundBlocks >= minBlocks)
			break;		

		

		updated_free_extent = add_free_extent_cache(vcb, firstBlock, foundBlocks);

	} while (currentBlock < stopBlock);
LoopExit:

	
	if (foundBlocks < minBlocks)
	{
DiskFull:
		err = dskFulErr;
ErrorExit:
		*actualStartBlock = 0;
		*actualNumBlocks = 0;
	}
	else
	{
		err = noErr;
		*actualStartBlock = firstBlock;
		*actualNumBlocks = foundBlocks;
		

		if ((firstBlock + foundBlocks) > vcb->allocLimit) {
			panic("hfs: blk allocation overflow on \"%s\" sb:0x%08x eb:0x%08x cb:0x%08x fb:0x%08x stop:0x%08x min:0x%08x found:0x%08x",
				vcb->vcbVN, startingBlock, endingBlock, currentBlock,
				firstBlock, stopBlock, minBlocks, foundBlocks);
		}
	}
	
	if (updated_free_extent && (vcb->hfs_flags & HFS_HAS_SPARSE_DEVICE)) {
		int i;
		u_int32_t min_start = vcb->totalBlocks;
			
		
		
		lck_spin_lock(&vcb->vcbFreeExtLock);
		for(i=0; i < (int)vcb->vcbFreeExtCnt; i++) {
			if (vcb->vcbFreeExt[i].startBlock < min_start) {
				min_start = vcb->vcbFreeExt[i].startBlock;
			}
		}
		lck_spin_unlock(&vcb->vcbFreeExtLock);
		if (min_start != vcb->totalBlocks) {
			if (min_start < vcb->nextAllocation) {
				vcb->nextAllocation = min_start;
			}
			if (min_start < vcb->sparseAllocation) {
				vcb->sparseAllocation = min_start;
			}
		}
	}
	
	if (buffer)
		(void) ReleaseBitmapBlock(vcb, blockRef, false);

	if (hfs_kdebug_allocation & HFSDBG_ALLOC_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_BLOCK_FIND_CONTIG | DBG_FUNC_END, err, *actualStartBlock, *actualNumBlocks, 0, 0);

	return err;
}

#if CONFIG_HFS_ALLOC_RBTREE

void check_rbtree_extents (struct hfsmount *hfsmp, u_int32_t startBlocks,
								 u_int32_t numBlocks, int shouldBeFree) {
	int alloc;
	extent_node_t *node1 = NULL;
	u_int32_t off1 = 0;
	u_int32_t len1 = 0;
	alloc = hfs_isrbtree_allocated (hfsmp, startBlocks, numBlocks, &node1);
	
	if (node1) {
		off1 = node1->offset;
		len1 = node1->length;
	}
	
	if (shouldBeFree) {
		

 
		if (alloc != 0){
			panic ("HFS check_rbtree_extents: Node (%p) do not exist! "
				   "node1 off (%d),len(%d),, start(%d) end(%d)\n",
				   node1, off1, len1, startBlocks, numBlocks);
		}
	}
	else {
		

		if (alloc == 0){
			panic ("HFS check_rbtree_extents: Node (%p) exists! "
				   "node1 off (%d),len(%d), start(%d) end(%d)\n",
				   node1, off1, len1, startBlocks, numBlocks);
		}
	}
}
#endif

#if CONFIG_HFS_ALLOC_RBTREE

void
hfs_validate_rbtree (struct hfsmount *hfsmp, u_int32_t start, u_int32_t end){
	
	u_int32_t current;
	extent_node_t* node1;
	
	hfs_checktreelinks (hfsmp);
	
	for (current = start; current < end; current++) {
		node1 = NULL;
		int rbtree = hfs_isrbtree_allocated(hfsmp, current, 1, &node1);
		int bitmap = hfs_isallocated(hfsmp, current, 1);
		
		if (bitmap != rbtree){
			panic("HFS: Allocator mismatch @ block %d -- bitmap %d : rbtree %d\n", 
				  current, bitmap, rbtree);
		}
	}
}

void 
hfs_checktreelinks (struct hfsmount *hfsmp) {
	extent_tree_offset_t *tree = &hfsmp->offset_tree;
	
	extent_node_t *current = NULL;
	extent_node_t *next = NULL;
	extent_node_t *treenext;
	
	current = extent_tree_off_first (tree);
	
	while (current) {
		next = current->offset_next;
		treenext = extent_tree_off_next (tree, current);
		if (next != treenext) {
			panic("hfs_checktreelinks: mismatch for node (%p), next: %p , treenext %p !\n", current, next, treenext);
		}
		current = treenext;
	}
}

#endif

#if CONFIG_HFS_ALLOC_RBTREE

static int
hfs_isrbtree_allocated (struct hfsmount *hfsmp, u_int32_t startBlock, 
						u_int32_t numBlocks, extent_node_t **ret_node) {
	
	extent_node_t search_sentinel;
	extent_node_t *node = NULL;
	extent_node_t *nextnode = NULL;
	
	

	search_sentinel.offset = startBlock;
	search_sentinel.length = numBlocks;
	
	node = extent_tree_off_search_prev(&hfsmp->offset_tree, &search_sentinel);
	if (node) {

		*ret_node = node;
		nextnode = extent_tree_off_next (&hfsmp->offset_tree, node);
		if (nextnode != node->offset_next) {
			panic ("hfs_rbtree_isallocated: Next pointers out of sync!\n");
		}
				
		

 
	
		if ((node->offset + node->length) >= (startBlock + numBlocks)) {
			if (node->offset > startBlock) {
				panic ("hfs_rbtree_isallocated: bad node ordering!");
			}	
			return 0;
		}
	}	
	

	
	return 1;
}

#endif

static int num_bits_set(u_int32_t num) 
{
	int count;

	for (count = 0; num; count++) {
		num &= num - 1;
	}

	return count;
}

static int 
hfs_isallocated_internal(struct hfsmount *hfsmp, u_int32_t startingBlock, 
		u_int32_t numBlocks, Boolean stop_on_first, u_int32_t *allocCount)
{
	u_int32_t  *currentWord;   
	u_int32_t  wordsLeft;      
	u_int32_t  bitMask;        
	u_int32_t  firstBit;       
	u_int32_t  numBits;        
	u_int32_t  *buffer = NULL;
	uintptr_t  blockRef;
	u_int32_t  bitsPerBlock;
	u_int32_t  wordsPerBlock;
 	u_int32_t  blockCount = 0;
	int  error;

	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_IS_ALLOCATED | DBG_FUNC_START, startingBlock, numBlocks, stop_on_first, 0, 0);

	

	error = ReadBitmapBlock(hfsmp, startingBlock, &buffer, &blockRef);
	if (error)
		goto JustReturn;

	

	{
		u_int32_t wordIndexInBlock;
		
		bitsPerBlock  = hfsmp->vcbVBMIOSize * kBitsPerByte;
		wordsPerBlock = hfsmp->vcbVBMIOSize / kBytesPerWord;

		wordIndexInBlock = (startingBlock & (bitsPerBlock-1)) / kBitsPerWord;
		currentWord = buffer + wordIndexInBlock;
		wordsLeft = wordsPerBlock - wordIndexInBlock;
	}
	
	

	firstBit = startingBlock % kBitsPerWord;
	if (firstBit != 0) {
		bitMask = kAllBitsSetInWord >> firstBit;
		numBits = kBitsPerWord - firstBit;
		if (numBits > numBlocks) {
			numBits = numBlocks;
			bitMask &= ~(kAllBitsSetInWord >> (firstBit + numBits));
		}
		if ((*currentWord & SWAP_BE32 (bitMask)) != 0) {
			if (stop_on_first) {
				blockCount = 1;
				goto Exit;
			}
			blockCount += num_bits_set(*currentWord & SWAP_BE32 (bitMask));
		}
		numBlocks -= numBits;
		++currentWord;
		--wordsLeft;
	}

	

	while (numBlocks >= kBitsPerWord) {
		if (wordsLeft == 0) {
			
			startingBlock += bitsPerBlock;
			
			buffer = NULL;
			error = ReleaseBitmapBlock(hfsmp, blockRef, false);
			if (error) goto Exit;

			error = ReadBitmapBlock(hfsmp, startingBlock, &buffer, &blockRef);
			if (error) goto Exit;

			
			currentWord = buffer;
			wordsLeft = wordsPerBlock;
		}
		if (*currentWord != 0) {
			if (stop_on_first) {
				blockCount = 1;
				goto Exit;
			} 
			blockCount += num_bits_set(*currentWord);
		}
		numBlocks -= kBitsPerWord;
		++currentWord;
		--wordsLeft;
	}
	
	

	if (numBlocks != 0) {
		bitMask = ~(kAllBitsSetInWord >> numBlocks);
		if (wordsLeft == 0) {
			
			startingBlock += bitsPerBlock;
			
			buffer = NULL;
			error = ReleaseBitmapBlock(hfsmp, blockRef, false);
			if (error) goto Exit;

			error = ReadBitmapBlock(hfsmp, startingBlock, &buffer, &blockRef);
			if (error) goto Exit;

			currentWord = buffer;
			wordsLeft = wordsPerBlock;
		}
		if ((*currentWord & SWAP_BE32 (bitMask)) != 0) {
			if (stop_on_first) {
				blockCount = 1;
				goto Exit;
			}
			blockCount += num_bits_set(*currentWord & SWAP_BE32 (bitMask));
		}
	}
Exit:
	if (buffer) {
		(void)ReleaseBitmapBlock(hfsmp, blockRef, false);
	}
	if (allocCount) {
		*allocCount = blockCount;
	}

JustReturn:
	if (hfs_kdebug_allocation & HFSDBG_BITMAP_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_IS_ALLOCATED | DBG_FUNC_END, error, 0, blockCount, 0, 0);

	return (error);
}

int
hfs_count_allocated(struct hfsmount *hfsmp, u_int32_t startBlock,
		u_int32_t numBlocks, u_int32_t *allocCount)
{
	return hfs_isallocated_internal(hfsmp, startBlock, numBlocks, false, allocCount);
}

int 
hfs_isallocated(struct hfsmount *hfsmp, u_int32_t startingBlock, u_int32_t numBlocks)
{
	int error; 
	u_int32_t allocCount;

	error = hfs_isallocated_internal(hfsmp, startingBlock, numBlocks, true, &allocCount);
	if (error) {
		

		return 1;
	} else {
		

		return allocCount;
	}
} 

__private_extern__
int 
hfs_isrbtree_active(struct hfsmount *hfsmp){
	
	
	
	
#if CONFIG_HFS_ALLOC_RBTREE
	if (ALLOC_DEBUG) {
		REQUIRE_FILE_LOCK(hfsmp->hfs_allocation_vp, false);
	}
	if (hfsmp){
		
		if (hfsmp->extent_tree_flags & HFS_ALLOC_RB_ENABLED) {
			return 1;
		}
	}
#else
	#pragma unused (hfsmp)
#endif
	
	return 0;
}

static int hfs_alloc_scan_block(struct hfsmount *hfsmp, u_int32_t startbit, 
                                u_int32_t endBit, u_int32_t *bitToScan, 
                                struct jnl_trim_list *list) {
    
	int error;
	u_int32_t curAllocBlock;
	struct buf *blockRef = NULL;
	u_int32_t *buffer = NULL;
	u_int32_t wordIndexInBlock;
	u_int32_t blockSize = (u_int32_t)hfsmp->vcbVBMIOSize;
	u_int32_t wordsPerBlock = blockSize / kBytesPerWord; 
	u_int32_t offset = 0;
	u_int32_t size = 0;
    
	

	
	error = ReadBitmapBlock(hfsmp, startbit, &buffer, (uintptr_t*)&blockRef);
	if (error) {
		return error;
	}
	
	
	curAllocBlock = startbit;	
    
	
	wordIndexInBlock = (curAllocBlock / kBitsPerWord) % wordsPerBlock;
	
	
	while (wordIndexInBlock < wordsPerBlock) {
		u_int32_t currentWord = SWAP_BE32(buffer[wordIndexInBlock]);
		u_int32_t curBit;
		
		
		for (curBit = curAllocBlock % kBitsPerWord; curBit < kBitsPerWord; curBit++) {
			
			u_int32_t is_allocated = currentWord & (1 << (kBitsWithinWordMask - curBit));
			if (ALLOC_DEBUG) {
				u_int32_t res = hfs_isallocated_scan (hfsmp, curAllocBlock, buffer); 
				if ( ((res) && (!is_allocated)) || ((!res) && (is_allocated))) {
					panic("hfs_alloc_scan: curAllocBit %u, curBit (%d), word (0x%x), is_allocated (0x%x)  res(0x%x) \n",
						  curAllocBlock, curBit, currentWord, is_allocated, res);
				}
			}
			

			if (!is_allocated) {
				size++;
				if (offset == 0) {
					offset = curAllocBlock;
				}
			}
			else {
				

				if (size != 0) {
#if CONFIG_HFS_ALLOC_RBTREE
					extent_tree_free_space(&hfsmp->offset_tree, size, offset);	
#endif
                    hfs_track_unmap_blocks (hfsmp, offset, size, list);                    
                    size = 0;
                    offset = 0;
				}
			}
			curAllocBlock++;
			

			if (curAllocBlock >= endBit) {
				goto DoneScanning;
			}
		}
		wordIndexInBlock++;
	}
DoneScanning:
	
	
	if (size != 0) {
#if CONFIG_HFS_ALLOC_RBTREE
		extent_tree_free_space(&hfsmp->offset_tree, size, offset);
#endif
        hfs_track_unmap_blocks (hfsmp, offset, size, list);
	}
	

	*bitToScan = curAllocBlock;
	
	ReleaseScanBitmapBlock(blockRef);
    
	return 0;
}

int hfs_isallocated_scan(struct hfsmount *hfsmp, u_int32_t startingBlock, u_int32_t *bp_buf) {
	
	u_int32_t  *currentWord;   
	u_int32_t  bitMask;        
	u_int32_t  firstBit;       
	u_int32_t  numBits;        
	u_int32_t  bitsPerBlock;
	uintptr_t  blockRef;
	u_int32_t  wordsPerBlock;
	u_int32_t  numBlocks = 1;
	u_int32_t  *buffer = NULL;

	int  inuse = 0;
	int error;
	
	
	if (bp_buf) {
		
		buffer = bp_buf;
	}
	else {
		

		error = ReadBitmapBlock(hfsmp, startingBlock, &buffer, &blockRef);
		if (error)
			return (error);
	}
	
	

	u_int32_t wordIndexInBlock;
	
	bitsPerBlock  = hfsmp->vcbVBMIOSize * kBitsPerByte;
	wordsPerBlock = hfsmp->vcbVBMIOSize / kBytesPerWord;
	
	wordIndexInBlock = (startingBlock & (bitsPerBlock-1)) / kBitsPerWord;
	currentWord = buffer + wordIndexInBlock;
		
	

	firstBit = startingBlock % kBitsPerWord;
	bitMask = kAllBitsSetInWord >> firstBit;
	numBits = kBitsPerWord - firstBit;
	if (numBits > numBlocks) {
		numBits = numBlocks;
		bitMask &= ~(kAllBitsSetInWord >> (firstBit + numBits));
	}
	if ((*currentWord & SWAP_BE32 (bitMask)) != 0) {
		inuse = 1;
		goto Exit;
	}
	numBlocks -= numBits;
	++currentWord;
	
Exit:
	if(bp_buf == NULL) {
		if (buffer) {
			(void)ReleaseBitmapBlock(hfsmp, blockRef, false);
		}
	}
	return (inuse);
	
	
	
}

#if CONFIG_HFS_ALLOC_RBTREE

__private_extern__
u_int32_t InitTree(struct hfsmount *hfsmp) {
	extent_tree_init (&(hfsmp->offset_tree));
	return 0;
}

__private_extern__
u_int32_t GenerateTree(struct hfsmount *hfsmp, u_int32_t endBlock, int *flags, int initialscan) {
	
	REQUIRE_FILE_LOCK(hfsmp->hfs_allocation_vp, false);
	
	u_int32_t *cur_block_eof;
	int error = 0;
	
	int USE_FINE_GRAINED_LOCKING = 0;
		
	
	cur_block_eof = &hfsmp->offset_block_end;
	
	

	
	while (*cur_block_eof < endBlock) {

		

		if ((initialscan) && (endBlock != hfsmp->allocLimit)) {			
			
			
			if (*cur_block_eof >= hfsmp->allocLimit ) {
				break;
			}
			endBlock = hfsmp->allocLimit;
		}
		
		

		
		error = hfs_alloc_scan_block (hfsmp, *cur_block_eof, endBlock, cur_block_eof);
				
		
		if (USE_FINE_GRAINED_LOCKING){
			hfs_systemfile_unlock(hfsmp, *flags);
			*flags = hfs_systemfile_lock(hfsmp, SFL_BITMAP, HFS_EXCLUSIVE_LOCK);
		}
		
	}
	
	return error;
}

__private_extern__
void DestroyTrees(struct hfsmount *hfsmp) {
	
	if (ALLOC_DEBUG) {
		REQUIRE_FILE_LOCK(hfsmp->hfs_allocation_vp, false);
		printf("DestroyTrees: Validating red/black tree for vol %s\n", (char*) hfsmp->vcbVN);
		hfs_validate_rbtree (hfsmp, 0, hfsmp->offset_block_end );
	}
	
	

	
	if (hfsmp->extent_tree_flags & HFS_ALLOC_RB_ENABLED) {
		extent_tree_destroy(&hfsmp->offset_tree);
		
		
		hfsmp->extent_tree_flags &= ~HFS_ALLOC_RB_ENABLED;		
	}
	
	return;
}	

#endif

void ResetVCBFreeExtCache(struct hfsmount *hfsmp) 
{
	int bytes;
	void *freeExt;

	if (hfs_kdebug_allocation & HFSDBG_EXT_CACHE_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_RESET_EXTENT_CACHE | DBG_FUNC_START, 0, 0, 0, 0, 0);

	lck_spin_lock(&hfsmp->vcbFreeExtLock);
	
	
	hfsmp->vcbFreeExtCnt = 0;
	
	
	bytes = kMaxFreeExtents * sizeof(HFSPlusExtentDescriptor);
	freeExt = (void*)(hfsmp->vcbFreeExt);
	
	bzero (freeExt, bytes);
	
	lck_spin_unlock(&hfsmp->vcbFreeExtLock);

	if (hfs_kdebug_allocation & HFSDBG_EXT_CACHE_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_RESET_EXTENT_CACHE | DBG_FUNC_END, 0, 0, 0, 0, 0);

	return;
}

__private_extern__
u_int32_t UpdateAllocLimit (struct hfsmount *hfsmp, u_int32_t new_end_block) {
	
	

	hfsmp->allocLimit = new_end_block;

	

	ResetVCBFreeExtCache(hfsmp);

#if CONFIG_HFS_ALLOC_RBTREE
	
	if ((new_end_block < hfsmp->offset_block_end) &&
		(hfsmp->extent_tree_flags & HFS_ALLOC_RB_ACTIVE)) {	
		extent_node_t search_sentinel;
		extent_node_t *node = NULL;
		
		extent_node_t *remover = NULL;
		
		
		memset (&search_sentinel, 0, sizeof(extent_node_t));
		search_sentinel.offset = new_end_block;
				
		

		node = extent_tree_off_search_prev(&hfsmp->offset_tree, &search_sentinel);
		if (node) {
			
			if (node->offset == new_end_block) {
				

				extent_node_t *prev = NULL;
				prev = extent_tree_off_prev (&hfsmp->offset_tree, node);
				if (prev) {
					prev->offset_next = NULL;
				}
				remover = node;
			}
			else {
				
				if ((node->offset + node->length) > new_end_block) {
					

					remover = node->offset_next;
					node->length = new_end_block - node->offset;
					
					node->offset_next = NULL;
				}
				else {
					if (node->offset_next == NULL) {
						

						return 0;
					}
					

					remover = node->offset_next;
					if (remover->offset <= new_end_block) {
						panic ("UpdateAllocLimit: Invalid RBTree node next ptr!");
					}
					node->offset_next = NULL;
				}
			}
			
			

			while (remover) {
				extent_node_t *next = remover->offset_next;
				extent_tree_remove_node (&hfsmp->offset_tree, remover);
				free_node (remover);
				remover = next;
			}
			
			if (ALLOC_DEBUG) {
				printf ("UpdateAllocLimit: Validating rbtree after truncation\n");
				hfs_validate_rbtree (hfsmp, 0, new_end_block-1);
			}
			
			

			
			hfsmp->offset_block_end = new_end_block;
			
			return 0;
		}
		else {
			if (ALLOC_DEBUG) {
				panic ("UpdateAllocLimit: no prev!");
			}
			return ENOSPC;
		}
	}
	
	else if ((new_end_block > hfsmp->offset_block_end) &&
		(hfsmp->extent_tree_flags & HFS_ALLOC_RB_ACTIVE)) {	
		int flags = 0;
		int retval = 0;
		
		if (ALLOC_DEBUG) {
			printf ("UpdateAllocLimit: Validating rbtree prior to growth\n");
			hfs_validate_rbtree (hfsmp, 0, hfsmp->offset_block_end);
		}
		
		
		retval = GenerateTree (hfsmp, new_end_block, &flags, 0);
		
		

		if (retval == 0) {
			
			if (ALLOC_DEBUG) {
				printf ("UpdateAllocLimit: Validating rbtree after growth\n");
				hfs_validate_rbtree (hfsmp, 0, new_end_block);
			}
			
			hfsmp->offset_block_end = new_end_block;
		}
		
		return retval;
	}
		
	printf ("error : off_block_end: %d, alloclimit: %d, new_end_block: %d\n", 
			hfsmp->offset_block_end,hfsmp->allocLimit, new_end_block);
#endif

	return 0;

}

static void remove_free_extent_list(struct hfsmount *hfsmp, int index)
{
	if (index < 0 || (uint32_t)index >= hfsmp->vcbFreeExtCnt) {
		if (ALLOC_DEBUG)
			panic("hfs: remove_free_extent_list: %p: index (%d) out of range (0, %u)", hfsmp, index, hfsmp->vcbFreeExtCnt);
		else
			printf("hfs: remove_free_extent_list: %p: index (%d) out of range (0, %u)", hfsmp, index, hfsmp->vcbFreeExtCnt);
		return;
	}
	int shift_count = hfsmp->vcbFreeExtCnt - index - 1;
	if (shift_count > 0) {
		memmove(&hfsmp->vcbFreeExt[index], &hfsmp->vcbFreeExt[index+1], shift_count * sizeof(hfsmp->vcbFreeExt[0]));
	}
	hfsmp->vcbFreeExtCnt--;
}

static int add_free_extent_list(struct hfsmount *hfsmp, u_int32_t startBlock, u_int32_t blockCount)
{
	uint32_t i;
	
	
	if (ALLOC_DEBUG) {
		uint32_t endBlock = startBlock + blockCount;
		for (i = 0; i < hfsmp->vcbFreeExtCnt; ++i) {
			if (endBlock < hfsmp->vcbFreeExt[i].startBlock ||
				startBlock > (hfsmp->vcbFreeExt[i].startBlock + hfsmp->vcbFreeExt[i].blockCount)) {
					continue;
			}
			panic("hfs: add_free_extent_list: %p: extent(%u %u) overlaps existing extent (%u %u) at index %d",
				hfsmp, startBlock, blockCount, hfsmp->vcbFreeExt[i].startBlock, hfsmp->vcbFreeExt[i].blockCount, i);
		}
	}	 

	
	for (i = 0; i < hfsmp->vcbFreeExtCnt; ++i) {
		if (hfsmp->hfs_flags & HFS_HAS_SPARSE_DEVICE) {
			
			if (startBlock < hfsmp->vcbFreeExt[i].startBlock) {
				break;
			}
		} else {
			
			if (blockCount > hfsmp->vcbFreeExt[i].blockCount) {
				break;
			}
		}
	}
	
	
	if (i == kMaxFreeExtents) {
		

		return i;
	}
	
	

	if (hfsmp->vcbFreeExtCnt < kMaxFreeExtents)
		hfsmp->vcbFreeExtCnt++;
	
	

	int shift_count = hfsmp->vcbFreeExtCnt - i - 1;
	if (shift_count > 0) {
		memmove(&hfsmp->vcbFreeExt[i+1], &hfsmp->vcbFreeExt[i], shift_count * sizeof(hfsmp->vcbFreeExt[0]));
	}
	
	
	hfsmp->vcbFreeExt[i].startBlock = startBlock;
	hfsmp->vcbFreeExt[i].blockCount = blockCount;
	return i;
}

static void remove_free_extent_cache(struct hfsmount *hfsmp, u_int32_t startBlock, u_int32_t blockCount)
{
	u_int32_t i, insertedIndex;
	u_int32_t currentStart, currentEnd, endBlock;
	int extentsRemoved = 0;
	
#if CONFIG_HFS_ALLOC_RBTREE
	
	if (hfs_isrbtree_active(hfsmp) == true) {
		return;
	}
#endif
	
	if (hfs_kdebug_allocation & HFSDBG_EXT_CACHE_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_REMOVE_EXTENT_CACHE | DBG_FUNC_START, startBlock, blockCount, 0, 0, 0);
	
	endBlock = startBlock + blockCount;
	
	lck_spin_lock(&hfsmp->vcbFreeExtLock);
	
	

	for (i = 0; i < hfsmp->vcbFreeExtCnt; ++i) {
		currentStart = hfsmp->vcbFreeExt[i].startBlock;
		currentEnd = currentStart + hfsmp->vcbFreeExt[i].blockCount;
		
		

		if (currentEnd <= startBlock || currentStart >= endBlock) {
			continue;
		}
		
		

		if (startBlock <= currentStart && endBlock >= currentEnd) {
			remove_free_extent_list(hfsmp, i);
			
			

			--i;
			++extentsRemoved;
			continue;
		}
		
		

		if (startBlock > currentStart && endBlock < currentEnd) {
			remove_free_extent_list(hfsmp, i);
			add_free_extent_list(hfsmp, currentStart, startBlock - currentStart);
			add_free_extent_list(hfsmp, endBlock, currentEnd - endBlock);
			break;
		}
		
		

		remove_free_extent_list(hfsmp, i);
		if (startBlock > currentStart) {
			
			insertedIndex = add_free_extent_list(hfsmp, currentStart, startBlock - currentStart);
		} else {
			
			insertedIndex = add_free_extent_list(hfsmp, endBlock, currentEnd - endBlock);
		}
		if (insertedIndex > i) {
			--i;	
		}
	}
	
	lck_spin_unlock(&hfsmp->vcbFreeExtLock);
	
	sanity_check_free_ext(hfsmp, 0);
	
	if (hfs_kdebug_allocation & HFSDBG_EXT_CACHE_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_REMOVE_EXTENT_CACHE | DBG_FUNC_END, 0, 0, 0, extentsRemoved, 0);
	
	return;
}

static Boolean add_free_extent_cache(struct hfsmount *hfsmp, u_int32_t startBlock, u_int32_t blockCount)
{
	Boolean retval = false;
	uint32_t endBlock;
	uint32_t currentEnd;
	uint32_t i; 
	
	if (hfs_kdebug_allocation & HFSDBG_EXT_CACHE_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ADD_EXTENT_CACHE | DBG_FUNC_START, startBlock, blockCount, 0, 0, 0);
	
	

#if CONFIG_HFS_ALLOC_RBTREE
	if (hfs_isrbtree_active(hfsmp) == true) {
		goto out_not_locked;
	}
#endif
	
	
	if (startBlock >= hfsmp->allocLimit) {
		goto out_not_locked;
	}
	
	
	if ((startBlock + blockCount) > hfsmp->allocLimit) {
		blockCount = hfsmp->allocLimit - startBlock;
	}
	
	lck_spin_lock(&hfsmp->vcbFreeExtLock);
	
	

	endBlock = startBlock + blockCount;
	for (i=0; i < hfsmp->vcbFreeExtCnt; ++i) {
		currentEnd = hfsmp->vcbFreeExt[i].startBlock + hfsmp->vcbFreeExt[i].blockCount;
		if (hfsmp->vcbFreeExt[i].startBlock > endBlock || currentEnd < startBlock) {
			
			continue;
		} else {
			
			if (hfsmp->vcbFreeExt[i].startBlock < startBlock)
				startBlock = hfsmp->vcbFreeExt[i].startBlock;
			if (currentEnd > endBlock)
				endBlock = currentEnd;
			
			remove_free_extent_list(hfsmp, i);
			

			--i;
		}
	}
	add_free_extent_list(hfsmp, startBlock, endBlock - startBlock);
	
	lck_spin_unlock(&hfsmp->vcbFreeExtLock);
	
out_not_locked:
	sanity_check_free_ext(hfsmp, 0);
	
	if (hfs_kdebug_allocation & HFSDBG_EXT_CACHE_ENABLED)
		KERNEL_DEBUG_CONSTANT(HFSDBG_ADD_EXTENT_CACHE | DBG_FUNC_END, 0, 0, 0, retval, 0);
	
	return retval;
}

static void sanity_check_free_ext(struct hfsmount *hfsmp, int check_allocated)
{
	u_int32_t i, j;

	
	if ((ALLOC_DEBUG == 0) || (hfs_isrbtree_active(hfsmp) == true)) {
		return;
	}

	lck_spin_lock(&hfsmp->vcbFreeExtLock);
	
	if (hfsmp->vcbFreeExtCnt > kMaxFreeExtents)
		panic("hfs: %p: free extent count (%u) is too large", hfsmp, hfsmp->vcbFreeExtCnt);
	
	

	for(i=0; i < hfsmp->vcbFreeExtCnt; i++) {
		u_int32_t start, nblocks;

		start   = hfsmp->vcbFreeExt[i].startBlock;
		nblocks = hfsmp->vcbFreeExt[i].blockCount;

		

		

		if (check_allocated) {
			lck_spin_unlock(&hfsmp->vcbFreeExtLock);
			if (hfs_isallocated(hfsmp, start, nblocks)) {
				panic("hfs: %p: slot %d:(%u,%u) in the free extent array is allocated\n",
					  hfsmp, i, start, nblocks);
			}
			lck_spin_lock(&hfsmp->vcbFreeExtLock);
		}

		
		if ((start > hfsmp->allocLimit) || ((start + nblocks) > hfsmp->allocLimit)) {
			panic ("hfs: %p: slot %d:(%u,%u) in the free extent array is beyond allocLimit=%u\n",
					hfsmp, i, start, nblocks, hfsmp->allocLimit);
		}

		
		for(j=i+1; j < hfsmp->vcbFreeExtCnt; j++) {
			if (start == hfsmp->vcbFreeExt[j].startBlock) {
				panic("hfs: %p: slot %d:(%u,%u) and %d:(%u,%u) are duplicate\n", 
				      hfsmp, i, start, nblocks, j, hfsmp->vcbFreeExt[j].startBlock, 
				      hfsmp->vcbFreeExt[j].blockCount);
			}
		}

		
		if ((i+1) != hfsmp->vcbFreeExtCnt) {
			if (hfsmp->hfs_flags & HFS_HAS_SPARSE_DEVICE) {
				
				if (hfsmp->vcbFreeExt[i].startBlock > hfsmp->vcbFreeExt[i+1].startBlock) {
					panic ("hfs: %p: SPARSE %d:(%u,%u) and %d:(%u,%u) are out of order\n", 
						hfsmp, i, start, nblocks, i+1, hfsmp->vcbFreeExt[i+1].startBlock, 
						hfsmp->vcbFreeExt[i+1].blockCount);
				}
			} else {
				
				if (hfsmp->vcbFreeExt[i].blockCount < hfsmp->vcbFreeExt[i+1].blockCount) {
					panic ("hfs: %p: %d:(%u,%u) and %d:(%u,%u) are out of order\n", 
						hfsmp, i, start, nblocks, i+1, hfsmp->vcbFreeExt[i+1].startBlock, 
						hfsmp->vcbFreeExt[i+1].blockCount);
				}
			}
		}
	}
	lck_spin_unlock(&hfsmp->vcbFreeExtLock);
}
