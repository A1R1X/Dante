

#ifndef _IODMACOMMAND_H
#define _IODMACOMMAND_H

#include <IOKit/IOCommand.h>
#include <IOKit/IOMemoryDescriptor.h>
class IOMapper;

class IODMACommand : public IOCommand
{
    OSDeclareDefaultStructors(IODMACommand);

friend class IODMAEventSource;

public:

    struct Segment32 {
	UInt32 fIOVMAddr, fLength;
    };

    struct Segment64 {
	UInt64 fIOVMAddr, fLength;
    };

    enum MappingOptions {
	kMapped       = 0x00000000,
	kBypassed     = 0x00000001,
	kNonCoherent  = 0x00000002,
	kTypeMask     = 0x0000000f,

	kNoCacheStore = 0x00000010,	
	kOnChip       = 0x00000020,	
	kIterateOnly  = 0x00000040	
    };

    enum SynchronizeOptions {
	kForceDoubleBuffer = 0x01000000
    };

    typedef bool (*SegmentFunction)(IODMACommand *target,
	    			    Segment64 segment,
				    void     *segments,
				    UInt32    segmentIndex);

    

    static bool OutputHost32(IODMACommand *target,
	    Segment64 seg, void *segs, UInt32 ind);

#define kIODMACommandOutputHost32   (IODMACommand::OutputHost32)

    static bool OutputBig32(IODMACommand *target,
	    Segment64 seg, void *segs, UInt32 ind);

#define kIODMACommandOutputBig32    (IODMACommand::OutputBig32)

    static bool OutputLittle32(IODMACommand *target,
	    Segment64 seg, void *segs, UInt32 ind);

#define kIODMACommandOutputLittle32 (IODMACommand::OutputLittle32)

    static bool OutputHost64(IODMACommand *target,
	    Segment64 seg, void *segs, UInt32 ind);

#define kIODMACommandOutputHost64   (IODMACommand::OutputHost64)

    static bool OutputBig64(IODMACommand *target,
	    Segment64 seg, void *segs, UInt32 ind);

#define kIODMACommandOutputBig64    (IODMACommand::OutputBig64)

    static bool OutputLittle64(IODMACommand *target,
	    Segment64 seg, void *segs, UInt32 ind);

#define kIODMACommandOutputLittle64 (IODMACommand::OutputLittle64)

    static IODMACommand *
	withSpecification(SegmentFunction  outSegFunc,
			  UInt8            numAddressBits,
			  UInt64           maxSegmentSize,
			  MappingOptions   mappingOptions = kMapped,
			  UInt64           maxTransferSize = 0,
			  UInt32           alignment = 1,
			  IOMapper        *mapper = 0,
			  void            *refCon = 0);

    
    
    
    
    
    static inline IOReturn weakWithSpecification
	    (IODMACommand   **newCommand,
	     SegmentFunction outSegFunc,
	     UInt8           numAddressBits,
	     UInt64          maxSegmentSize,
	     MappingOptions  mapType = kMapped,
	     UInt64          maxTransferSize = 0,
	     UInt32          alignment = 1,
	     IOMapper       *mapper = 0,
	     void           *refCon = 0) __attribute__((always_inline));

    virtual IODMACommand *cloneCommand(void *refCon = 0);

    virtual bool initWithSpecification( SegmentFunction  outSegFunc,
					UInt8     numAddressBits,
					UInt64    maxSegmentSize,
					MappingOptions mappingOptions = kMapped,
					UInt64    maxTransferSize = 0,
					UInt32    alignment = 1,
					IOMapper *mapper = 0,
					void     *refCon = 0);

    virtual IOReturn setMemoryDescriptor(const IOMemoryDescriptor *mem,
				         bool autoPrepare = true);

    virtual IOReturn clearMemoryDescriptor(bool autoComplete = true);

    virtual const IOMemoryDescriptor *getMemoryDescriptor() const;

    virtual IOReturn prepare(UInt64 offset = 0, UInt64 length = 0, bool flushCache = true, bool synchronize = true);

    virtual IOReturn complete(bool invalidateCache = true, bool synchronize = true);

    virtual IOReturn synchronize(IOOptionBits options);

    virtual IOReturn genIOVMSegments(UInt64 *offset,
				     void   *segments,
				     UInt32 *numSegments);

private:
    virtual UInt64 transfer( IOOptionBits transferOp, UInt64 offset, void * buffer, UInt64 length );

public:

    UInt64 writeBytes(UInt64 offset, const void *bytes, UInt64 length);

    UInt64 readBytes(UInt64 offset, void *bytes, UInt64 length);

    inline IOReturn gen32IOVMSegments(UInt64   *offset,
				      Segment32 *segments,
				      UInt32     *numSegments)
    { return genIOVMSegments(offset, segments, numSegments); };

