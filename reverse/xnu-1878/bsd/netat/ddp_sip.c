

#ifndef lint

#endif  

#include <sys/errno.h>
#include <sys/types.h>
#include <sys/param.h>
#include <machine/spl.h>
#include <sys/systm.h>
#include <sys/kernel.h>
#include <sys/proc.h>
#include <sys/filedesc.h>
#include <sys/fcntl.h>
#include <sys/mbuf.h>
#include <sys/ioctl.h>
#include <sys/malloc.h>
#include <sys/socket.h>
#include <sys/socketvar.h>

#include <net/if.h>

#include <netat/sysglue.h>  
#include <netat/appletalk.h>
#include <netat/ddp.h>
#include <netat/at_pcb.h>
#include <netat/at_var.h>
#include <netat/nbp.h>
#include <netat/atp.h>

#define	SIP_SYSINFO_CMD		1
#define	SIP_DATALINK_CMD	6

#define	SIP_GOOD_RESPONSE	0x1
#define	SIP_BAD_RESPONSE	0xff

#define	SIP_DRIVER_VERSION	0x0001
#define	SIP_RESPONDER_VERSION	0x0001

typedef	struct {
	u_char	response;
	u_char	unused;
	u_short	responder_version;
} sip_userbytes_t;

void sip_input(
     gbuf_t	*mp,
     __unused at_ifaddr_t	*ifID)
{
	

	register at_ddp_t	*ddp;
	register at_atp_t	*atp;
	register gbuf_t		*tmp;
	u_char		*resp;
	sip_userbytes_t	ubytes;

	ddp = (at_ddp_t *)gbuf_rptr(mp);

	
	if (ddp->type != DDP_ATP) {
		gbuf_freem(mp);
		return;
	}
	
	
	atp = (at_atp_t	*)ddp->data;
	
	switch(UAL_VALUE_NTOH(atp->user_bytes)) {
	case SIP_SYSINFO_CMD :
		

		if ((tmp = (gbuf_t *)ddp_growmsg(mp, 16)) == NULL) {
			
			gbuf_freem(mp);
			return;
		}
		if (tmp == mp) 
			
			resp = atp->data;
		else
			resp = (u_char *)gbuf_rptr(tmp);
		bzero(resp, 16);
		*(u_short *)resp = htons(SIP_DRIVER_VERSION);

		ubytes.response = SIP_GOOD_RESPONSE;
		ubytes.unused = 0;
		ubytes.responder_version = htons(SIP_RESPONDER_VERSION);
		break;
	case SIP_DATALINK_CMD :
		

		if ((tmp = (gbuf_t *)ddp_growmsg(mp, 4)) == NULL) {
			
			gbuf_freem(mp);
			return;
		}
		if (tmp == mp) 
			
			resp = atp->data;
		else
			resp = (u_char *)gbuf_rptr(tmp);
		bzero(resp, 16);
		*(u_short *)resp = htons(SIP_DRIVER_VERSION);

		ubytes.response = SIP_GOOD_RESPONSE;
		ubytes.unused = 0;
		ubytes.responder_version = htons(SIP_RESPONDER_VERSION);
		break;
	default :
		
		ubytes.response = SIP_BAD_RESPONSE;
		ubytes.unused = 0;
		ubytes.responder_version = htons(SIP_RESPONDER_VERSION);
	}

	NET_NET(ddp->dst_net, ddp->src_net);
	ddp->dst_node = ddp->src_node;
	ddp->dst_socket = ddp->src_socket;
	UAL_ASSIGN_HTON(atp->user_bytes, &ubytes);
	atp->cmd = ATP_CMD_TRESP;
	atp->eom = 1;
	atp->sts = 0;
	atp->bitmap = 0;

	(void)ddp_output(&mp, DDP_SOCKET_1st_DYNAMIC, FALSE);
	return;
} 
