

                                                                   

#ifndef _NETAT_APPLETALK_H_
#define _NETAT_APPLETALK_H_
#include <sys/appleapiopts.h>

#include <sys/types.h>
#include <sys/uio.h>

#ifdef __APPLE_API_OBSOLETE

typedef u_char ua_short[2];		
typedef u_char ua_long[4];		

typedef u_short at_net_al;		
typedef ua_short at_net_unal;		

typedef u_char	at_node;		
typedef u_char  at_socket;		

typedef at_net_unal at_net;	
struct atalk_addr {
	u_char	atalk_unused;
	at_net	atalk_net;
	at_node	atalk_node;
};

#define	UAS_ASSIGN(x,s)	*(unsigned short *) &(x[0]) = (unsigned short) (s)
#define	UAS_UAS(x,y)	*(unsigned short *) &(x[0]) = *(unsigned short *) &(y[0])
#define	UAS_VALUE(x)	(*(unsigned short *) &(x[0]))
#define	UAL_ASSIGN(x,l)	*(unsigned long *) &(x[0]) = (unsigned long) (l)
#define	UAL_UAL(x,y)	*(unsigned long *) &(x[0]) = *(unsigned long *) &(y[0])
#define	UAL_VALUE(x)	(*(unsigned long *) &(x[0]))

#define	UAS_ASSIGN_HTON(x,s)	*(unsigned short *) &(x[0]) = htons((unsigned short) (s))
#define	UAS_ASSIGN_NTOH(x,s)	*(unsigned short *) &(x[0]) = ntohs((unsigned short) (s))
#define	UAS_VALUE_HTON(x)		htons((*(unsigned short *) &(x[0])))
#define	UAS_VALUE_NTOH(x)		ntohs((*(unsigned short *) &(x[0])))
#define	UAL_ASSIGN_HTON(x,l)	*(unsigned long *) &(x[0]) = htonl((unsigned long) (l))
#define	UAL_ASSIGN_NTOH(x,l)	*(unsigned long *) &(x[0]) = ntohl((unsigned long) (l))
#define	UAL_VALUE_HTON(x)		htonl((*(unsigned long *) &(x[0])))
#define	UAL_VALUE_NTOH(x)		ntohl((*(unsigned long *) &(x[0])))

#define	NET_ASSIGN(x,s)		*(unsigned short *)&(x[0]) = htons((unsigned short)(s))
#define	NET_ASSIGN_NOSWAP(x,s)		*(unsigned short *)&(x[0]) = (unsigned short)(s)
#define	NET_NET(x, y)		*(unsigned short *)&(x[0]) = *(unsigned short *)&(y[0])
#define	NET_VALUE(x)		ntohs((*(unsigned short *) &(x[0])))
#define	NET_VALUE_NOSWAP(x)		(*(unsigned short *) &(x[0]))
#define ATALK_ASSIGN(a, net, node, unused ) \
  a.atalk_unused = unused; a.atalk_node = node; NET_ASSIGN(a.atalk_net, net)

#define NET_EQUAL(a, b)	(NET_VALUE(a) == NET_VALUE(b))
#define NET_NOTEQ(a, b)	(NET_VALUE(a) != NET_VALUE(b))
#define NET_EQUAL0(a)	(NET_VALUE(a) == 0)
#define NET_NOTEQ0(a)	(NET_VALUE(a) != 0)

typedef struct at_inet {
	u_short	net;			
	u_char	node;			
	u_char	socket;			
} at_inet_t;

typedef struct ddp_addr {
	at_inet_t	inet;
	u_short		ddptype;
} ddp_addr_t;

struct at_addr {
	u_short     s_net;		
	u_char      s_node;		
};

struct sockaddr_at {
	u_char  	sat_len;        
	u_char  	sat_family;     
	u_char  	sat_port;	
	struct at_addr 	sat_addr;	
	char		sat_zero[8];	
};

#define ATADDR_ANYNET	(u_short)0x0000
#define ATADDR_ANYNODE	(u_char)0x00
#define ATADDR_ANYPORT	(u_char)0x00

#define ATADDR_BCASTNODE (u_char)0xff	

#define valid_at_addr(addr) \
	((!(addr) || (addr)->net == 0xffff || (addr)->node == 0 || \
	  (addr)->socket == 0 || (addr)->socket == 0xff)? 0: 1)

#define ETHERTYPE_AT    0x809B          
#define ETHERTYPE_AARP  0x80F3          

#define DDP_RTMP          0x01
#define DDP_NBP           0x02
#define DDP_ATP           0x03
#define DDP_ECHO          0x04
#define DDP_RTMP_REQ      0x05
#define DDP_ZIP           0x06
#define DDP_ADSP          0x07

#define ATPROTO_NONE  	0		

#define ATPROTO_ATP	DDP_ATP		
#define ATPROTO_ADSP    DDP_ADSP	

#define ATPROTO_DDP	249		
#define ATPROTO_LAP   	250 		

#define ATPROTO_AURP  	251		
#define ATPROTO_ASP	252		
#define ATPROTO_AFP	253		

#define ATPROTO_RAW	255		

#define DDP_CHKSUM_ON	1	

#define DDP_HDRINCL	2	

#define DDP_GETSOCKNAME	3	
#define DDP_SLFSND_ON	4	

#define DDP_STRIPHDR	5	

typedef struct at_retry {
    short	interval;		
    short	retries;		
    u_char      backoff;                
} at_retry_t;

#define MAX_ZONES 50

#define NBP_NVE_STR_SIZE	32	
typedef struct at_nvestr {
	u_char		len;
	u_char		str[NBP_NVE_STR_SIZE];
} at_nvestr_t;

typedef struct at_entity {
	at_nvestr_t	object;
	at_nvestr_t	type;
	at_nvestr_t	zone;
} at_entity_t;

#define NBP_TUPLE_SIZE	((3*NBP_NVE_STR_SIZE)+3) 
			
typedef struct at_nbptuple {
	at_inet_t	enu_addr;
	u_char		enu_enum;
	at_entity_t 	enu_entity;
} at_nbptuple_t;

#define ATP_TRESP_MAX       8	

typedef	struct	at_resp {
	u_char	bitmap;				
	u_char	filler[3];			
	struct	iovec resp[ATP_TRESP_MAX];	
	long	userdata[ATP_TRESP_MAX];	
} at_resp_t;

typedef struct {
	int  maxlen; 
	int  len;    
	char *buf;   
} strbuf_t;

#define	IFID_HOME	1 		

#define	ATALK_VALUE(a)		((*(u_long *) &(a))&0x00ffffff)

#define VERSION_LENGTH		80	

typedef struct at_state {
	unsigned int	flags;		
} at_state_t;

#define AT_ST_STARTED		0x0001	
#define AT_ST_STARTING		0x0002	
#define AT_ST_MULTIHOME		0x0080	
#define AT_ST_ROUTER		0x0100	
#define AT_ST_IF_CHANGED	0x0200	

#define AT_ST_RT_CHANGED	0x0400  
#define AT_ST_ZT_CHANGED 	0x0800  
#define AT_ST_NBP_CHANGED	0x1000  

#ifdef KERNEL_PRIVATE
extern at_state_t at_state;		

#define ROUTING_MODE	(at_state.flags & AT_ST_ROUTER)
#define MULTIHOME_MODE	(at_state.flags & AT_ST_MULTIHOME)
#define MULTIPORT_MODE (ROUTING_MODE || MULTIHOME_MODE)
#endif 

#define AT_ADDR			0
#define ET_ADDR			1
#define AT_ADDR_NO_LOOP		2	

#endif 
#endif 
