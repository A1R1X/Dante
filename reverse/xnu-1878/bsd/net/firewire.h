

#ifndef _NET_FIREWIRE_H_
#define _NET_FIREWIRE_H_

#include <sys/appleapiopts.h>

#define	FIREWIRE_EUI64_LEN		8

#define	FIREWIRE_TYPE_LEN		2

#define	FIREWIRE_HDR_LEN		(FIREWIRE_EUI64_LEN*2+FIREWIRE_TYPE_LEN)

#define	FIREWIRE_MIN_LEN		64

#define	FIREWIRE_MAX_LEN		4096

#define	FIREWIRE_IS_VALID_LEN(foo)	\
	((foo) >= FIREWIRE_MIN_LEN && (foo) <= FIREWIRE_MAX_LEN)

struct	firewire_header {
	u_char	firewire_dhost[FIREWIRE_EUI64_LEN];
	u_char	firewire_shost[FIREWIRE_EUI64_LEN];
	u_short	firewire_type;		
};

struct	firewire_eui64 {
	u_char octet[FIREWIRE_EUI64_LEN];
};

struct firewire_address {
    u_char 	eui64[FIREWIRE_EUI64_LEN];
    u_char 	maxRec;
    u_char 	spd;
    u_int16_t 	unicastFifoHi;
    u_int32_t 	unicastFifoLo;
};

#define FIREWIRE_ADDR_LEN	16 	

#define FIREWIRE_MTU	(FIREWIRE_MAX_LEN - FIREWIRE_HDR_LEN)
#define	FIREWIRE_MIN	(FIREWIRE_MIN_LEN - FIREWIRE_HDR_LEN)

#endif 
