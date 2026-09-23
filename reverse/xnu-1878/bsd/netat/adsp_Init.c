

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
#include <sys/time.h>

#include <netat/sysglue.h>
#include <netat/appletalk.h>
#include <netat/at_pcb.h>
#include <netat/debug.h>
#include <netat/adsp.h>
#include <netat/adsp_internal.h>

static void InitContinue(CCBPtr, struct adspcmd *);

static void InitContinue(sp, pb) 
    CCBPtr sp;
    struct adspcmd *pb;
{

    
    sp->localSocket = pb->socket; 

    

    qAddToEnd((struct qlink **)AT_ADSP_STREAMS, (struct qlink *)sp); 
    return;
}

int adspInit(sp, ap)		
    CCBPtr sp;
    struct adspcmd *ap;
{
    

    sp->badSeqMax = 3;		
				
    sp->probeInterval = 6 * 30;	
    sp->rtmtInterval = 6 * 5;	
    sp->sendBlocking = 16;
    sp->sendInterval = 6;
    sp->badSeqMax = 3;		
	
    sp->ProbeTimer.type	= kProbeTimerType;
    sp->FlushTimer.type = kFlushTimerType;
    sp->RetryTimer.type = kRetryTimerType;
    sp->AttnTimer.type	= kAttnTimerType;
    sp->ResetTimer.type = kResetTimerType;
	
    if (ap->csCode == dspInit) { 
	

	sp->rbuflen = RecvQSize;
	sp->rbuf_mb = 0;
	sp->sbuflen = SendQSize;
	sp->sbuf_mb = 0;
	sp->csbuf_mb = 0;

	

	
	sp->attn_mb = 0;
	sp->state = sClosed;    
		    
    } else {  
	
	
	sp->state = sListening;		      
    }      
    

    InitContinue(sp, ap);
    return(0);
}

#if 0

int AdspBad(ap)			
    struct adspcmd *ap;
{
	dPrintf(D_M_ADSP, D_L_ERROR, 
		("Hey! Do you have the right AuthToolbox?"));
	ap->ioResult = controlErr; 
	return EINVAL;
}

#endif
