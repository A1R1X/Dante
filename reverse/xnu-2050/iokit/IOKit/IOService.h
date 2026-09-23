

#ifndef _IOKIT_IOSERVICE_H
#define _IOKIT_IOSERVICE_H

#include <IOKit/IORegistryEntry.h>
#include <IOKit/IOReturn.h>
#include <IOKit/IODeviceMemory.h>
#include <IOKit/IONotifier.h>
#include <IOKit/IOLocks.h>

#include <IOKit/IOKitDebug.h>
#include <IOKit/IOInterrupts.h>

#include <IOKit/pwr_mgt/IOPMpowerState.h>
#include <IOKit/IOServicePM.h>

extern "C" {
#include <kern/thread_call.h>
}

#ifndef UINT64_MAX
#define UINT64_MAX        18446744073709551615ULL
#endif

enum {
    kIODefaultProbeScore 	= 0
};

enum {
    kIOServiceInactiveState	= 0x00000001,
    kIOServiceRegisteredState	= 0x00000002,
    kIOServiceMatchedState	= 0x00000004,
    kIOServiceFirstPublishState	= 0x00000008,
    kIOServiceFirstMatchState	= 0x00000010
};

enum {
    
    kIOServiceExclusive		= 0x00000001,

    
    kIOServiceRequired		= 0x00000001,
    kIOServiceTerminate		= 0x00000004,

    
    kIOServiceSynchronous	= 0x00000002,
    
    kIOServiceAsynchronous	= 0x00000008
};

enum {
    kIOServiceSeize		= 0x00000001,
    kIOServiceFamilyOpenOptions = 0xffff0000
};

enum {
    kIOServiceFamilyCloseOptions = 0xffff0000
};

typedef void * IONotificationRef;

extern const IORegistryPlane *	gIOServicePlane;
extern const IORegistryPlane *  gIOPowerPlane;

extern const OSSymbol *		gIOResourcesKey;
extern const OSSymbol *		gIOResourceMatchKey;
extern const OSSymbol *		gIOProviderClassKey;
extern const OSSymbol * 	gIONameMatchKey;
extern const OSSymbol *		gIONameMatchedKey;
extern const OSSymbol *		gIOPropertyMatchKey;
extern const OSSymbol *		gIOLocationMatchKey;
extern const OSSymbol *		gIOParentMatchKey;
extern const OSSymbol *		gIOPathMatchKey;
extern const OSSymbol *		gIOMatchCategoryKey;
extern const OSSymbol *		gIODefaultMatchCategoryKey;
extern const OSSymbol *		gIOMatchedServiceCountKey;

extern const OSSymbol *		gIOUserClientClassKey;
extern const OSSymbol *		gIOKitDebugKey;
extern const OSSymbol *		gIOServiceKey;

extern const OSSymbol *		gIOCommandPoolSizeKey;

extern const OSSymbol *		gIOPublishNotification;
extern const OSSymbol *		gIOFirstPublishNotification;
extern const OSSymbol *		gIOMatchedNotification;
extern const OSSymbol *		gIOFirstMatchNotification;
extern const OSSymbol *		gIOTerminatedNotification;

extern const OSSymbol *		gIOGeneralInterest;
extern const OSSymbol *		gIOBusyInterest;
extern const OSSymbol *		gIOOpenInterest;
extern const OSSymbol *		gIOAppPowerStateInterest;
extern const OSSymbol *		gIOPriorityPowerStateInterest;
extern const OSSymbol *		gIOConsoleSecurityInterest;

extern const OSSymbol *		gIODeviceMemoryKey;
extern const OSSymbol *		gIOInterruptControllersKey;
extern const OSSymbol *		gIOInterruptSpecifiersKey;

extern SInt32 IOServiceOrdering( const OSMetaClassBase * inObj1, const OSMetaClassBase * inObj2, void * ref );

typedef void (*IOInterruptAction)( OSObject * target, void * refCon,
				   IOService * nub, int source );

typedef bool (*IOServiceNotificationHandler)( void * target, void * refCon,
                  IOService * newService );

