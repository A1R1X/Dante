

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

extern	void DoTimerElem(TimerElemPtr);	

void InsertTimerElem(qhead, t, val)
    
    TimerElemPtr *qhead, t;
    int val;
{
    TimerElemPtr p;		
    TimerElemPtr n;		
		
    if (t->onQ) {
        

		return;
    }
    p = (TimerElemPtr)qhead;

    while ((n = p->link)) {
	if (val <= n->timer)	
	{
	    n->timer -= val;	
	    break;		
	}
	val -= n->timer;	
	p = n;
    }				
	
    

    t->onQ = 1;	
    p->link = t;		
    t->timer = val;		
    t->link = n;		
    
}

void RemoveTimerElem(qhead, t)	
    TimerElemPtr *qhead, t;
{
    TimerElemPtr p;		
    TimerElemPtr n;		
		
    if ( !t->onQ) {
        

		return;
    }
    p = (TimerElemPtr)qhead;

    while ((n = p->link))	
    {
	if (n == t)		
	{
	    if ((p->link = n->link)) 
	    {
		n->link->timer += t->timer; 
	    }
	    n->onQ = 0;		
	    break;
	}
	p = n;
    }				
	
}

void TimerQueueTick(qhead)	
    TimerElemPtr *qhead;
{
    TimerElemPtr p;		
    TimerElemPtr n;		
		
    p = (TimerElemPtr)qhead;
    if (p->link) {		
	p->link->timer--;	
	while ((n = p->link) && 
	       (n->timer == 0)) 
	{
		p->link = n->link;	
		n->onQ	= 0;

		DoTimerElem(n);

		p = (TimerElemPtr)qhead;
	}				
    }
}
