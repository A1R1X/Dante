

#ifndef _OS_OSSTRING_H
#define _OS_OSSTRING_H

#include <libkern/c++/OSObject.h>

class OSData;

 
 
 

 enum { kOSStringNoCopy = 0x00000001 };

class OSString : public OSObject
{
    OSDeclareDefaultStructors(OSString)

protected:
    unsigned int   flags;
    unsigned int   length;
    char         * string;

public:

   

    static OSString * withString(const OSString * aString);

   

    static OSString * withCString(const char * cString);

   

    static OSString * withCStringNoCopy(const char * cString);

   

    virtual bool initWithString(const OSString * aString);

   

    virtual bool initWithCString(const char * cString);

   

    virtual bool initWithCStringNoCopy(const char * cString);

   

    virtual void free();

   

    virtual unsigned int getLength() const;

   

    virtual char getChar(unsigned int index) const;

   

    virtual bool setChar(char aChar, unsigned int index);

   

    virtual const char * getCStringNoCopy() const;

   

    virtual bool isEqualTo(const OSString * aString) const;

   

    virtual bool isEqualTo(const char * cString) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    virtual bool isEqualTo(const OSData * aDataObject) const;

   

    virtual bool serialize(OSSerialize * serializer) const;

    OSMetaClassDeclareReservedUnused(OSString,  0);
    OSMetaClassDeclareReservedUnused(OSString,  1);
    OSMetaClassDeclareReservedUnused(OSString,  2);
    OSMetaClassDeclareReservedUnused(OSString,  3);
    OSMetaClassDeclareReservedUnused(OSString,  4);
    OSMetaClassDeclareReservedUnused(OSString,  5);
    OSMetaClassDeclareReservedUnused(OSString,  6);
    OSMetaClassDeclareReservedUnused(OSString,  7);
    OSMetaClassDeclareReservedUnused(OSString,  8);
    OSMetaClassDeclareReservedUnused(OSString,  9);
    OSMetaClassDeclareReservedUnused(OSString, 10);
    OSMetaClassDeclareReservedUnused(OSString, 11);
    OSMetaClassDeclareReservedUnused(OSString, 12);
    OSMetaClassDeclareReservedUnused(OSString, 13);
    OSMetaClassDeclareReservedUnused(OSString, 14);
    OSMetaClassDeclareReservedUnused(OSString, 15);
};

#endif 
