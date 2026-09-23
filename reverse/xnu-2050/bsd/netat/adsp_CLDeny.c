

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
#include <sys/socket.h>

#include <netat/sysglue.h>
#include <netat/appletalk.h>
#include <netat/ddp.h>
#include <netat/at_pcb.h>
#include <netat/debug.h>
#include <netat/adsp.h>
#include <netat/adsp_internal.h>

int adspCLDeny(struct adspcmd *pb, CCBPtr sp)
{
    gbuf_t *mp;
    ADSP_FRAMEPtr adspp;
    ADSP_OPEN_DATAPtr adspop;
	
    if (sp == 0) {
	pb->ioResult = errRefNum;
	return EINVAL;
    }
    mp = gbuf_alloc(AT_WR_OFFSET + DDPL_FRAME_LEN + ADSP_FRAME_LEN + ADSP_OPEN_FRAME_LEN,
		PRI_LO);
    gbuf_rinc(mp,AT_WR_OFFSET);
    gbuf_wset(mp,DDPL_FRAME_LEN);
    adspp = (ADSP_FRAMEPtr)gbuf_wptr(mp);
    gbuf_winc(mp,ADSP_FRAME_LEN);
    bzero((caddr_t) gbuf_rptr(mp),DDPL_FRAME_LEN + ADSP_FRAME_LEN + ADSP_OPEN_FRAME_LEN);
    adspp->descriptor = ADSP_CONTROL_BIT | ADSP_CTL_ODENY;
    adspop = (ADSP_OPEN_DATAPtr)gbuf_wptr(mp);
    gbuf_winc(mp,ADSP_OPEN_FRAME_LEN);
    UAS_ASSIGN_HTON(adspop->dstCID, pb->u.openParams.remoteCID);
    UAS_ASSIGN_HTON(adspop->version, 0x100);
    adsp_sendddp(sp, mp, 
		 DDPL_FRAME_LEN + ADSP_FRAME_LEN + ADSP_OPEN_FRAME_LEN, 
		 (AddrUnion *)&pb->u.openParams.remoteAddress, DDP_ADSP);
    adspioc_ack(0, (gbuf_t *)pb->ioc, pb->gref);
    return 0;
}
