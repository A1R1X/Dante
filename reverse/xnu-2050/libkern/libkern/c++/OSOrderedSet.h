

#ifndef _OS_OSORDEREDSET_H
#define _OS_OSORDEREDSET_H

#include <libkern/c++/OSCollection.h>
#include <libkern/OSTypes.h>

class OSOffset;

 
 

class OSOrderedSet : public OSCollection
{
    OSDeclareDefaultStructors(OSOrderedSet)

public:
   

    typedef SInt32 (*OSOrderFunction)(const OSMetaClassBase * obj1,
                                      const OSMetaClassBase * obj2,
                                      void * context);

protected:
    struct _Element * array;
    OSOrderFunction   ordering;
    void            * orderingRef;
    unsigned int      count;
    unsigned int      capacity;
    unsigned int      capacityIncrement;

    struct ExpansionData { };
    
   
    ExpansionData *reserved;

protected:
   
    virtual unsigned int iteratorSize() const;
    virtual bool initIterator(void *iterator) const;
    virtual bool getNextObjectForIterator(void *iterator, OSObject **ret) const;

public:

   

    static OSOrderedSet * withCapacity(
        unsigned int      capacity,
        OSOrderFunction   orderFunc = 0,
        void            * orderingContext = 0);

   

    virtual bool initWithCapacity(
        unsigned int      capacity,
        OSOrderFunction   orderFunc = 0,
        void            * orderingContext = 0);

   

    virtual void free();

   

    virtual unsigned int getCount() const;

   

    virtual unsigned int getCapacity() const;

   

    virtual unsigned int getCapacityIncrement() const;

   

    virtual unsigned int setCapacityIncrement(unsigned increment);

   

    virtual unsigned int ensureCapacity(unsigned int newCapacity);

   

    virtual void flushCollection();

   

    virtual bool setObject(const OSMetaClassBase * anObject);

   

    virtual bool setFirstObject(const OSMetaClassBase * anObject);
    
    
   

    virtual bool setLastObject(const OSMetaClassBase * anObject);

   

    virtual void removeObject(const OSMetaClassBase * anObject);

   

    virtual bool containsObject(const OSMetaClassBase * anObject) const;

   

    virtual bool member(const OSMetaClassBase * anObject) const;

   

    virtual OSObject * getFirstObject() const;

   

    virtual OSObject * getLastObject() const;

   

    virtual SInt32 orderObject(const OSMetaClassBase * anObject);

   

    virtual bool setObject(
        unsigned int            index,
        const OSMetaClassBase * anObject);

   

    virtual OSObject * getObject(unsigned int index) const;

   

    virtual void * getOrderingRef();

   

    virtual bool isEqualTo(const OSOrderedSet * anOrderedSet) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    virtual unsigned setOptions(
        unsigned   options,
        unsigned   mask,
        void     * context = 0);

   

    OSCollection *copyCollection(OSDictionary * cycleDict = 0);

    OSMetaClassDeclareReservedUnused(OSOrderedSet, 0);
    OSMetaClassDeclareReservedUnused(OSOrderedSet, 1);
    OSMetaClassDeclareReservedUnused(OSOrderedSet, 2);
    OSMetaClassDeclareReservedUnused(OSOrderedSet, 3);
    OSMetaClassDeclareReservedUnused(OSOrderedSet, 4);
    OSMetaClassDeclareReservedUnused(OSOrderedSet, 5);
    OSMetaClassDeclareReservedUnused(OSOrderedSet, 6);
    OSMetaClassDeclareReservedUnused(OSOrderedSet, 7);
};

#endif 
