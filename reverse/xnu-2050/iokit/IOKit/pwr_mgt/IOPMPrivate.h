

#ifndef _IOKIT_IOPMPRIVATE_H
#define _IOKIT_IOPMPRIVATE_H

#include <IOKit/pwr_mgt/IOPM.h>

#pragma mark PM Timeline Logging

#define kIOPMTimelineDictionaryKey              "PMTimelineLogging"

#define kIOPMTimelineEnabledKey                 "TimelineEnabled"

#define kIOPMTimelineSystemNumberTrackedKey     "TimelineSystemEventsTracked"

#define kIOPMTimelineSystemBufferSizeKey        "TimelineSystemBufferSize"

#define kIOPMEventTypeIntermediateFlag              0x10000000

enum {
	kIOPMEventTypeUndefined                     = 0,

    

    kIOPMEventTypeSetPowerStateImmediate        = 1001,
    kIOPMEventTypeSetPowerStateDelayed          = 1002,
    kIOPMEventTypePSWillChangeTo                = 1003,
    kIOPMEventTypePSDidChangeTo                 = 1004,
    kIOPMEventTypeAppResponse                   = 1005,

    

	kIOPMEventTypeSleep                         = 2001,
	kIOPMEventTypeSleepDone                     = 2002,
	kIOPMEventTypeWake                          = 3001,
	kIOPMEventTypeWakeDone                      = 3002,
	kIOPMEventTypeDoze                          = 4001,
	kIOPMEventTypeDozeDone                      = 4002,
	kIOPMEventTypeLiteWakeUp                    = 5001,
	kIOPMEventTypeLiteWakeUpDone                = 5002,
	kIOPMEventTypeLiteWakeDown                  = 5003,
	kIOPMEventTypeLiteWakeDownDone              = 5004,
	kIOPMEventTypeUUIDSet                       = 6001,
	kIOPMEventTypeUUIDClear                     = 6002,

    

    kIOPMEventTypeAppNotificationsFinished      = 501 | kIOPMEventTypeIntermediateFlag,
    kIOPMEventTypeDriverNotificationsFinished   = 502 | kIOPMEventTypeIntermediateFlag,
    kIOPMEventTypeCalTimeChange                 = 503 | kIOPMEventTypeIntermediateFlag
};

enum {
    kIOPMSleepReasonClamshell                   = 101,
    kIOPMSleepReasonPowerButton                 = 102,
    kIOPMSleepReasonSoftware                    = 103,
    kIOPMSleepReasonOSSwitchHibernate           = 104,
    kIOPMSleepReasonIdle                        = 105,
    kIOPMSleepReasonLowPower                    = 106,
    kIOPMSleepReasonThermalEmergency            = 107,
    kIOPMSleepReasonMaintenance                 = 108,
    kIOPMSleepReasonSleepServiceExit            = 109,
    kIOPMSleepReasonDarkWakeThermalEmergency    = 110
};

#define kIOPMClamshellSleepKey                      "Clamshell Sleep"
#define kIOPMPowerButtonSleepKey                    "Power Button Sleep"
#define kIOPMSoftwareSleepKey                       "Software Sleep"
#define kIOPMOSSwitchHibernationKey                 "OS Switch Sleep"
#define kIOPMIdleSleepKey                           "Idle Sleep"
#define kIOPMLowPowerSleepKey                       "Low Power Sleep"
#define kIOPMThermalEmergencySleepKey               "Thermal Emergency Sleep"
#define kIOPMSleepServiceExitKey                    "Sleep Service Back to Sleep"
#define kIOPMDarkWakeThermalEmergencyKey            "Dark Wake Thermal Emergency"

enum {
    kIOPMMaxSystemEventsTracked = 25000,
    kIOPMDefaultSystemEventsTracked = 1000,
    kMaxPMStringLength = 40,
};

typedef struct {
    union {
        
        char        ownerName[kMaxPMStringLength];
        
        char        uuid[kMaxPMStringLength];
    };

    
    char        interestName[kMaxPMStringLength];
    
    
    
    
    uint64_t    timestamp;

    union {
        
        
        uint64_t    ownerDisambiguateID;
        
        uint64_t    eventReason;
    };
    
    
    
    
    uint32_t    eventType;

    
    uint32_t    eventResult;

    
    uint32_t    elapsedTimeUS;

    
    uint8_t     oldState;
    uint8_t     newState;
} IOPMSystemEventRecord;

typedef struct {
	uint32_t	sizeBytes;
	uint32_t    sizeEntries;
	uint32_t    index;
} IOPMTraceBufferHeader;

enum {
    kPMRootDomainMapTraceBuffer = 1
};

#pragma mark Stray Bitfields

enum {
    kIOPMSetValue                   = (1<<16),
    
    kIOPMSetDesktopMode             = (1<<17),
    
    kIOPMSetACAdaptorConnected      = (1<<18)
};

#define kIOPMSleepServiceScheduleImmediate     "SleepServiceImmediate"

#define kIOPMSettingSleepServiceWakeCalendarKey     "SleepServiceWakeCalendarKey"

