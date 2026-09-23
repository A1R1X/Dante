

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

int adspNewCID(sp, pb)		
    CCBPtr		sp;
    struct adspcmd *pb;
{
    if (sp == 0) {
	pb->ioResult = errRefNum;
	return EINVAL;
    }

    if (sp->state != sClosed) {	
	pb->ioResult = errState;
	return EINVAL;
    }

    

    sp->locCID = pb->u.newCIDParams.newcid = NextCID();

    pb->ioResult = 0;
    adspioc_ack(0, (gbuf_t *)pb->ioc, pb->gref);
    return 0;
}
