

#ifndef _LIBKERN_KEXT_REQUEST_KEYS_H
#define _LIBKERN_KEXT_REQUEST_KEYS_H

#ifdef __cplusplus
extern "C" {
#endif 

#if PRAGMA_MARK

#pragma mark Top-Level Request Properties

#endif

#define kKextRequestPredicateKey                   "Kext Request Predicate"

#define kKextRequestArgumentsKey                   "Kext Request Arguments"

#if PRAGMA_MARK

#pragma mark Request Predicates - User-Space to Kernel

#endif

 

#define kKextRequestPredicateGetLoaded             "Get Loaded Kext Info"

#define kKextRequestPredicateGetKernelImage    "Get Kernel Image"

#define kKextRequestPredicateGetKernelLoadAddress  "Get Kernel Load Address"

#define kKextRequestPredicateGetAllLoadRequests    "Get All Load Requests"

 

#define kKextRequestPredicateGetKernelRequests     "Get Kernel Requests"

#define kKextRequestPredicateLoad                  "Load"

#define kKextRequestPredicateStart                 "Start"

#define kKextRequestPredicateStop                  "Stop"

#define kKextRequestPredicateUnload                "Unload"

#if PRAGMA_MARK

#pragma mark Requests Predicates - Kernel to User Space (kextd)

#endif

#define kKextRequestPredicateSendResource          "Send Resource"

 

#define kKextRequestPredicateRequestLoad           "Kext Load Request"

#define kKextRequestPredicateLoadNotification      "Kext Load Notification"

#define kKextRequestPredicateUnloadNotification    "Kext Unload Notification"

#define kKextRequestPredicateRequestPrelink        "Kext Prelinked Kernel Request"

#define kKextRequestPredicateRequestResource       "Kext Resource Request"

#define kKextRequestPredicateRequestKextdExit    "Kextd Exit"

#if PRAGMA_MARK

#pragma mark -
#pragma mark Generic Request Arguments

#endif

#define kKextRequestArgumentLoadRequestsKey        "Kext Load Requests"

#define kKextRequestArgumentBundleIdentifierKey    "CFBundleIdentifier"

#define kKextRequestArgumentInfoKeysKey          "Kext Request Info Keys"

#define kKextRequestArgumentResultKey              "Kext Request Result Code"

#define kKextRequestArgumentValueKey               "Value"

#define kKextRequestArgumentNameKey                "Name"

#define kKextRequestArgumentFileContentsKey        "File Contents"

#define kKextRequestArgumentDelayAutounloadKey         "Delay Autounload"

#if PRAGMA_MARK
#pragma mark Load Request Arguments
#endif

 

#define kKextRequestArgumentStartExcludeKey        "Start Exclude Level"

#define kKextRequestArgumentStartMatchingExcludeKey    "Start Matching Exclude Level"

#define kKextRequestArgumentPersonalityNamesKey        "Personality Names"

#if PRAGMA_MARK
#pragma mark Unload Request Arguments
#endif

#define kKextRequestArgumentTerminateIOServicesKey     "Terminate IOServices"

#if PRAGMA_MARK
#pragma mark Internal Tracking Properties
#endif

#define kKextRequestArgumentRequestTagKey              "Request Tag"

#define kKextRequestArgumentCallbackKey                "Request Callback"

#define kKextRequestArgumentContextKey                 "Context"

#define kKextRequestStaleKey                           "Request Stale"

#ifdef __cplusplus
};
#endif 

#endif 
