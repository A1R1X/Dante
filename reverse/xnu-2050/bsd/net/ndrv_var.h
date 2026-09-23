

#ifndef _NET_NDRV_VAR_H
#define _NET_NDRV_VAR_H
#ifdef PRIVATE

struct ndrv_multiaddr
{
    struct ndrv_multiaddr*	next;
    ifmultiaddr_t			ifma;
    struct sockaddr			addr;
};

struct ndrv_cb
{
	TAILQ_ENTRY(ndrv_cb)	nd_next;
	struct socket *nd_socket;	
	u_int32_t nd_signature;	
	struct sockaddr_ndrv *nd_faddr;
	struct sockaddr_ndrv *nd_laddr;
	struct sockproto nd_proto;	
	int nd_descrcnt;		
	TAILQ_HEAD(dlist, dlil_demux_desc) nd_dlist; 
	u_int32_t nd_dlist_cnt; 
	struct ifnet *nd_if; 
	u_int32_t nd_proto_family;
	u_int32_t nd_family;
	struct ndrv_multiaddr* nd_multiaddrs;
	short nd_unit;
};

#define	sotondrvcb(so)		((struct ndrv_cb *)(so)->so_pcb)
#define NDRV_SIGNATURE	0x4e445256 

#define NDRVSNDQ	 8192
#define NDRVRCVQ	 8192

#endif 
#endif	
