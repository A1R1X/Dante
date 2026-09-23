

#ifndef _LIBKERN_OSMETACLASS_H
#define _LIBKERN_OSMETACLASS_H

#include <sys/types.h>

#include <libkern/OSReturn.h>
#include <kern/debug.h>

class OSMetaClass;
class OSObject;
class OSString;
class OSSymbol;
class OSDictionary;
class OSSerialize;
#ifdef XNU_KERNEL_PRIVATE
class OSOrderedSet;
#endif

 
 

#define APPLE_KEXT_COMPATIBILITY

#ifdef XNU_KERNEL_PRIVATE

#ifdef CONFIG_EMBEDDED
#define APPLE_KEXT_VTABLE_PADDING   0
#else 

#define APPLE_KEXT_VTABLE_PADDING   1
#endif 

#else 
#include <TargetConditionals.h>

#if TARGET_OS_EMBEDDED
#define APPLE_KEXT_VTABLE_PADDING   0
#else 

#define APPLE_KEXT_VTABLE_PADDING   1
#endif 

#endif 

#if defined(__LP64__)

#define APPLE_KEXT_LEGACY_ABI  0
#else
#define APPLE_KEXT_LEGACY_ABI  1
#endif

#if defined(__LP64__)

#define APPLE_KEXT_COMPATIBILITY_VIRTUAL
#else

#define APPLE_KEXT_COMPATIBILITY_VIRTUAL  virtual
#endif

#define APPLE_KEXT_DEPRECATED  __attribute__((deprecated))

class OSMetaClassBase
{
public:

   

#define OSTypeAlloc(type)   ((type *) ((type::metaClass)->alloc()))

   

#define OSTypeID(type)   (type::metaClass)

   

#define OSTypeIDInst(typeinst)   ((typeinst)->getMetaClass())

   

#define OSDynamicCast(type, inst)   \
    ((type *) OSMetaClassBase::safeMetaCast((inst), OSTypeID(type)))

   

#define OSCheckTypeInst(typeinst, inst) \
    OSMetaClassBase::checkTypeInst(inst, typeinst)

#define OSSafeRelease(inst)       do { if (inst) (inst)->release(); } while (0)

#define OSSafeReleaseNULL(inst)   do { if (inst) (inst)->release(); (inst) = NULL; } while (0)

typedef void (*_ptf_t)(void);

#if APPLE_KEXT_LEGACY_ABI

static inline _ptf_t
_ptmf2ptf(const OSMetaClassBase *self, void (OSMetaClassBase::*func)(void))
{
    union {
        void (OSMetaClassBase::*fIn)(void);
        struct {     
            unsigned short fToff;
            short  fVInd;
            union {
                _ptf_t fPFN;
                short  fVOff;
            } u;
        } fptmf2;
    } map;

    map.fIn = func;
    if (map.fptmf2.fToff) {
        panic("Multiple inheritance is not supported");
        return 0;
    } else if (map.fptmf2.fVInd < 0) {
        
        return map.fptmf2.u.fPFN;
    } else {
        union {
            const OSMetaClassBase *fObj;
            _ptf_t **vtablep;
        } u;
        u.fObj = self;

        
        return (*u.vtablep)[map.fptmf2.fVInd - 1];
    }
}

#else 
#if   defined(__i386__) || defined(__x86_64__)

static inline _ptf_t
_ptmf2ptf(const OSMetaClassBase *self, void (OSMetaClassBase::*func)(void))
{
    union {
        void (OSMetaClassBase::*fIn)(void);
        uintptr_t fVTOffset;
        _ptf_t fPFN;
    } map;

    map.fIn = func;

    if (map.fVTOffset & 1) {
        
        union {
            const OSMetaClassBase *fObj;
            _ptf_t **vtablep;
        } u;
        u.fObj = self;

        
        return *(_ptf_t *)(((uintptr_t)*u.vtablep) + map.fVTOffset - 1);
    } else {
        
        return map.fPFN;
    }
}

#else
#error Unknown architecture.
#endif 

#endif 

   

#define OSMemberFunctionCast(cptrtype, self, func)         \
    (cptrtype) OSMetaClassBase::                           \
        _ptmf2ptf(self, (void (OSMetaClassBase::*)(void)) func)

protected:
    OSMetaClassBase();
    virtual ~OSMetaClassBase();

private:
    
   

    void operator =(OSMetaClassBase &src);

   

    OSMetaClassBase(OSMetaClassBase &src);

public:

   

    virtual void release(int freeWhen) const = 0;

   

    virtual int getRetainCount() const = 0;

   

    virtual void retain() const = 0;

   

    virtual void release() const = 0;

   

    virtual bool serialize(OSSerialize * serializer) const = 0;

   

    virtual const OSMetaClass * getMetaClass() const = 0;

   

    virtual bool isEqualTo(const OSMetaClassBase * anObject) const;

   

    OSMetaClassBase * metaCast(const OSMetaClass * toMeta) const;

   

    OSMetaClassBase * metaCast(const OSSymbol * toMeta) const;

   

