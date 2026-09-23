

#ifndef _ALTQ_ALTQ_H_
#define	_ALTQ_ALTQ_H_

#ifdef PRIVATE
#include <net/pktsched/pktsched.h>

#define	ALTQT_NONE	PKTSCHEDT_NONE	
#define	ALTQT_CBQ	PKTSCHEDT_CBQ	
#define	ALTQT_HFSC	PKTSCHEDT_HFSC	
#define	ALTQT_PRIQ	PKTSCHEDT_PRIQ	
#define ALTQT_FAIRQ	PKTSCHEDT_FAIRQ	
#define ALTQT_QFQ	PKTSCHEDT_QFQ	
#define	ALTQT_MAX	PKTSCHEDT_MAX	
#endif 
#ifdef BSD_KERNEL_PRIVATE
#include <net/altq/altq_var.h>
#endif 
#endif 
