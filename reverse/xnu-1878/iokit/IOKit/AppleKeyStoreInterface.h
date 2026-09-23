

#ifndef _IOKIT_APPLEKEYSTOREINTERFACE_H
#define _IOKIT_APPLEKEYSTOREINTERFACE_H

#define AKS_MAX_KEY_SIZE    128 

struct aks_raw_key_t
{
    uint32_t  keybytecount;
    uint8_t   keybytes[AKS_MAX_KEY_SIZE];       
};

struct aks_volume_key_t
{
    uint32_t      algorithm;
    aks_raw_key_t key;    
};

#define AKS_PLATFORM_FUNCTION_GETKEY    "getKey"

#define PLATFORM_FUNCTION_GET_MEDIA_ENCRYPTION_KEY_UUID  "CSFDETargetVEKID"

#define AKS_SERVICE_PATH                "/IOResources/AppleKeyStore"

#endif 