typedef bool (*IOServiceMatchingNotificationHandler)( void * target, void * refCon,
                  IOService * newService,
				  IONotifier * notifier );

typedef IOReturn (*IOServiceInterestHandler)( void * target, void * refCon,
                                              UInt32 messageType, IOService * provider,
                                              void * messageArgument, vm_size_t argSize );

typedef void (*IOServiceApplierFunction)(IOService * service, void * context);
typedef void (*OSObjectApplierFunction)(OSObject * object, void * context);

class IOUserClient;
class IOPlatformExpert;

class IOService : public IORegistryEntry
{
    OSDeclareDefaultStructors(IOService)

protected:

    
    struct ExpansionData { };

    ExpansionData * reserved;

private:
    IOService *		__provider;
    SInt32		__providerGeneration;
    IOService *		__owner;
    IOOptionBits	__state[2];
    uint64_t		__timeBusy;
    uint64_t		__accumBusy;
    IOServicePM *	pwrMgt;

protected:
    
    bool			initialized;

public:
    
    void *          pm_vars;

public:
    

    virtual bool requestTerminate( IOService * provider, IOOptionBits options );

    virtual bool willTerminate( IOService * provider, IOOptionBits options );

    virtual bool didTerminate( IOService * provider, IOOptionBits options, bool * defer );

    virtual SInt32 nextIdleTimeout(AbsoluteTime currentTime, 
        AbsoluteTime lastActivity, unsigned int powerState);

    virtual void systemWillShutdown( IOOptionBits specifier );

    virtual IOService * copyClientWithCategory( const OSSymbol * category );

private:
#if __LP64__
    OSMetaClassDeclareReservedUnused(IOService, 0);
    OSMetaClassDeclareReservedUnused(IOService, 1);
    OSMetaClassDeclareReservedUnused(IOService, 2);
    OSMetaClassDeclareReservedUnused(IOService, 3);
    OSMetaClassDeclareReservedUnused(IOService, 4);
    OSMetaClassDeclareReservedUnused(IOService, 5);
#else
    OSMetaClassDeclareReservedUsed(IOService, 0);
    OSMetaClassDeclareReservedUsed(IOService, 1);
    OSMetaClassDeclareReservedUsed(IOService, 2);
    OSMetaClassDeclareReservedUsed(IOService, 3);
    OSMetaClassDeclareReservedUsed(IOService, 4);
    OSMetaClassDeclareReservedUsed(IOService, 5);
#endif

    OSMetaClassDeclareReservedUnused(IOService, 6);
    OSMetaClassDeclareReservedUnused(IOService, 7);
    OSMetaClassDeclareReservedUnused(IOService, 8);
    OSMetaClassDeclareReservedUnused(IOService, 9);
    OSMetaClassDeclareReservedUnused(IOService, 10);
    OSMetaClassDeclareReservedUnused(IOService, 11);
    OSMetaClassDeclareReservedUnused(IOService, 12);
    OSMetaClassDeclareReservedUnused(IOService, 13);
    OSMetaClassDeclareReservedUnused(IOService, 14);
    OSMetaClassDeclareReservedUnused(IOService, 15);
    OSMetaClassDeclareReservedUnused(IOService, 16);
    OSMetaClassDeclareReservedUnused(IOService, 17);
    OSMetaClassDeclareReservedUnused(IOService, 18);
    OSMetaClassDeclareReservedUnused(IOService, 19);
    OSMetaClassDeclareReservedUnused(IOService, 20);
    OSMetaClassDeclareReservedUnused(IOService, 21);
    OSMetaClassDeclareReservedUnused(IOService, 22);
    OSMetaClassDeclareReservedUnused(IOService, 23);
    OSMetaClassDeclareReservedUnused(IOService, 24);
    OSMetaClassDeclareReservedUnused(IOService, 25);
    OSMetaClassDeclareReservedUnused(IOService, 26);
    OSMetaClassDeclareReservedUnused(IOService, 27);
    OSMetaClassDeclareReservedUnused(IOService, 28);
    OSMetaClassDeclareReservedUnused(IOService, 29);
    OSMetaClassDeclareReservedUnused(IOService, 30);
    OSMetaClassDeclareReservedUnused(IOService, 31);
    OSMetaClassDeclareReservedUnused(IOService, 32);
    OSMetaClassDeclareReservedUnused(IOService, 33);
    OSMetaClassDeclareReservedUnused(IOService, 34);
    OSMetaClassDeclareReservedUnused(IOService, 35);
    OSMetaClassDeclareReservedUnused(IOService, 36);
    OSMetaClassDeclareReservedUnused(IOService, 37);
    OSMetaClassDeclareReservedUnused(IOService, 38);
    OSMetaClassDeclareReservedUnused(IOService, 39);
    OSMetaClassDeclareReservedUnused(IOService, 40);
    OSMetaClassDeclareReservedUnused(IOService, 41);
    OSMetaClassDeclareReservedUnused(IOService, 42);
    OSMetaClassDeclareReservedUnused(IOService, 43);
    OSMetaClassDeclareReservedUnused(IOService, 44);
    OSMetaClassDeclareReservedUnused(IOService, 45);
    OSMetaClassDeclareReservedUnused(IOService, 46);
    OSMetaClassDeclareReservedUnused(IOService, 47);

public:

