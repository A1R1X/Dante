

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
#include <netat/debug.h>
#include <netat/adsp.h>
#include <netat/adsp_internal.h>

int adspOptions(sp, pb)	
    CCBPtr		sp;
    struct adspcmd *pb;
{
    if (sp == 0) {
	pb->ioResult = errRefNum; 
	return EINVAL;
    }
	
    if (pb->u.optionParams.sendBlocking)
	sp->sendBlocking = pb->u.optionParams.sendBlocking;

    if (pb->u.optionParams.sendTimer)
	sp->sendInterval = pb->u.optionParams.sendTimer;

    
    

    if (pb->u.optionParams.rtmtTimer)
    	sp->delay = pb->u.optionParams.rtmtTimer;
    KERNEL_DEBUG(DBG_ADSP_MISC, 0, sp, sp->delay, pb, pb->u.optionParams.rtmtTimer);

    if (pb->u.optionParams.badSeqMax)
	sp->badSeqMax = pb->u.optionParams.badSeqMax;

    sp->useCheckSum = pb->u.optionParams.useCheckSum;
    if (pb->u.optionParams.newPID)
    	sp->pid = pb->u.optionParams.newPID;
    pb->ioResult = 0;
    adspioc_ack(0, (gbuf_t *)pb->ioc, pb->gref);
    return 0;

}
