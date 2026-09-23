

#ifndef _IOKIT_IOKITKEYSPRIVATE_H
#define _IOKIT_IOKITKEYSPRIVATE_H

#include <IOKit/IOKitKeys.h>

#define kIOConsoleLockedKey                     "IOConsoleLocked"               
#define kIOConsoleUsersKey                      "IOConsoleUsers"                
#define kIOMaximumMappedIOByteCountKey          "IOMaximumMappedIOByteCount"    

#define kIOConsoleSessionAuditIDKey             "kCGSSessionAuditIDKey"        

#define kIOConsoleSessionUserNameKey            "kCGSSessionUserNameKey"       
#define kIOConsoleSessionUIDKey                 "kCGSSessionUserIDKey"         
#define kIOConsoleSessionConsoleSetKey          "kCGSSessionConsoleSetKey"     
#define kIOConsoleSessionOnConsoleKey           "kCGSSessionOnConsoleKey"      
#define kIOConsoleSessionLoginDoneKey           "kCGSessionLoginDoneKey"       
#define kIOConsoleSessionSecureInputPIDKey      "kCGSSessionSecureInputPID"    
#define kIOConsoleSessionScreenLockedTimeKey    "CGSSessionScreenLockedTime"   

#define kIOConsoleUsersSeedKey                  "IOConsoleUsersSeed"           

#define kIOConsoleSecurityInterest		"IOConsoleSecurityInterest"

#define kIOClientPrivilegeConsoleUser           "console"
#define kIOClientPrivilegeSecureConsoleProcess  "secureprocess"
#define kIOClientPrivilegeConsoleSession        "consolesession"

typedef struct _IOUCProcessToken {
    void *  token;
    UInt32  pid;
} IOUCProcessToken;

#define kIOKernelHasSafeSleep        1

enum { kIOPrepareToPhys32 = 0x04 };

#define kIODirectionPrepareToPhys32 ((IODirection) kIOPrepareToPhys32)

#define kIOPlatformSleepActionKey                    "IOPlatformSleepAction"        
#define kIOPlatformWakeActionKey                     "IOPlatformWakeAction"        
#define kIOPlatformQuiesceActionKey                  "IOPlatformQuiesceAction"    
#define kIOPlatformActiveActionKey                   "IOPlatformActiveAction"    

#define kIOPlatformFunctionHandlerSet                "IOPlatformFunctionHandlerSet"
#if defined(__i386__) || defined(__x86_64__)
#define kIOPlatformFunctionHandlerMaxBusDelay        "IOPlatformFunctionHandlerMaxBusDelay"
#define kIOPlatformFunctionHandlerMaxInterruptDelay  "IOPlatformFunctionHandlerMaxInterruptDelay"
#endif 

#endif 