    virtual IOOptionBits getState( void ) const;

    bool isInactive( void ) const;

    

    virtual void registerService( IOOptionBits options = 0 );

    
    virtual IOService * probe(	IOService * 	provider,
				SInt32 	  *	score );

    
    virtual bool start( IOService * provider );
    

    virtual void stop( IOService * provider );

    

    virtual bool open( 	 IOService *	   forClient,
                         IOOptionBits	   options = 0,
                         void *		   arg = 0 );

    
    virtual void close(  IOService *	   forClient,
                         IOOptionBits	   options = 0 );
                         

    virtual bool isOpen( const IOService * forClient = 0 ) const;

    virtual bool handleOpen( 	IOService *	  forClient,
                                IOOptionBits	  options,
                                void *		  arg );
                                

    virtual void handleClose(   IOService *	  forClient,
                                IOOptionBits	  options );
                                

    virtual bool handleIsOpen(  const IOService * forClient ) const;

    

    virtual bool terminate( IOOptionBits options = 0 );

    
    virtual bool finalize( IOOptionBits options );

    
    virtual void free( void );

    
    virtual bool lockForArbitration( bool isSuccessRequired = true );
    

    
    virtual void unlockForArbitration( void );

    virtual bool terminateClient( IOService * client, IOOptionBits options );

    

    virtual UInt32 getBusyState( void );
    

    virtual void adjustBusy( SInt32 delta );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
	IOReturn waitQuiet(mach_timespec_t * timeout)
	APPLE_KEXT_DEPRECATED;

    
    IOReturn waitQuiet(uint64_t timeout = UINT64_MAX);

    

    virtual bool matchPropertyTable( OSDictionary *	table,
                                     SInt32       *	score );

    virtual bool matchPropertyTable( OSDictionary * table );

    virtual IOService * matchLocation( IOService * client );

    

    static void publishResource( const OSSymbol * key, OSObject * value = 0 );

    static void publishResource( const char * key, OSObject * value = 0 );
    virtual bool addNeededResource( const char * key );

    

    static IONotifier * addNotification(
                            const OSSymbol * type, OSDictionary * matching,
                            IOServiceNotificationHandler handler,
                            void * target, void * ref = 0,
                            SInt32 priority = 0 )
	APPLE_KEXT_DEPRECATED;

    static IONotifier * addMatchingNotification(
                            const OSSymbol * type, OSDictionary * matching,
                            IOServiceMatchingNotificationHandler handler,
                            void * target, void * ref = 0,
                            SInt32 priority = 0 );

    static IOService * waitForService( OSDictionary * matching,
                            mach_timespec_t * timeout = 0);

    static IOService * waitForMatchingService( OSDictionary * matching,
                            uint64_t timeout = UINT64_MAX);

    static OSIterator * getMatchingServices( OSDictionary * matching );

    static IOService * copyMatchingService( OSDictionary * matching );

public:
    

    static OSDictionary * serviceMatching( const char * className,
			OSDictionary * table = 0 );

