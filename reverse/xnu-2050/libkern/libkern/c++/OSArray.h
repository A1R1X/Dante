

#ifndef _OS_OSARRAY_H
#define _OS_OSARRAY_H

#include <libkern/c++/OSCollection.h>

class OSSerialize;

 
 

class OSArray : public OSCollection
{
    friend class OSSet;

    OSDeclareDefaultStructors(OSArray)

protected:
    const OSMetaClassBase ** array;
    unsigned int             count;
    unsigned int             capacity;
    unsigned int             capacityIncrement;

    struct ExpansionData { };
    
   
    ExpansionData          * reserved;

   
    virtual unsigned int iteratorSize() const;
    virtual bool initIterator(void * iterator) const;
    virtual bool getNextObjectForIterator(void * iterator, OSObject ** ret) const;

public:

   

    static OSArray * withCapacity(unsigned int capacity);

   

    static OSArray * withObjects(
        const OSObject * objects[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    static OSArray * withArray(
        const OSArray * array,
        unsigned int    capacity = 0);

   

    virtual bool initWithCapacity(unsigned int capacity);

   

    virtual bool initWithObjects(
        const OSObject * objects[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    virtual bool initWithArray(
        const OSArray * anArray,
        unsigned int    capacity = 0);

   

    virtual void free();

   

    virtual unsigned int getCount() const;

   

    virtual unsigned int getCapacity() const;
    
    
   

    virtual unsigned int getCapacityIncrement() const;

   

    virtual unsigned int setCapacityIncrement(unsigned increment);

   

    virtual unsigned int ensureCapacity(unsigned int newCapacity);

   

    virtual void flushCollection();

   

    virtual bool setObject(const OSMetaClassBase * anObject);

   

    virtual bool setObject(
        unsigned int            index,
        const OSMetaClassBase * anObject);

   

    virtual bool merge(const OSArray * otherArray);

   

    virtual void replaceObject(
        unsigned int            index,
        const OSMetaClassBase * anObject);

   

    virtual void removeObject(unsigned int index);

   

    virtual bool isEqualTo(const OSArray * anArray) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    virtual OSObject * getObject(unsigned int index) const;

   

    virtual OSObject * getLastObject() const;

   

    virtual unsigned int getNextIndexOfObject(
        const OSMetaClassBase * anObject,
        unsigned int            index) const;

   

    virtual bool serialize(OSSerialize * serializer) const;

   

    virtual unsigned setOptions(
        unsigned   options,
        unsigned   mask,
        void     * context = 0);

   

    OSCollection * copyCollection(OSDictionary * cycleDict = 0);

    OSMetaClassDeclareReservedUnused(OSArray, 0);
    OSMetaClassDeclareReservedUnused(OSArray, 1);
    OSMetaClassDeclareReservedUnused(OSArray, 2);
    OSMetaClassDeclareReservedUnused(OSArray, 3);
    OSMetaClassDeclareReservedUnused(OSArray, 4);
    OSMetaClassDeclareReservedUnused(OSArray, 5);
    OSMetaClassDeclareReservedUnused(OSArray, 6);
    OSMetaClassDeclareReservedUnused(OSArray, 7);
};

#endif 