enum {
    kPMCalendarTypeMaintenance = 1,
    kPMCalendarTypeSleepService = 2
};

#define kIOPMStateConsoleShutdown   "ConsoleShutdown"

enum {

    kIOPMStateConsoleShutdownNone   = 1,

    kIOPMStateConsoleShutdownPossible = 2,

    kIOPMStateConsoleShutdownUnderway = 3,

    kIOPMStateConsoleShutdownCertain = 4
};

#define kIOPMSettingSilentRunningKey    "SilentRunning"
#define kIOPMFeatureSilentRunningKey    kIOPMSettingSilentRunningKey

enum {
    kIOPMSilentRunningModeOn = 0x00000001
};

enum {
    kIOPMStatsHibernateImageWrite         = 1,
    kIOPMStatsHibernateImageRead,
    kIOPMStatsDriversNotify,
    kIOPMStatsApplicationNotify,
    kIOPMStatsLateDriverAcknowledge,
    kIOPMStatsLateAppAcknowledge,
    
    
    
    
    
    kIOPMStatsEventStartFlag              = (1 << 24),
    kIOPMStatsEventStopFlag               = (1 << 25)
};

#define kIOPMSleepStatisticsKey                 "SleepStatistics"
#define kIOPMSleepStatisticsAppsKey             "AppStatistics"

#define kIOPMStatsNameKey                       "Name"
#define kIOPMStatsPIDKey                        "Pid"
#define kIOPMStatsTimeMSKey                     "TimeMS"
#define kIOPMStatsApplicationResponseTypeKey    "ResponseType"
#define kIOPMStatsMessageTypeKey                "MessageType"
 

#define kIOPMStatsResponseTimedOut      "ResponseTimedOut"
#define kIOPMStatsResponseCancel        "ResponseCancel"
#define kIOPMStatsResponseSlow          "ResponseSlow"

struct PMStatsBounds{
    uint64_t start;
    uint64_t stop;
};
typedef struct {
    
    struct PMStatsBounds    hibWrite;
    struct PMStatsBounds    hibRead;

} PMStatsStruct;

enum {

    kIOPMTracePointSystemUp                     = 0,

    kIOPMTracePointSleepStarted                 = 0x10,

    kIOPMTracePointSleepApplications            = 0x11,

    kIOPMTracePointSleepPriorityClients         = 0x12,
    

    kIOPMTracePointSleepWillChangeInterests     = 0x13,

    kIOPMTracePointSleepPowerPlaneDrivers       = 0x14,
    

    kIOPMTracePointSleepDidChangeInterests      = 0x15,

    kIOPMTracePointSleepCapabilityClients       = 0x16,

    kIOPMTracePointSleepPlatformActions         = 0x17,

    kIOPMTracePointSleepCPUs                    = 0x18,

    kIOPMTracePointSleepPlatformDriver          = 0x19,

    kIOPMTracePointHibernate                    = 0x1a,

    kIOPMTracePointSystemSleep                  = 0x1f,

    kIOPMTracePointWakePlatformDriver           = 0x21,

    kIOPMTracePointWakePlatformActions          = 0x22,

    kIOPMTracePointWakeCPUs                     = 0x23,

    kIOPMTracePointWakeWillPowerOnClients       = 0x24,

    kIOPMTracePointWakeWillChangeInterests      = 0x25,

    kIOPMTracePointWakeDidChangeInterests       = 0x26,

    kIOPMTracePointWakePowerPlaneDrivers        = 0x27,

    kIOPMTracePointWakeCapabilityClients        = 0x28,

    kIOPMTracePointWakeApplications             = 0x29,

    kIOPMTracePointSystemLoginwindowPhase       = 0x30,

    kIOPMTracePointDarkWakeEntry                = 0x31,

    kIOPMTracePointDarkWakeExit                 = 0x32
};

#define kIOPMLoginWindowSecurityDebugKey        "LoginWindowSecurity"

#define kIOPMDynamicStoreSleepFailureKey        "SleepFailure"

#define kIOPMSleepWakeFailureKey            "PMFailurePhase"
#define kIOPMSleepWakeFailureCodeKey        "PMStatusCode"
#define kIOPMSleepWakeFailureLoginKey       "LWFailurePhase"
#define kIOPMSleepWakeFailureUUIDKey        "UUID"
#define kIOPMSleepWakeFailureDateKey        "Date"

#define kIOPMFeatureAutoPowerOffKey         "AutoPowerOff"

#define kIOPMAutoPowerOffEnabledKey         "AutoPowerOff Enabled"

#define kIOPMAutoPowerOffDelayKey           "AutoPowerOff Delay"

#define kIOPMAutoPowerOffTimerKey           "AutoPowerOff Timer"

#define kIOPMUserWakeAlarmScheduledKey      "UserWakeAlarmScheduled"

#define kIOPMDeepIdleSupportedKey           "IOPMDeepIdleSupported"

#define kIOPMSystemSleepPolicySignature     0x54504c53
#define kIOPMSystemSleepPolicyVersion       2

#define kIOPMSystemSleepTypeKey             "IOPMSystemSleepType"

