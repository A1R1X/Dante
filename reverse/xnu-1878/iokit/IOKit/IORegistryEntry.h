

#ifndef _IOKIT_IOREGISTRYENTRY_H
#define _IOKIT_IOREGISTRYENTRY_H

#include <IOKit/IOTypes.h>
#include <libkern/c++/OSContainers.h>

extern const OSSymbol * gIONameKey;
extern const OSSymbol * gIOLocationKey;
extern const OSSymbol * gIORegistryEntryIDKey;

class IORegistryEntry;
class IORegistryPlane;
class IORegistryIterator;

typedef void (*IORegistryEntryApplierFunction)(IORegistryEntry * entry,
                                               void * context);

enum {
    kIORegistryIterateRecursively	= 0x00000001,
    kIORegistryIterateParents		= 0x00000002
};

class IORegistryEntry : public OSObject
{
    friend class IORegistryIterator;

    OSDeclareDefaultStructors(IORegistryEntry)

protected:

    
    struct ExpansionData
    {
	uint64_t	fRegistryEntryID;
    };

    ExpansionData * reserved;

private:

    OSDictionary *	fRegistryTable;
    OSDictionary *	fPropertyTable;

public:
    

    virtual OSObject * copyProperty( const char *           aKey,
                                     const IORegistryPlane * plane,
                                     IOOptionBits            options =
                                        kIORegistryIterateRecursively |
                                        kIORegistryIterateParents) const;

    virtual OSObject * copyProperty( const OSString *        aKey,
                                     const IORegistryPlane * plane,
                                     IOOptionBits            options =
                                        kIORegistryIterateRecursively |
                                        kIORegistryIterateParents) const;

    virtual OSObject * copyProperty( const OSSymbol *        aKey,
                                     const IORegistryPlane * plane,
                                     IOOptionBits            options =
                                        kIORegistryIterateRecursively |
                                        kIORegistryIterateParents) const;

    virtual IORegistryEntry * copyParentEntry( const IORegistryPlane * plane ) const;

    virtual IORegistryEntry * copyChildEntry( const IORegistryPlane * plane ) const;

    

    typedef IOReturn (*Action)(OSObject *target,
			       void *arg0, void *arg1,
			       void *arg2, void *arg3);

    virtual IOReturn runPropertyAction(Action action, OSObject *target,
			       void *arg0 = 0, void *arg1 = 0,
			       void *arg2 = 0, void *arg3 = 0);

private:
#if __LP64__
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 0);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 1);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 2);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 3);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 4);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 5);
#else
    OSMetaClassDeclareReservedUsed(IORegistryEntry, 0);
    OSMetaClassDeclareReservedUsed(IORegistryEntry, 1);
    OSMetaClassDeclareReservedUsed(IORegistryEntry, 2);
    OSMetaClassDeclareReservedUsed(IORegistryEntry, 3);
    OSMetaClassDeclareReservedUsed(IORegistryEntry, 4);
    OSMetaClassDeclareReservedUsed(IORegistryEntry, 5);
#endif
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 6);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 7);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 8);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 9);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 10);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 11);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 12);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 13);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 14);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 15);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 16);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 17);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 18);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 19);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 20);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 21);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 22);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 23);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 24);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 25);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 26);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 27);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 28);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 29);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 30);
    OSMetaClassDeclareReservedUnused(IORegistryEntry, 31);

