

#ifndef _IOKIT_IOCATALOGUE_H
#define _IOKIT_IOCATALOGUE_H

#include <libkern/c++/OSObject.h>
#include <libkern/c++/OSCollectionIterator.h>
#include <libkern/c++/OSArray.h>
#include <libkern/c++/OSDictionary.h>
#include <IOKit/IOLocks.h>
#include <sys/cdefs.h>

#include <IOKit/IOKitServer.h>

class IOService;

class IOCatalogue : public OSObject
{
    OSDeclareDefaultStructors(IOCatalogue)
    
private:
    IORWLock *               lock;
    SInt32                   generation;
    OSDictionary           * personalities;
    OSArray * arrayForPersonality(OSDictionary * dict);
    void addPersonality(OSDictionary * dict);

public:
    

    static void initialize( void );
    
    

    bool init( OSArray * initArray );
    
    

    void free( void );
    
    

    OSOrderedSet * findDrivers( IOService * service, SInt32 * generationCount );
    
    

    OSOrderedSet * findDrivers( OSDictionary * matching, SInt32 * generationCount );
    
    

    bool addDrivers( OSArray * array, bool doNubMatching = true );
    
    

    bool removeDrivers( OSDictionary * matching, bool doNubMatching = true );
    
    

    SInt32 getGenerationCount( void ) const;

    

    bool isModuleLoaded( OSString * moduleName ) const;

    

    bool isModuleLoaded( const char * moduleName ) const;
    
    

    bool isModuleLoaded( OSDictionary * driver ) const;
    
    

    void moduleHasLoaded( OSString * name );
    
    

    void moduleHasLoaded( const char * name );

    

    IOReturn terminateDrivers( OSDictionary * matching );

    

    IOReturn terminateDriversForModule( OSString * moduleName, bool unload = true);

    

    IOReturn terminateDriversForModule( const char * moduleName, bool unload = true);

    

    bool startMatching( OSDictionary * matching );

    

    void reset(void);

    

    bool resetAndAddDrivers(OSArray * drivers, bool doNubMatching = true);

    

    virtual bool serialize(OSSerialize * s) const;

    bool serializeData(IOOptionBits kind, OSSerialize * s) const;

#if __i386__
    

    virtual bool recordStartupExtensions(void);

    

    virtual bool addExtensionsFromArchive(OSData * mkext);

    

    virtual kern_return_t removeKernelLinker(void);
#endif 

private:

    

    IOReturn unloadModule( OSString * moduleName ) const;

    IOReturn _removeDrivers(OSDictionary * matching);
    IOReturn _terminateDrivers(OSDictionary * matching);
};

extern const OSSymbol * gIOClassKey;
extern const OSSymbol * gIOProbeScoreKey;
extern IOCatalogue    * gIOCatalogue;

#endif 
