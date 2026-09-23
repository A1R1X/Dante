

#ifndef _ETHERDEFS_
#define _ETHERDEFS_
#include <sys/appleapiopts.h>
#if !defined(KERNEL) || defined(__APPLE_API_OBSOLETE)

#include <net/ethernet.h>
#warning net/etherdefs.h is obsolete! Use net/ethernet.h

#include	<netinet/if_ether.h>

#define NUM_EN_ADDR_BYTES	ETHER_ADDR_LEN

typedef struct ether_addr enet_addr_t;

typedef struct ether_header ether_header_t;

#define IFTYPE_ETHERNET "10MB Ethernet"

#define ETHERHDRSIZE	ETHER_HDR_LEN
#define ETHERMAXPACKET	ETHER_MAX_LEN
#define ETHERMINPACKET	ETHER_MIN_LEN
#define ETHERCRC	ETHER_CRC_LEN

#define EA_GROUP_BYTE	0
#define EA_GROUP_BIT	0x01

#endif 
#endif 