public:

    

    static IORegistryEntry * getRegistryRoot( void );
    

    static SInt32 	     getGenerationCount( void );

    static const IORegistryPlane * getPlane( const char * name );

    

    virtual bool init( OSDictionary * dictionary = 0 );

    virtual void free( void );

    virtual void setPropertyTable( OSDictionary * dict );

    

    virtual bool setProperty(const OSSymbol * aKey, OSObject * anObject);

    virtual bool setProperty(const OSString * aKey, OSObject * anObject);

    virtual bool setProperty(const char * aKey, OSObject * anObject);

    virtual bool setProperty(const char * aKey, const char * aString);

    virtual bool setProperty(const char * aKey, bool aBoolean);

    virtual bool setProperty( const char *       aKey,
                              unsigned long long aValue,
                              unsigned int       aNumberOfBits);

    virtual bool setProperty( const char *       aKey,
                              void *      	 bytes,
                              unsigned int       length);

    virtual void removeProperty( const OSSymbol * aKey);

    virtual void removeProperty( const OSString * aKey);

    virtual void removeProperty( const char * aKey);

    virtual OSObject * getProperty( const OSSymbol * aKey) const;

    virtual OSObject * getProperty( const OSString * aKey) const;

    virtual OSObject * getProperty( const char * aKey) const;

    virtual OSObject * getProperty( const OSSymbol *        aKey,
                                    const IORegistryPlane * plane,
                                    IOOptionBits            options =
                                        kIORegistryIterateRecursively |
                                        kIORegistryIterateParents) const;

    virtual OSObject * getProperty( const OSString *        aKey,
                                    const IORegistryPlane * plane,
                                    IOOptionBits            options =
                                        kIORegistryIterateRecursively |
                                        kIORegistryIterateParents) const;

    virtual OSObject * getProperty( const char *            aKey,
                                    const IORegistryPlane * plane,
                                    IOOptionBits            options =
                                        kIORegistryIterateRecursively |
                                        kIORegistryIterateParents) const;

    virtual OSObject * copyProperty( const OSSymbol * aKey) const;

    virtual OSObject * copyProperty( const OSString * aKey) const;

    virtual OSObject * copyProperty( const char * aKey) const;

    virtual OSDictionary * dictionaryWithProperties( void ) const;

    virtual bool serializeProperties( OSSerialize * serialize ) const;

    

     OSDictionary * getPropertyTable( void ) const;
            

    

    virtual IOReturn setProperties( OSObject * properties );

    

    virtual OSIterator * getParentIterator( const IORegistryPlane * plane )
									const;
    virtual void applyToParents( IORegistryEntryApplierFunction applier,
                                 void * context,
                                 const IORegistryPlane * plane ) const;

    virtual IORegistryEntry * getParentEntry( const IORegistryPlane * plane ) const;

    virtual OSIterator * getChildIterator( const IORegistryPlane * plane )
									const;

    virtual void applyToChildren( IORegistryEntryApplierFunction applier,
                                  void * context,
                                  const IORegistryPlane * plane ) const;

    virtual IORegistryEntry * getChildEntry( const IORegistryPlane * plane ) const;

    virtual bool isChild( IORegistryEntry * child,
                                const IORegistryPlane * plane,
				bool onlyChild = false ) const;

    virtual bool isParent( IORegistryEntry * parent,
                                const IORegistryPlane * plane,
				bool onlyParent = false ) const;

    virtual bool inPlane( const IORegistryPlane * plane = 0) const;

    virtual unsigned int getDepth( const IORegistryPlane * plane ) const;

    

    virtual bool attachToParent( IORegistryEntry * parent,
                                const IORegistryPlane * plane );

    virtual void detachFromParent( IORegistryEntry * parent,
                                const IORegistryPlane * plane );

    virtual bool attachToChild( IORegistryEntry * child,
                                const IORegistryPlane * plane );

    virtual void detachFromChild( IORegistryEntry * child,
                                const IORegistryPlane * plane );

    virtual void detachAbove( const IORegistryPlane * plane );

    virtual void detachAll( const IORegistryPlane * plane );

    

    virtual const char * getName( const IORegistryPlane * plane = 0 ) const;

    virtual const OSSymbol * copyName(
				const IORegistryPlane * plane = 0 ) const;

    virtual bool compareNames( OSObject * name, OSString ** matched = 0 ) const;

    virtual bool compareName( OSString * name, OSString ** matched = 0 ) const;

    virtual void setName( const OSSymbol * name,
				const IORegistryPlane * plane = 0 );

    virtual void setName( const char * name,
				const IORegistryPlane * plane = 0 );

    virtual const char * getLocation( const IORegistryPlane * plane = 0 ) const;

    virtual const OSSymbol * copyLocation(
				const IORegistryPlane * plane = 0 ) const;

    virtual void setLocation( const OSSymbol * location,
				const IORegistryPlane * plane = 0 );
    virtual void setLocation( const char * location,
				const IORegistryPlane * plane = 0 );

    virtual bool getPath( char * path, int * length,
                            const IORegistryPlane * plane) const;

    virtual bool getPathComponent( char * path, int * length,
                                    const IORegistryPlane * plane ) const;

    static IORegistryEntry * fromPath(  const char * path,
                                        const IORegistryPlane * plane = 0,
                                        char * residualPath = 0,
					int * residualLength = 0,
					IORegistryEntry * fromEntry = 0 );

    virtual IORegistryEntry * childFromPath( const char * path,
                                             const IORegistryPlane * plane = 0,
                                             char * residualPath = 0,
					     int * residualLength = 0 );

    static const char * dealiasPath( const char ** opath,
                                    const IORegistryPlane * plane );

    static const IORegistryPlane * makePlane( const char * name );

    uint64_t getRegistryEntryID( void );

    
    
    

    virtual bool init( IORegistryEntry * from,
				const IORegistryPlane * inPlane );

