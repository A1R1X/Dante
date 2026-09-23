

#ifndef _IOKIT_IODICTIONARY_H
#define _IOKIT_IODICTIONARY_H

#include <libkern/c++/OSCollection.h>

class OSArray;
class OSSymbol;
class OSString;

 
 

class OSDictionary : public OSCollection
{
    OSDeclareDefaultStructors(OSDictionary)

protected:
    struct dictEntry {
        const OSSymbol        * key;
        const OSMetaClassBase * value;
    };
    dictEntry    * dictionary;
    unsigned int   count;
    unsigned int   capacity;
    unsigned int   capacityIncrement;

    struct ExpansionData { };

   
    ExpansionData * reserved;

    
    virtual unsigned int iteratorSize() const;
    virtual bool initIterator(void * iterator) const;
    virtual bool getNextObjectForIterator(void * iterator, OSObject ** ret) const;

public:

   

    static OSDictionary * withCapacity(unsigned int capacity);

   

    static OSDictionary * withObjects(
        const OSObject * objects[],
        const OSSymbol * keys[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    static OSDictionary * withObjects(
        const OSObject * objects[],
        const OSString * keys[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    static OSDictionary * withDictionary(
        const OSDictionary * dict,
        unsigned int         capacity = 0);

   

    virtual bool initWithCapacity(unsigned int capacity);

   

    virtual bool initWithObjects(
        const OSObject * objects[],
        const OSSymbol * keys[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    virtual bool initWithObjects(
        const OSObject * objects[],
        const OSString * keys[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    virtual bool initWithDictionary(
        const OSDictionary * dict,
        unsigned int         capacity = 0);

   

    virtual void free();

   

    virtual unsigned int getCount() const;

   

    virtual unsigned int getCapacity() const;

   

    virtual unsigned int getCapacityIncrement() const;

   

    virtual unsigned int setCapacityIncrement(unsigned increment);

   

    virtual unsigned int ensureCapacity(unsigned int newCapacity);

   

    virtual void flushCollection();

   

    virtual bool setObject(
        const OSSymbol        * aKey,
        const OSMetaClassBase * anObject);

   

    virtual bool setObject(
        const OSString        * aKey,
        const OSMetaClassBase * anObject);

   

    virtual bool setObject(
        const char            * aKey,
        const OSMetaClassBase * anObject);
    

   

    virtual void removeObject(const OSSymbol * aKey);

   

    virtual void removeObject(const OSString * aKey);

   

    virtual void removeObject(const char * aKey);

   

    virtual bool merge(const OSDictionary * aDictionary);

   

    virtual OSObject * getObject(const OSSymbol * aKey) const;

   

    virtual OSObject * getObject(const OSString * aKey) const;

   

    virtual OSObject * getObject(const char * aKey) const;

   

    virtual bool isEqualTo(
        const OSDictionary * aDictionary,
        const OSCollection * keys) const;

   

    virtual bool isEqualTo(const OSDictionary * aDictionary) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    virtual bool serialize(OSSerialize * serializer) const;

   

    virtual unsigned setOptions(
        unsigned   options,
        unsigned   mask,
        void     * context = 0);

   

    OSCollection * copyCollection(OSDictionary * cycleDict = 0);

    OSMetaClassDeclareReservedUnused(OSDictionary, 0);
    OSMetaClassDeclareReservedUnused(OSDictionary, 1);
    OSMetaClassDeclareReservedUnused(OSDictionary, 2);
    OSMetaClassDeclareReservedUnused(OSDictionary, 3);
    OSMetaClassDeclareReservedUnused(OSDictionary, 4);
    OSMetaClassDeclareReservedUnused(OSDictionary, 5);
    OSMetaClassDeclareReservedUnused(OSDictionary, 6);
    OSMetaClassDeclareReservedUnused(OSDictionary, 7);
};

#endif 