    OSMetaClassBase * metaCast(const OSString * toMeta) const;

   

    OSMetaClassBase * metaCast(const char * toMeta) const;

    
   

    static OSMetaClassBase * safeMetaCast(
        const OSMetaClassBase * anObject,
        const OSMetaClass     * toMeta);

   

    static bool checkTypeInst(
        const OSMetaClassBase * inst,
        const OSMetaClassBase * typeinst);

    static void initialize(void);

public:

   

    
    virtual void taggedRetain(const void * tag = 0) const = 0;

   

    
    virtual void taggedRelease(const void * tag = 0) const = 0;

protected:
   

    
    virtual void taggedRelease(
        const void * tag,
        const int    freeWhen) const = 0;

private:
#if APPLE_KEXT_VTABLE_PADDING
    
    virtual void _RESERVEDOSMetaClassBase3();
    virtual void _RESERVEDOSMetaClassBase4();
    virtual void _RESERVEDOSMetaClassBase5();
    virtual void _RESERVEDOSMetaClassBase6();
    virtual void _RESERVEDOSMetaClassBase7();
#endif
} APPLE_KEXT_COMPATIBILITY;

#ifdef XNU_KERNEL_PRIVATE
typedef bool (*OSMetaClassInstanceApplierFunction)(const OSObject * instance,
						   void * context);
#endif 

class OSMetaClass : private OSMetaClassBase
{
    friend class OSKext;
#if IOKITSTATS
	friend class IOStatistics;
#endif

private:
    
    static void * operator new(size_t size);

   
    struct ExpansionData *reserved;

   
    const OSMetaClass *superClassLink;

   
    const OSSymbol *className;

   
    unsigned int classSize;

   

    mutable unsigned int instanceCount;

   

    OSMetaClass();

    
   

    static void logError(OSReturn result);

public:

   

    static const OSMetaClass * getMetaClassWithName(const OSSymbol * name);

protected:
   

    virtual void retain() const;

   

    virtual void release() const;

   

    virtual void release(int freeWhen) const;

   

    virtual void taggedRetain(const void * tag = 0) const;

   

    virtual void taggedRelease(const void * tag = 0) const;

   

    virtual void taggedRelease(
        const void * tag,
        const int    freeWhen) const;

   

    virtual int getRetainCount() const;

   

    virtual const OSMetaClass * getMetaClass() const;

   

    OSMetaClass(const char * className,
        const OSMetaClass  * superclass,
        unsigned int         classSize);

   

    virtual ~OSMetaClass();

    
    
    void operator delete(void *, size_t) { };

public:
    static const OSMetaClass * const metaClass;

   

    static void * preModLoad(const char * kextID);

   

    static bool checkModLoad(void * loadHandle);

   

    static OSReturn postModLoad(void * loadHandle);

   

    static bool modHasInstance(const char * kextID);

   

    static void reportModInstances(const char * kextID);

   

    static void considerUnloads();

   

    static OSObject * allocClassWithName(const OSSymbol * name);

   

    static OSObject * allocClassWithName(const OSString * name);

   

    static OSObject * allocClassWithName(const char * name);

   

    static OSMetaClassBase * checkMetaCastWithName(
        const OSSymbol        * className,
        const OSMetaClassBase * object);

   

    static OSMetaClassBase * checkMetaCastWithName(
        const OSString        * className,
        const OSMetaClassBase * object);

   

    static OSMetaClassBase * checkMetaCastWithName(
        const char            * className,
        const OSMetaClassBase * object);

   

    void instanceConstructed() const;

   

    void instanceDestructed() const;

   

    OSMetaClassBase * checkMetaCast(const OSMetaClassBase * object) const;

   

    unsigned int getInstanceCount() const;

   

    const OSMetaClass * getSuperClass() const;

   

    const OSSymbol * getKmodName() const;

   

    const char * getClassName() const;
    const OSSymbol * getClassNameSymbol() const;

   

    unsigned int getClassSize() const;

   