    static OSDictionary * serviceMatching( const OSString * className,
			OSDictionary * table = 0 );

    static OSDictionary * nameMatching( const char * name,
			OSDictionary * table = 0 );

    static OSDictionary * nameMatching( const OSString* name,
			OSDictionary * table = 0 );

    static OSDictionary * resourceMatching( const char * name,
			OSDictionary * table = 0 );

    static OSDictionary * resourceMatching( const OSString * name,
			OSDictionary * table = 0 );

    static OSDictionary * propertyMatching( const OSSymbol * key, const OSObject * value,
			OSDictionary * table = 0 );

    static OSDictionary * registryEntryIDMatching( uint64_t entryID,
			OSDictionary * table = 0 );

    static OSDictionary * addLocation( OSDictionary * table );

    

    virtual bool compareProperty(   OSDictionary   * matching,
                                    const char     * key );

    virtual bool compareProperty(   OSDictionary   * matching,
                                    const OSString * key );

    virtual bool compareProperties( OSDictionary   * matching,
                                    OSCollection   * keys );

    

    virtual bool attach( IOService * provider );
    

    virtual void detach( IOService * provider );

    virtual IOService * getProvider( void ) const;

    virtual IOWorkLoop * getWorkLoop() const;

    virtual OSIterator * getProviderIterator( void ) const;

    virtual OSIterator * getOpenProviderIterator( void ) const;

    virtual IOService * getClient( void ) const;

    virtual OSIterator * getClientIterator( void ) const;

    virtual OSIterator * getOpenClientIterator( void ) const;

    virtual IOReturn callPlatformFunction( const OSSymbol * functionName,
					   bool waitForFunction,
					   void *param1, void *param2,
					   void *param3, void *param4 );

    virtual IOReturn callPlatformFunction( const char * functionName,
					   bool waitForFunction,
					   void *param1, void *param2,
					   void *param3, void *param4 );

    

    static IOPlatformExpert * getPlatform( void );

    static class IOPMrootDomain * getPMRootDomain( void );

    static IOService * getServiceRoot( void );

    static IOService * getResourceService( void );

    

    
    virtual IOReturn getResources( void );

    

    virtual IOItemCount getDeviceMemoryCount( void );

    virtual IODeviceMemory * getDeviceMemoryWithIndex( unsigned int index );

    virtual IOMemoryMap * mapDeviceMemoryWithIndex( unsigned int index,
						IOOptionBits options = 0 );

    virtual OSArray * getDeviceMemory( void );

    virtual void setDeviceMemory( OSArray * array );

    

    virtual IOReturn registerInterrupt(int source, OSObject *target,
				       IOInterruptAction handler,
				       void *refCon = 0);
                                       

    virtual IOReturn unregisterInterrupt(int source);

    virtual IOReturn getInterruptType(int source, int *interruptType);

    virtual IOReturn enableInterrupt(int source);

    virtual IOReturn disableInterrupt(int source);

    virtual IOReturn causeInterrupt(int source);

    virtual IOReturn requestProbe( IOOptionBits options );

    

    virtual IOReturn message( UInt32 type, IOService * provider,
                              void * argument = 0 );
                                

    
    virtual IOReturn messageClient( UInt32 messageType, OSObject * client,
                                    void * messageArgument = 0, vm_size_t argSize = 0 );

    virtual IOReturn messageClients( UInt32 type,
                                     void * argument = 0, vm_size_t argSize = 0 );

    virtual IONotifier * registerInterest( const OSSymbol * typeOfInterest,
                                           IOServiceInterestHandler handler,
                                           void * target, void * ref = 0 );

    virtual void applyToProviders( IOServiceApplierFunction applier,
                                   void * context );

    virtual void applyToClients( IOServiceApplierFunction applier,
                                 void * context );

    virtual void applyToInterested( const OSSymbol * typeOfInterest,
                                    OSObjectApplierFunction applier,
                                    void * context );

    virtual IOReturn acknowledgeNotification( IONotificationRef notification,
                                              IOOptionBits response );

    

