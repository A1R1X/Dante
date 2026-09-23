

#ifndef _OS_OSSET_H
#define _OS_OSSET_H

#include <libkern/c++/OSCollection.h>

class OSArray;

 
 

class OSSet : public OSCollection
{
    OSDeclareDefaultStructors(OSSet)

private:
    OSArray * members;

protected:
    

    virtual unsigned int iteratorSize() const;
    virtual bool initIterator(void * iterator) const;
    virtual bool getNextObjectForIterator(void * iterator, OSObject ** ret) const;

    struct ExpansionData { };
    
    
    ExpansionData * reserved;

public:

   

    static OSSet * withCapacity(unsigned int capacity);

   

    static OSSet * withObjects(
        const OSObject * objects[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    static OSSet * withArray(
        const OSArray * array,
        unsigned int    capacity = 0);

   

    static OSSet * withSet(const OSSet * set,
                          unsigned int capacity = 0);

   

    virtual bool initWithCapacity(unsigned int capacity);

   

    virtual bool initWithObjects(
        const OSObject * objects[],
        unsigned int     count,
        unsigned int     capacity = 0);

   

    virtual bool initWithArray(
        const OSArray * array,
        unsigned int capacity = 0);

   

    virtual bool initWithSet(const OSSet *set,
                             unsigned int capacity = 0);

   

    virtual void free();

   

    virtual unsigned int getCount() const;

   

    virtual unsigned int getCapacity() const;

   

    virtual unsigned int getCapacityIncrement() const;

   

    virtual unsigned int setCapacityIncrement(unsigned increment);

   

    virtual unsigned int ensureCapacity(unsigned int newCapacity);

   

    virtual void flushCollection();

   

    virtual bool setObject(const OSMetaClassBase * anObject);

   

    virtual bool merge(const OSArray * array);

   

    virtual bool merge(const OSSet * set);

   

    virtual void removeObject(const OSMetaClassBase * anObject);

   

    virtual bool containsObject(const OSMetaClassBase * anObject) const;

   

    virtual bool member(const OSMetaClassBase * anObject) const;

   

    virtual OSObject * getAnyObject() const;

   

    virtual bool isEqualTo(const OSSet * aSet) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    virtual bool serialize(OSSerialize * serializer) const;

   

    virtual unsigned setOptions(unsigned options, unsigned mask, void * context = 0);

   

    OSCollection *copyCollection(OSDictionary *cycleDict = 0);

    OSMetaClassDeclareReservedUnused(OSSet, 0);
    OSMetaClassDeclareReservedUnused(OSSet, 1);
    OSMetaClassDeclareReservedUnused(OSSet, 2);
    OSMetaClassDeclareReservedUnused(OSSet, 3);
    OSMetaClassDeclareReservedUnused(OSSet, 4);
    OSMetaClassDeclareReservedUnused(OSSet, 5);
    OSMetaClassDeclareReservedUnused(OSSet, 6);
    OSMetaClassDeclareReservedUnused(OSSet, 7);
};

#endif 
