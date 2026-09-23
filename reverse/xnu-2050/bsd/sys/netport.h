

#ifndef	_SYS_NETPORT_H_
#define _SYS_NETPORT_H_

typedef uint32_t	netaddr_t;

typedef struct {
    long	np_uid_high;
    long	np_uid_low;
} np_uid_t;

typedef struct {
    netaddr_t	np_receiver;
    netaddr_t	np_owner;
    np_uid_t	np_puid;
    np_uid_t	np_sid;
} network_port_t;

#endif	