    virtual IOReturn newUserClient( task_t owningTask, void * securityID,
                                    UInt32 type, OSDictionary * properties,
                                    IOUserClient ** handler );

    virtual IOReturn newUserClient( task_t owningTask, void * securityID,
                                    UInt32 type, IOUserClient ** handler );

    

    
    virtual const char * stringFromReturn( IOReturn rtn );

    
    virtual int errnoFromReturn( IOReturn rtn );

    
    
    

    

    int               _numInterruptSources;
    IOInterruptSource *_interruptSources;

    
    virtual bool serializeProperties( OSSerialize * s ) const;

#ifdef KERNEL_PRIVATE
    
    void   setCPUSnoopDelay(UInt32 ns);
    UInt32 getCPUSnoopDelay();
#endif
    void   requireMaxBusStall(UInt32 ns);
    void   requireMaxInterruptDelay(uint32_t ns);

    
    
    

#ifdef XNU_KERNEL_PRIVATE
public:
	
    static void initialize( void );
    static void setPlatform( IOPlatformExpert * platform);
    static void setPMRootDomain( class IOPMrootDomain * rootDomain );
    static IOReturn catalogNewDrivers( OSOrderedSet * newTables );
    uint64_t getAccumulatedBusyTime( void );
    static void updateConsoleUsers(OSArray * consoleUsers, IOMessage systemMessage);
    static void consoleLockTimer(thread_call_param_t p0, thread_call_param_t p1);

private:
    static IOReturn waitMatchIdle( UInt32 ms );
    static IONotifier * installNotification(
			const OSSymbol * type, OSDictionary * matching,
			IOServiceMatchingNotificationHandler handler,
			void * target, void * ref,
			SInt32 priority, OSIterator ** existing );
#if !defined(__LP64__)
    static IONotifier * installNotification(
			const OSSymbol * type, OSDictionary * matching,
			IOServiceNotificationHandler handler,
			void * target, void * ref,
			SInt32 priority, OSIterator ** existing);
#endif 
#endif

private:
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
	bool checkResources( void );
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    bool checkResource( OSObject * matching );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    void probeCandidates( OSOrderedSet * matches );
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    bool startCandidate( IOService * candidate );

public:
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOService * getClientWithCategory( const OSSymbol * category )
	APPLE_KEXT_DEPRECATED;
	

#ifdef XNU_KERNEL_PRIVATE
    
public:
#else
private:
#endif
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    bool passiveMatch( OSDictionary * matching, bool changesOK = false);
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    void startMatching( IOOptionBits options = 0 );
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    void doServiceMatch( IOOptionBits options );
    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    void doServiceTerminate( IOOptionBits options );

private:

    bool matchPassive(OSDictionary * table, uint32_t options);
    bool matchInternal(OSDictionary * table, uint32_t options, unsigned int * did);
    static bool instanceMatch(const OSObject * entry, void * context);

    static OSObject * copyExistingServices( OSDictionary * matching,
		 IOOptionBits inState, IOOptionBits options = 0 );

    static IONotifier * setNotification(
			const OSSymbol * type, OSDictionary * matching,
                    	IOServiceMatchingNotificationHandler handler,
                        void * target, void * ref,
                        SInt32 priority = 0 );

    static IONotifier * doInstallNotification(
			const OSSymbol * type, OSDictionary * matching,
			IOServiceMatchingNotificationHandler handler,
			void * target, void * ref,
			SInt32 priority, OSIterator ** existing );

    static bool syncNotificationHandler( void * target, void * ref,
			IOService * newService, IONotifier * notifier  );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
	void deliverNotification( const OSSymbol * type,
                            IOOptionBits orNewState, IOOptionBits andNewState );

    bool invokeNotifer( class _IOServiceNotifier * notify );

	APPLE_KEXT_COMPATIBILITY_VIRTUAL
	void unregisterAllInterest( void );

	APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn waitForState( UInt32 mask, UInt32 value,
				 mach_timespec_t * timeout = 0 );

    IOReturn waitForState( UInt32 mask, UInt32 value, uint64_t timeout );

    UInt32 _adjustBusy( SInt32 delta );