#ifdef XNU_KERNEL_PRIVATE
public:
#else
private:
#endif
    static IORegistryEntry * initialize( void );

private:
    inline bool arrayMember( OSArray * set,
                            const IORegistryEntry * member,
                            unsigned int * index = 0 ) const;

    bool makeLink( IORegistryEntry * to,
                    unsigned int relation,
                    const IORegistryPlane * plane ) const;
    void breakLink( IORegistryEntry * to,
                    unsigned int relation,
                    const IORegistryPlane * plane ) const;

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
	OSArray * getParentSetReference( const IORegistryPlane * plane )
									const;

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    OSArray * getChildSetReference( const IORegistryPlane * plane )
									const;

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IORegistryEntry * getChildFromComponent( const char ** path,
				const IORegistryPlane * plane );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    const OSSymbol * hasAlias(  const IORegistryPlane * plane,
                                    char * opath = 0, int * length = 0 ) const;

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    const char * matchPathLocation( const char * cmp,
				const IORegistryPlane * plane );

};

class IORegistryIterator : public OSIterator
{
    OSDeclareAbstractStructors(IORegistryIterator)

private:
    struct IORegCursor {
        IORegCursor  	     *	next;
        IORegistryEntry      *	current;
        OSIterator 	     *	iter;
    };
    IORegCursor 		start;
    IORegCursor 	  *	where;
    IORegistryEntry 	  *	root;
    OSOrderedSet  	  *	done;
    const IORegistryPlane *	plane;
    IOOptionBits		options;

    virtual void free( void );

public:

    static IORegistryIterator * iterateOver( IORegistryEntry * start,
                                             const IORegistryPlane * plane,
					     IOOptionBits options = 0 );

    static IORegistryIterator * iterateOver( const IORegistryPlane * plane,
                                             IOOptionBits options = 0 );

    virtual IORegistryEntry * getNextObject( void );

    virtual IORegistryEntry * getNextObjectFlat( void );

    virtual IORegistryEntry * getNextObjectRecursive( void );

    virtual IORegistryEntry * getCurrentEntry( void );

    virtual void enterEntry( void );
    

    virtual void enterEntry( const IORegistryPlane * plane );

    virtual bool exitEntry( void );

    virtual void reset( void );

    virtual bool isValid( void );

    virtual OSOrderedSet * iterateAll( void );
};

#endif 