    virtual OSObject * alloc() const = 0;

#ifdef XNU_KERNEL_PRIVATE
    void addInstance(const OSObject * instance, bool super = false) const;	
    void removeInstance(const OSObject * instance, bool super = false) const;
    void applyToInstances(OSMetaClassInstanceApplierFunction applier, 
                          void * context) const;
    static void applyToInstancesOfClassName(
    				const OSSymbol * name,
    				OSMetaClassInstanceApplierFunction  applier,
                                void * context);
private:
    static void applyToInstances(OSOrderedSet * set,
			         OSMetaClassInstanceApplierFunction  applier,
                                 void * context);
public:
#endif

   

#define OSDeclareCommonStructors(className)                     \
    private:                                                    \
    static const OSMetaClass * const superClass;                \
    public:                                                     \
    static const OSMetaClass * const metaClass;                 \
        static class MetaClass : public OSMetaClass {           \
        public:                                                 \
            MetaClass();                                        \
            virtual OSObject *alloc() const;                    \
        } gMetaClass;                                           \
        friend class className ::MetaClass;                     \
        virtual const OSMetaClass * getMetaClass() const;       \
    protected:                                                  \
    className (const OSMetaClass *);                            \
    virtual ~ className ()

   

#define OSDeclareDefaultStructors(className)    \
    OSDeclareCommonStructors(className);        \
    public:                                     \
    className ();                               \
    protected:

   

#define OSDeclareAbstractStructors(className)                          \
    OSDeclareCommonStructors(className);                               \
    private:                                                           \
    className ();    \
    protected:

   

#define OSDeclareFinalStructors(className)                              \
        OSDeclareDefaultStructors(className)                            \
    private:                                                            \
        void __OSFinalClass(void);                                      \
    protected:

   

#define OSDefineMetaClassWithInit(className, superclassName, init)            \
                                                       \
    className ::MetaClass className ::gMetaClass;                             \
    const OSMetaClass * const className ::metaClass =                         \
        & className ::gMetaClass;                                             \
    const OSMetaClass * const className ::superClass =                        \
        & superclassName ::gMetaClass;                                        \
                                                  \
    className :: className(const OSMetaClass *meta)                           \
        : superclassName (meta) { }                                           \
    className ::~ className() { }                                             \
    const OSMetaClass * className ::getMetaClass() const                      \
        { return &gMetaClass; }                                               \
                                             \
    className ::MetaClass::MetaClass()                                        \
        : OSMetaClass(#className, className::superClass, sizeof(className))   \
        { init; }

   

#define OSDefineAbstractStructors(className, superclassName)        \
    OSObject * className ::MetaClass::alloc() const { return 0; }

   

#define OSDefineDefaultStructors(className, superclassName)     \
    OSObject * className ::MetaClass::alloc() const             \
    { return new className; }                                   \
    className :: className () : superclassName (&gMetaClass)    \
    { gMetaClass.instanceConstructed(); }

   

#define OSDefineFinalStructors(className, superclassName)               \
    OSDefineDefaultStructors(className, superclassName)                 \
    void className ::__OSFinalClass(void) { }

   

#define OSDefineMetaClassAndStructorsWithInit(className, superclassName, init) \
    OSDefineMetaClassWithInit(className, superclassName, init)        \
    OSDefineDefaultStructors(className, superclassName)

   

#define OSDefineMetaClassAndAbstractStructorsWithInit(className, superclassName, init) \
    OSDefineMetaClassWithInit(className, superclassName, init)        \
    OSDefineAbstractStructors(className, superclassName)

   

#define OSDefineMetaClassAndFinalStructorsWithInit(className, superclassName, init) \
    OSDefineMetaClassWithInit(className, superclassName, init)                      \
    OSDefineFinalStructors(className, superclassName)

   

   

#define OSDefineMetaClass(className, superclassName)            \
    OSDefineMetaClassWithInit(className, superclassName, )

   

#define OSDefineMetaClassAndStructors(className, superclassName)    \
    OSDefineMetaClassAndStructorsWithInit(className, superclassName, )

   

#define OSDefineMetaClassAndAbstractStructors(className, superclassName) \
    OSDefineMetaClassAndAbstractStructorsWithInit (className, superclassName, )

   

#define OSDefineMetaClassAndFinalStructors(className, superclassName)   \
    OSDefineMetaClassAndFinalStructorsWithInit(className, superclassName, )

    
    void reservedCalled(int ind) const;

   

#if APPLE_KEXT_VTABLE_PADDING
#define OSMetaClassDeclareReservedUnused(className, index)        \
    private:                                                      \
    virtual void _RESERVED ## className ## index ()
#else
#define OSMetaClassDeclareReservedUnused(className, index)
#endif

   

#define OSMetaClassDeclareReservedUsed(className, index)

   

#if APPLE_KEXT_VTABLE_PADDING
#define OSMetaClassDefineReservedUnused(className, index)       \
void className ::_RESERVED ## className ## index ()             \
	{ gMetaClass.reservedCalled(index); }
#else
#define OSMetaClassDefineReservedUnused(className, index)
#endif

   

#define OSMetaClassDefineReservedUsed(className, index)

    
    static void printInstanceCounts();
    static void serializeClassDictionary(OSDictionary * dict);

private:
    
    static OSDictionary * getClassDictionary();
    virtual bool serialize(OSSerialize * serializer) const;

    
    OSMetaClassDeclareReservedUnused(OSMetaClass, 0);
    OSMetaClassDeclareReservedUnused(OSMetaClass, 1);
    OSMetaClassDeclareReservedUnused(OSMetaClass, 2);
    OSMetaClassDeclareReservedUnused(OSMetaClass, 3);
    OSMetaClassDeclareReservedUnused(OSMetaClass, 4);
    OSMetaClassDeclareReservedUnused(OSMetaClass, 5);
    OSMetaClassDeclareReservedUnused(OSMetaClass, 6);
    OSMetaClassDeclareReservedUnused(OSMetaClass, 7);
};

#endif 