    inline IOReturn gen64IOVMSegments(UInt64    *offset,
				      Segment64 *segments,
				      UInt32    *numSegments)
    { return genIOVMSegments(offset, segments, numSegments); };

	IOReturn
	genIOVMSegments(SegmentFunction segmentFunction,
							UInt64 *offsetP,
							void   *segmentsP,
							UInt32 *numSegmentsP);
	
    virtual void free();

private:
    typedef IOReturn (*InternalSegmentFunction)(
				    void         *reference,
				    IODMACommand *target,
				    Segment64     segment,
				    void         *segments,
				    UInt32        segmentIndex);

    IOReturn genIOVMSegments(uint32_t op,
				  InternalSegmentFunction outSegFunc,
				  void   *reference,
				  UInt64 *offsetP,
				  void   *segmentsP,
				  UInt32 *numSegmentsP);

    static IOReturn clientOutputSegment(
	    void *reference, IODMACommand *target,
	    Segment64 segment, void *vSegList, UInt32 outSegIndex);
	
    static IOReturn segmentOp(
			void         *reference,
			IODMACommand *target,
			Segment64     segment,
			void         *segments,
			UInt32        segmentIndex);
    IOReturn walkAll(UInt8 op);

public:

    virtual IOReturn prepareWithSpecification(SegmentFunction	outSegFunc,
					      UInt8		numAddressBits,
					      UInt64		maxSegmentSize,
					      MappingOptions	mappingOptions = kMapped,
					      UInt64		maxTransferSize = 0,
					      UInt32		alignment = 1,
					      IOMapper		*mapper = 0,
					      UInt64		offset = 0,
					      UInt64		length = 0,
					      bool		flushCache = true,
					      bool		synchronize = true);

    static IOReturn transferSegment(
			void         *reference,
			IODMACommand *target,
			Segment64     segment,
			void         *segments,
			UInt32        segmentIndex);

    virtual IOReturn getPreparedOffsetAndLength(UInt64 * offset, UInt64 * length);

	UInt8	 getNumAddressBits(void);
	UInt32	 getAlignment(void);
	
private:
    OSMetaClassDeclareReservedUsed(IODMACommand,  0);
    OSMetaClassDeclareReservedUsed(IODMACommand,  1);
    OSMetaClassDeclareReservedUsed(IODMACommand,  2);
    OSMetaClassDeclareReservedUnused(IODMACommand,  3);
    OSMetaClassDeclareReservedUnused(IODMACommand,  4);
    OSMetaClassDeclareReservedUnused(IODMACommand,  5);
    OSMetaClassDeclareReservedUnused(IODMACommand,  6);
    OSMetaClassDeclareReservedUnused(IODMACommand,  7);
    OSMetaClassDeclareReservedUnused(IODMACommand,  8);
    OSMetaClassDeclareReservedUnused(IODMACommand,  9);
    OSMetaClassDeclareReservedUnused(IODMACommand, 10);
    OSMetaClassDeclareReservedUnused(IODMACommand, 11);
    OSMetaClassDeclareReservedUnused(IODMACommand, 12);
    OSMetaClassDeclareReservedUnused(IODMACommand, 13);
    OSMetaClassDeclareReservedUnused(IODMACommand, 14);
    OSMetaClassDeclareReservedUnused(IODMACommand, 15);

public:

    void *fRefCon;

protected:

    UInt64  fMaxSegmentSize;

    UInt64  fMaxTransferSize;

    UInt64  fBypassMask;

    IOMapper *fMapper;

    const IOMemoryDescriptor *fMemory;

    SegmentFunction fOutSeg;

    UInt32  fAlignMask;

    UInt32 fNumAddressBits;

    UInt32  fNumSegments;

    MappingOptions  fMappingOptions;

    UInt32 fActive;

    struct IODMACommandInternal * reserved;
};

IOReturn IODMACommand::
weakWithSpecification(IODMACommand **newCommand,
		      SegmentFunction  outSegFunc,
		      UInt8     numAddressBits,
		      UInt64    maxSegmentSize,
		      MappingOptions mapType,
		      UInt64    maxTransferSize,
		      UInt32    alignment,
		      IOMapper *mapper,
		      void     *refCon) 
{
    if (!newCommand)
	return kIOReturnBadArgument;

    IODMACommand *self = (IODMACommand *)
	OSMetaClass::allocClassWithName("IODMACommand");
    if (!self)
	return kIOReturnUnsupported;

    IOReturn ret;
    bool inited = self->
	initWithSpecification(outSegFunc,
			      numAddressBits, maxSegmentSize, mapType,
			      maxTransferSize, alignment, mapper, refCon);
    if (inited)
	ret =  kIOReturnSuccess;
    else {
	self->release();
	self = 0;
	ret = kIOReturnError;
    }

    *newCommand = self;
    return ret;
};
#endif 

