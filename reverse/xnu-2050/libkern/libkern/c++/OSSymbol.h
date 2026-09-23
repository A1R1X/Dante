

#ifndef _OS_OSSYMBOL_H
#define _OS_OSSYMBOL_H

#include <libkern/c++/OSString.h>

 

class OSSymbol : public OSString
{
    friend class OSSymbolPool;

    OSDeclareAbstractStructors(OSSymbol)

private:
    struct ExpansionData { };
    
    
    ExpansionData * reserved;

    static void initialize();

    
    friend void checkModuleForSymbols(void); 

    

   

    virtual bool initWithString(const OSString * aString);

   

    virtual bool initWithCString(const char * cString);

   

    virtual bool initWithCStringNoCopy(const char *cString);

protected:

   

    virtual void taggedRelease(
        const void * tag,
        const int    freeWhen) const;

   

    virtual void free();

public:

   

    
   

    virtual void taggedRelease(const void * tag) const;

   

    static const OSSymbol * withString(const OSString * aString);

   

    static const OSSymbol * withCString(const char * cString);

   

    static const OSSymbol * withCStringNoCopy(const char * cString);

   

    virtual bool isEqualTo(const OSSymbol * aSymbol) const;

   

    virtual bool isEqualTo(const char * cString) const;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

#ifdef XNU_KERNEL_PRIVATE
   
   
    

    static void checkForPageUnload(
        void * startAddr,
        void * endAddr);

    static unsigned int bsearch(
	const void *  key,
	const void *  array,
	unsigned int  arrayCount,
	size_t        memberSize);
#endif 

    OSMetaClassDeclareReservedUnused(OSSymbol, 0);
    OSMetaClassDeclareReservedUnused(OSSymbol, 1);
    OSMetaClassDeclareReservedUnused(OSSymbol, 2);
    OSMetaClassDeclareReservedUnused(OSSymbol, 3);
    OSMetaClassDeclareReservedUnused(OSSymbol, 4);
    OSMetaClassDeclareReservedUnused(OSSymbol, 5);
    OSMetaClassDeclareReservedUnused(OSSymbol, 6);
    OSMetaClassDeclareReservedUnused(OSSymbol, 7);
};

#endif 