struct IOPMSystemSleepPolicyVariables
{
    uint32_t    signature;                  
    uint32_t    version;                    

    uint64_t    currentCapability;          
    uint64_t    highestCapability;          

    uint64_t    sleepFactors;               
    uint32_t    sleepReason;                
    uint32_t    sleepPhase;                 
    uint32_t    hibernateMode;              

    uint32_t    standbyDelay;               
    uint32_t    poweroffDelay;              
    uint32_t    scheduledAlarms;            
    uint32_t    poweroffTimer;              

    uint32_t    reserved[49];               
};

enum {
    kIOPMAlarmBitDebugWake                  = 0x01,
    kIOPMAlarmBitCalendarWake               = 0x02,
    kIOPMAlarmBitMaintenanceWake            = 0x04,
    kIOPMAlarmBitSleepServiceWake           = 0x08
};

enum {
    kIOPMSleepPhase0 = 0,
    kIOPMSleepPhase1,
    kIOPMSleepPhase2
};

enum {
    kIOPMSleepFactorSleepTimerWake          = 0x00000001ULL,
    kIOPMSleepFactorLidOpen                 = 0x00000002ULL,
    kIOPMSleepFactorACPower                 = 0x00000004ULL,
    kIOPMSleepFactorBatteryLow              = 0x00000008ULL,
    kIOPMSleepFactorStandbyNoDelay          = 0x00000010ULL,
    kIOPMSleepFactorStandbyForced           = 0x00000020ULL,
    kIOPMSleepFactorStandbyDisabled         = 0x00000040ULL,
    kIOPMSleepFactorUSBExternalDevice       = 0x00000080ULL,
    kIOPMSleepFactorBluetoothHIDDevice      = 0x00000100ULL,
    kIOPMSleepFactorExternalMediaMounted    = 0x00000200ULL,
    kIOPMSleepFactorThunderboltDevice       = 0x00000400ULL,
    kIOPMSleepFactorRTCAlarmScheduled       = 0x00000800ULL,
    kIOPMSleepFactorMagicPacketWakeEnabled  = 0x00001000ULL,
    kIOPMSleepFactorHibernateForced         = 0x00010000ULL,
    kIOPMSleepFactorAutoPowerOffDisabled    = 0x00020000ULL,
    kIOPMSleepFactorAutoPowerOffForced      = 0x00040000ULL,
    kIOPMSleepFactorExternalDisplay         = 0x00080000ULL
};

enum {
    kIOPMSleepTypeInvalid                   = 0,
    kIOPMSleepTypeAbortedSleep              = 1,
    kIOPMSleepTypeNormalSleep               = 2,
    kIOPMSleepTypeSafeSleep                 = 3,
    kIOPMSleepTypeHibernate                 = 4,
    kIOPMSleepTypeStandby                   = 5,
    kIOPMSleepTypePowerOff                  = 6,
    kIOPMSleepTypeDeepIdle                  = 7,
    kIOPMSleepTypeLast                      = 8
};

enum {
    kIOPMSleepFlagDisableHibernateAbort     = 0x00000001,
    kIOPMSleepFlagDisableUSBWakeEvents      = 0x00000002,
    kIOPMSleepFlagDisableBatlowAssertion    = 0x00000004
};

enum {
    kIOPMWakeEventLidOpen                   = 0x00000001,
    kIOPMWakeEventLidClose                  = 0x00000002,
    kIOPMWakeEventACAttach                  = 0x00000004,
    kIOPMWakeEventACDetach                  = 0x00000008,
    kIOPMWakeEventCDInsert                  = 0x00000010,
    kIOPMWakeEventCDEject                   = 0x00000020,
    kIOPMWakeEventHPDAttach                 = 0x00000040,
    kIOPMWakeEventHPDDetach                 = 0x00000080,
    kIOPMWakeEventPowerButton               = 0x00000100,
    kIOPMWakeEventG3PowerOn                 = 0x00000200,
    kIOPMWakeEventUserPME                   = 0x00000400,
    kIOPMWakeEventSleepTimer                = 0x00000800,
    kIOPMWakeEventBatteryLow                = 0x00001000,
    kIOPMWakeEventDarkPME                   = 0x00002000
};

#define kIOPMSystemSleepParametersKey       "IOPMSystemSleepParameters"
#define kIOPMSystemSleepParametersVersion   2

struct IOPMSystemSleepParameters
{
    uint16_t    version;
    uint16_t    reserved1;
    uint32_t    sleepType;
    uint32_t    sleepFlags;
    uint32_t    ecWakeEvents;
    uint32_t    ecWakeTimer;
    uint32_t    ecPoweroffTimer;
    uint32_t    reserved2[10];
} __attribute__((packed));

#if defined(KERNEL) && defined(__cplusplus)

#define kIOPMInstallSystemSleepPolicyHandlerKey	\
        "IOPMInstallSystemSleepPolicyHandler"

typedef IOReturn (*IOPMSystemSleepPolicyHandler)(
        void * target,
        const IOPMSystemSleepPolicyVariables * vars,
        IOPMSystemSleepParameters * params );

#endif 

#endif 
