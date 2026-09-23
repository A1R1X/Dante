

#ifndef _OS_OSDATA_H
#define _OS_OSDATA_H

#include <libkern/c++/OSObject.h>

class OSString; 

 
 

class OSData : public OSObject
{
    OSDeclareDefaultStructors(OSData)

protected:
    void         * data;
    unsigned int   length;
    unsigned int   capacity;
    unsigned int   capacityIncrement;

    struct ExpansionData;
    
   
    ExpansionData * reserved;

public:

   

    static OSData * withCapacity(unsigned int capacity);

   

    static OSData * withBytes(
        const void   * bytes,
        unsigned int   numBytes);

   

    static OSData * withBytesNoCopy(
        void         * bytes,
        unsigned int   numBytes);

   

    static OSData * withData(const OSData * inData);

   

    static OSData * withData(
        const OSData * inData,
        unsigned int   start,
        unsigned int   numBytes);

   

    virtual bool initWithCapacity(unsigned int capacity);

   

    virtual bool initWithBytes(
        const void   * bytes,
        unsigned int   numBytes);

   

    virtual bool initWithBytesNoCopy(
        void         * bytes,
        unsigned int   numBytes);

   

    virtual bool initWithData(const OSData * inData);

   

    virtual bool initWithData(
        const OSData * inData,
        unsigned int   start,
        unsigned int   numBytes);

   

    virtual void free();

   

    virtual unsigned int getLength() const;

   

    virtual unsigned int getCapacity() const;

   

    virtual unsigned int getCapacityIncrement() const;

   

    virtual unsigned int setCapacityIncrement(unsigned increment);

   

    virtual unsigned int ensureCapacity(unsigned int newCapacity);

   

    virtual bool appendBytes(
        const void   * bytes,
        unsigned int   numBytes);

   

    virtual bool appendBytes(const OSData * aDataObj);

   

    virtual const void * getBytesNoCopy() const;

   

    virtual const void * getBytesNoCopy(
        unsigned int start,
        unsigned int numBytes) const;

   

    virtual bool isEqualTo(const OSData * aDataObj) const;

   

    virtual bool isEqualTo(
        const void   * bytes,
        unsigned int   numBytes) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    virtual bool isEqualTo(const OSString * aString) const;

   

    virtual bool serialize(OSSerialize * serializer) const;

   

    virtual bool appendByte(
        unsigned char byte,
        unsigned int  numBytes);

    void setSerializable(bool serializable);

#ifdef XNU_KERNEL_PRIVATE

public:
#else
private:
#endif
    
    typedef void (*DeallocFunction)(void * ptr, unsigned int length);
    virtual void setDeallocFunction(DeallocFunction func);
    OSMetaClassDeclareReservedUsed(OSData, 0);

private:
    OSMetaClassDeclareReservedUnused(OSData, 1);
    OSMetaClassDeclareReservedUnused(OSData, 2);
    OSMetaClassDeclareReservedUnused(OSData, 3);
    OSMetaClassDeclareReservedUnused(OSData, 4);
    OSMetaClassDeclareReservedUnused(OSData, 5);
    OSMetaClassDeclareReservedUnused(OSData, 6);
    OSMetaClassDeclareReservedUnused(OSData, 7);
};

#endif 