    bool terminatePhase1( IOOptionBits options = 0 );
    void scheduleTerminatePhase2( IOOptionBits options = 0 );
    void scheduleStop( IOService * provider );
    void scheduleFinalize( void );
    static void terminateThread( void * arg, wait_result_t unused );
    static void terminateWorker( IOOptionBits options );
    static void actionWillTerminate( IOService * victim, IOOptionBits options, 
                                     OSArray * doPhase2List, void*, void * );
    static void actionDidTerminate( IOService * victim, IOOptionBits options,
                                    void *, void *, void *);
    static void actionFinalize( IOService * victim, IOOptionBits options,
                                void *, void *, void *);
    static void actionStop( IOService * client, IOService * provider,
                            void *, void *, void *);

	APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn resolveInterrupt(IOService *nub, int source);
	APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn lookupInterrupt(int source, bool resolve, IOInterruptController **interruptController);

#ifdef XNU_KERNEL_PRIVATE
    
#endif

    
public:

    virtual void PMinit( void );

    virtual void PMstop( void );

    virtual void joinPMtree( IOService * driver );

    virtual IOReturn registerPowerDriver(
                        IOService *      controllingDriver,
                        IOPMPowerState * powerStates,
                        unsigned long    numberOfStates );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOPMPowerFlags registerInterestedDriver( IOService * theDriver );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn deRegisterInterestedDriver( IOService * theDriver );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn acknowledgePowerChange( IOService * whichDriver );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn acknowledgeSetPowerState( void );

    virtual IOReturn requestPowerDomainState(
                        IOPMPowerFlags desiredState,
                        IOPowerConnection * whichChild,
                        unsigned long specificationFlags );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn makeUsable( void );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn temporaryPowerClampOn( void );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOReturn changePowerStateTo( unsigned long ordinal );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    IOPMPowerFlags currentCapability( void );

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    unsigned long currentPowerConsumption( void );

    virtual bool activityTickle(
                        unsigned long type,
                        unsigned long stateNumber = 0 );

    virtual IOReturn setAggressiveness(
                        unsigned long type,
                        unsigned long newLevel );

    virtual IOReturn getAggressiveness(
                        unsigned long type,
                        unsigned long * currentLevel );

#ifndef __LP64__

    virtual IOReturn systemWake( void )
    APPLE_KEXT_DEPRECATED;

    virtual IOReturn temperatureCriticalForZone( IOService * whichZone )
    APPLE_KEXT_DEPRECATED;

    virtual IOReturn youAreRoot( void )
    APPLE_KEXT_DEPRECATED;

    virtual IOReturn setPowerParent(
                        IOPowerConnection * parent,
                        bool stateKnown,
                        IOPMPowerFlags currentState )
    APPLE_KEXT_DEPRECATED;
#endif 

    virtual IOReturn addPowerChild( IOService * theChild );

    virtual IOReturn removePowerChild( IOPowerConnection * theChild );

#ifndef __LP64__

    virtual void command_received( void *, void * , void * , void * );
#endif

    APPLE_KEXT_COMPATIBILITY_VIRTUAL
    void start_PM_idle_timer( void );

#ifndef __LP64__

    virtual void PM_idle_timer_expiration( void )
    APPLE_KEXT_DEPRECATED;

    virtual void PM_Clamp_Timer_Expired( void )
    APPLE_KEXT_DEPRECATED;
#endif

    virtual IOReturn setIdleTimerPeriod( unsigned long );

#ifndef __LP64__

    virtual IOWorkLoop * getPMworkloop( void )
    APPLE_KEXT_DEPRECATED;
#endif

    UInt32 getPowerState( void );

    virtual IOReturn setPowerState(
                        unsigned long powerStateOrdinal,
                        IOService *   whatDevice );

#ifndef __LP64__

    virtual void clampPowerOn( unsigned long duration );
#endif

    virtual unsigned long maxCapabilityForDomainState( IOPMPowerFlags domainState );

    virtual unsigned long initialPowerStateForDomainState( IOPMPowerFlags domainState );

    virtual unsigned long powerStateForDomainState( IOPMPowerFlags domainState );

