

#ifndef _OS_OSNUMBER_H
#define _OS_OSNUMBER_H

#include <libkern/c++/OSObject.h>

 
 

class OSNumber : public OSObject
{
    OSDeclareDefaultStructors(OSNumber)

protected:
    unsigned long long value;
    unsigned int size;

    struct ExpansionData { };
    
    
    ExpansionData * reserved;

public:

   

    static OSNumber * withNumber(
        unsigned long long value,
        unsigned int       numberOfBits);

   

    static OSNumber * withNumber(
        const char   * valueString,
        unsigned int   numberOfBits);

   

    virtual bool init(
        unsigned long long value,
        unsigned int       numberOfBits);

   

    virtual bool init(
        const char   * valueString,
        unsigned int   numberOfBits);

   

    virtual void free();

   

    virtual unsigned int numberOfBits() const;

   

    virtual unsigned int numberOfBytes() const;

   

    virtual unsigned char unsigned8BitValue() const;

   

    virtual unsigned short unsigned16BitValue() const;

   

    virtual unsigned int unsigned32BitValue() const;

   

    virtual unsigned long long unsigned64BitValue() const;

   

    virtual void addValue(signed long long value);

   

    virtual void setValue(unsigned long long value);

   

    virtual bool isEqualTo(const OSNumber * aNumber) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    virtual bool serialize(OSSerialize * serializer) const;

    OSMetaClassDeclareReservedUnused(OSNumber, 0);
    OSMetaClassDeclareReservedUnused(OSNumber, 1);
    OSMetaClassDeclareReservedUnused(OSNumber, 2);
    OSMetaClassDeclareReservedUnused(OSNumber, 3);
    OSMetaClassDeclareReservedUnused(OSNumber, 4);
    OSMetaClassDeclareReservedUnused(OSNumber, 5);
    OSMetaClassDeclareReservedUnused(OSNumber, 6);
    OSMetaClassDeclareReservedUnused(OSNumber, 7);
};

#endif 
