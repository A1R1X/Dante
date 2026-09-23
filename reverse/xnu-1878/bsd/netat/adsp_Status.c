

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
#include <netat/at_pcb.h>
#include <netat/adsp.h>
#include <netat/adsp_internal.h>

int calcSendQ(CCBPtr);

int CalcSendQFree(sp)		
    CCBPtr sp;
{
    int bytes;
    
    bytes = calcSendQ(sp);
    bytes = sp->sbuflen - bytes;

    if (bytes < 0)
	return 0;
    return bytes;
}

int
calcSendQ(sp)
    CCBPtr sp;
{
    register gbuf_t *mp;
    int bytes = 0;

    if (sp->sData) {		
	if ((mp = sp->sbuf_mb)) {
	    do {
		bytes += gbuf_msgsize(mp);
		mp = gbuf_next(mp);
	    } while (mp);
	}
	if ((mp = sp->csbuf_mb))
	    bytes += gbuf_msgsize(mp);
    }
    return bytes;
}

int adspStatus(sp, pb)	
    CCBPtr sp;
    register struct adspcmd *pb;
{
    short bytes;

    if (sp == 0) {
	pb->ioResult = errRefNum;
	return EINVAL;
    }
	
    pb->u.statusParams.ccbPtr 	= (TPCCB)sp;
	
    

		
    if (sp->sData) 
	bytes = calcSendQ(sp);
    else
	bytes = 0;
    pb->u.statusParams.sendQPending = bytes;
	
				
    pb->u.statusParams.sendQFree = CalcSendQFree(sp);
	
    

		
    if (sp->rData)
	bytes = calcRecvQ(sp);
    else
	bytes = 0;
    pb->u.statusParams.recvQPending = bytes;
	
				
    pb->u.statusParams.recvQFree = CalcRecvWdw(sp);

    pb->ioResult = 0;
    adspioc_ack(0, (gbuf_t *)pb->ioc, pb->gref);
    return 0;

}