    virtual IOReturn powerStateWillChangeTo(
                        IOPMPowerFlags  capabilities,
                        unsigned long   stateNumber,
                        IOService *     whatDevice );

    virtual IOReturn powerStateDidChangeTo(
                        IOPMPowerFlags  capabilities,
                        unsigned long   stateNumber,
                        IOService *     whatDevice );

#ifndef __LP64__

    virtual bool didYouWakeSystem( void )
    APPLE_KEXT_DEPRECATED;

    virtual IOReturn newTemperature( long currentTemp, IOService * whichZone )
    APPLE_KEXT_DEPRECATED;
#endif

    virtual bool askChangeDown( unsigned long );
    virtual bool tellChangeDown( unsigned long );
    virtual void tellNoChangeDown ( unsigned long );
    virtual void tellChangeUp( unsigned long );
    virtual IOReturn allowPowerChange( unsigned long refcon );
    virtual IOReturn cancelPowerChange( unsigned long refcon );

protected:

    IOReturn changePowerStateToPriv( unsigned long ordinal );

    IOReturn powerOverrideOnPriv( void );

    IOReturn powerOverrideOffPriv( void );

    virtual void powerChangeDone( unsigned long stateNumber );
#ifdef XNU_KERNEL_PRIVATE
    
public:
    void idleTimerExpired( void );
    void settleTimerExpired( void );
    IOReturn synchronizePowerTree( IOOptionBits options = 0, IOService * notifyRoot = 0 );
    bool assertPMDriverCall( IOPMDriverCallEntry * callEntry, IOOptionBits options = 0, IOPMinformee * inform = 0 );
    void deassertPMDriverCall( IOPMDriverCallEntry * callEntry );
    IOReturn changePowerStateWithOverrideTo( unsigned long ordinal );
    static const char * getIOMessageString( uint32_t msg );
    IOReturn setIgnoreIdleTimer( bool ignore );
    static void setAdvisoryTickleEnable( bool enable );

#ifdef __LP64__
    static IOWorkLoop * getPMworkloop( void );
#endif

protected:
    bool tellClientsWithResponse( int messageType );
    void tellClients( int messageType );
    void PMDebug( uint32_t event, uintptr_t param1, uintptr_t param2 );

private:
#ifndef __LP64__
    void ack_timer_ticked ( void );
    IOReturn serializedAllowPowerChange2 ( unsigned long );
    IOReturn serializedCancelPowerChange2 ( unsigned long );
    IOReturn powerDomainWillChangeTo( IOPMPowerFlags, IOPowerConnection * );
    IOReturn powerDomainDidChangeTo( IOPMPowerFlags, IOPowerConnection * );
#endif
    void PMfree( void );
    bool tellChangeDown1 ( unsigned long );
    bool tellChangeDown2 ( unsigned long );
    IOReturn startPowerChange( IOPMPowerChangeFlags, IOPMPowerStateIndex, IOPMPowerFlags, IOPowerConnection *, IOPMPowerFlags );
	void setParentInfo ( IOPMPowerFlags, IOPowerConnection *, bool );
    IOReturn notifyAll ( uint32_t nextMS );
    bool notifyChild ( IOPowerConnection * child );

    
	void OurChangeStart( void );
    void OurSyncStart ( void );
    void OurChangeTellClientsPowerDown ( void );
    void OurChangeTellPriorityClientsPowerDown ( void );
    void OurChangeTellCapabilityWillChange ( void );
    void OurChangeNotifyInterestedDriversWillChange ( void );
    void OurChangeSetPowerState ( void );
    void OurChangeWaitForPowerSettle ( void );
    void OurChangeNotifyInterestedDriversDidChange ( void );
    void OurChangeTellCapabilityDidChange ( void );
    void OurChangeFinish ( void );

    
	IOReturn ParentChangeStart( void );
    void ParentChangeTellPriorityClientsPowerDown ( void );
    void ParentChangeTellCapabilityWillChange ( void );
    void ParentChangeNotifyInterestedDriversWillChange ( void );
    void ParentChangeSetPowerState ( void );
    void ParentChangeWaitForPowerSettle ( void );
    void ParentChangeNotifyInterestedDriversDidChange ( void );
    void ParentChangeTellCapabilityDidChange ( void );
    void ParentChangeAcknowledgePowerChange ( void );
    void ParentChangeRootChangeDown( void );

