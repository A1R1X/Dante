

#include <net/dlil.h>

#ifndef _NET_NDRV_H
#define _NET_NDRV_H
#include <sys/appleapiopts.h>

struct sockaddr_ndrv
{
    unsigned char snd_len;
	unsigned char snd_family;
	unsigned char snd_name[IFNAMSIZ]; 
};

#define NDRV_DEMUXTYPE_ETHERTYPE	4
#define	NDRV_DEMUXTYPE_SAP			5
#define NDRV_DEMUXTYPE_SNAP			6

#define	NDRVPROTO_NDRV				0

struct ndrv_demux_desc
{
    u_int16_t	type;
    u_int16_t	length;
    union
    {
        u_int16_t	ether_type;
        u_int8_t	sap[3];
        u_int8_t	snap[5];
        u_int8_t	other[28];
    } data;
};

#define NDRV_PROTOCOL_DESC_VERS	1

struct ndrv_protocol_desc
{
    u_int32_t				version;
    u_int32_t				protocol_family;
    u_int32_t				demux_count;
    struct ndrv_demux_desc		*demux_list;
};

#ifdef KERNEL_PRIVATE

struct ndrv_protocol_desc64 {
    u_int32_t				version;
    u_int32_t				protocol_family;
    u_int32_t				demux_count;
    user64_addr_t			demux_list __attribute__((aligned(8)));
};

struct ndrv_protocol_desc32 {
    u_int32_t				version;
    u_int32_t				protocol_family;
    u_int32_t				demux_count;
    user32_addr_t			demux_list;
};
#endif 

#define SOL_NDRVPROTO		NDRVPROTO_NDRV	
#define NDRV_DELDMXSPEC		0x02			
#define NDRV_SETDMXSPEC		0x04			
#define	NDRV_ADDMULTICAST	0x05			
#define NDRV_DELMULTICAST	0x06			

#define NDRV_DMUX_MAX_DESCR	1024
 

#define NRDV_MULTICAST_ADDRS_PER_SOCK 1	

#endif	