    void all_done ( void );
    void start_ack_timer ( void );
    void stop_ack_timer ( void );
    void startSettleTimer( void );
    bool checkForDone ( void );
    bool responseValid ( uint32_t x, int pid );
    void computeDesiredState( unsigned long tempDesire, bool computeOnly );
    void trackSystemSleepPreventers( IOPMPowerStateIndex, IOPMPowerStateIndex, IOPMPowerChangeFlags );
    void tellSystemCapabilityChange( uint32_t nextMS );
    void restartIdleTimer( void );

	static void ack_timer_expired( thread_call_param_t, thread_call_param_t );
	static IOReturn actionAckTimerExpired(OSObject *, void *, void *, void *, void * );
 	static IOReturn actionDriverCalloutDone(OSObject *, void *, void *, void *, void * );
	static IOPMRequest * acquirePMRequest( IOService * target, IOOptionBits type, IOPMRequest * active = 0 );
	static void releasePMRequest( IOPMRequest * request );
	static void pmDriverCallout( IOService * from );
	static void pmTellAppWithResponse( OSObject * object, void * context );
	static void pmTellClientWithResponse( OSObject * object, void * context );
    static void pmTellCapabilityAppWithResponse ( OSObject * object, void * arg );
    static void pmTellCapabilityClientWithResponse( OSObject * object, void * arg );
	bool ackTimerTick( void );
	void addPowerChild1( IOPMRequest * request );
	void addPowerChild2( IOPMRequest * request );
	void addPowerChild3( IOPMRequest * request );
	void adjustPowerState( uint32_t clamp = 0 );
	void start_ack_timer( UInt32 value, UInt32 scale );
	void handlePMstop( IOPMRequest * request );
	void handleRegisterPowerDriver( IOPMRequest * request );
	bool handleAcknowledgePowerChange( IOPMRequest * request );
	void handlePowerDomainWillChangeTo( IOPMRequest * request );
	void handlePowerDomainDidChangeTo( IOPMRequest * request );
	void handleRequestPowerState( IOPMRequest * request );
	void handlePowerOverrideChanged( IOPMRequest * request );
	void handleActivityTickle( IOPMRequest * request );
	void handleInterestChanged( IOPMRequest * request );
    void handleSynchronizePowerTree( IOPMRequest * request );
	void submitPMRequest( IOPMRequest * request );
	void submitPMRequest( IOPMRequest ** request, IOItemCount count );
	void executePMRequest( IOPMRequest * request );
	bool servicePMRequest( IOPMRequest * request, IOPMWorkQueue * queue  );
	bool retirePMRequest(  IOPMRequest * request, IOPMWorkQueue * queue );
	bool servicePMRequestQueue( IOPMRequest * request, IOPMRequestQueue * queue );
	bool servicePMReplyQueue( IOPMRequest * request, IOPMRequestQueue * queue );
	bool servicePMFreeQueue( IOPMRequest * request, IOPMCompletionQueue * queue );
	bool notifyInterestedDrivers( void );
	void notifyInterestedDriversDone( void );
	bool notifyControllingDriver( void );
	void notifyControllingDriverDone( void );
	void driverSetPowerState( void );
	void driverInformPowerChange( void );
	bool isPMBlocked( IOPMRequest * request, int count );
	void notifyChildren( void );
	void notifyChildrenOrdered( void );
	void notifyChildrenDelayed( void );
    void cleanClientResponses ( bool logErrors );
	void updatePowerClient( const OSSymbol * client, uint32_t powerState );
	void removePowerClient( const OSSymbol * client );
	uint32_t getPowerStateForClient( const OSSymbol * client );
    IOReturn requestPowerState( const OSSymbol * client, uint32_t state );
    IOReturn requestDomainPower( IOPMPowerStateIndex ourPowerState, IOOptionBits options = 0 );
    void waitForPMDriverCall( IOService * target = 0 );
#endif 
};

#endif 
