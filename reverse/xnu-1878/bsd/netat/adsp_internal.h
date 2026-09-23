

#ifndef _NETAT_ADSP_INTERNAL_H_
#define _NETAT_ADSP_INTERNAL_H_

#include <sys/types.h>

#ifdef __APPLE_API_OBSOLETE
#ifdef KERNEL_PRIVATE

typedef unsigned char		byte, *bytePtr;

#ifdef NOT_USED
typedef char			int8;
typedef short 			int16;
typedef int 			int32;
#endif

typedef unsigned char		boolean;

typedef unsigned short		word;

typedef unsigned int 		dword;

#define BYTE_AT(x)		(*((byte PTR)(x)))
#define WORD_AT(x)		(*((word PTR)(x)))
#define DWORD_AT(x)		(*((dword PTR)(x)))

#define high(x)			((byte)((x) >> 8))
#define low(x)			((byte)(x))
#define hlword(h, l)		(((byte)(l)) | (((byte)(h)) << 8))

#define netw(x)		x
#define netdw(x)	x

typedef struct
{
  at_net           network;       
  byte           nodeid;        
  byte           socket;        
} AddrBlk, *AddrBlkPtr;

typedef union
{
   at_inet_t     a;
} AddrUnion, *AddrUnionPtr;

#undef T_IDLE

#define	ocIntervalDefault	6
#define ocMaximumDefault	10
#define probeIntervalDefault	180

#define GT(x,y)  (((long)(x-y)) > (long) 0)
#define LT(x,y)  (((long)(x-y)) < (long) 0)
#define GTE(x,y) (((long)(x-y)) >= (long) 0)
#define LTE(x,y) (((long)(x-y)) <= (long) 0)
#define BETWEEN(x,y,z) (LTE(x,y) && LTE(y,z))

#define SysTicks()	lbolt

typedef struct timerelem {
    struct timerelem *link;
    short timer;
    char type;
    unsigned onQ:1;		
} TimerElem;

typedef TimerElem *TimerElemPtr;

typedef struct {
    Ptr	qLink;
    unsigned short qType;
    ProcPtr callAddr;
} LAPEventElem;

typedef LAPEventElem *LAPEventElemPtr;

#define AOpenTransition		0
#define	ACloseTransition	2
#define ANetworkTransition	5

typedef struct TNetworkTransition {
    Ptr	private;		
    ProcPtr netValidProc;	
} TNetworkTransition, *TPNetworkTransition;

typedef long (*NetworkTransitionProcPtr)(TPNetworkTransition nettrans, 
				   unsigned long thenet);

typedef struct ccb {
    

    struct ccb *ccbLink;	
    unsigned short state;	
    unsigned char userFlags;	
    unsigned char localSocket;	
    AddrUnion remoteAddress;	
    unsigned short attnCode;	
    unsigned short attnSize;	
    unsigned char *attnPtr;	
    unsigned short recvQPending; 
    
	
    struct adspcmd *opb;	
    struct adspcmd *spb;	
    struct adspcmd *sapb;	
    struct adspcmd *frpb;	
    struct adspcmd *rpb;	
	
    struct ccb *otccbLink;	
    int pid;		

    unsigned short remCID;	
    unsigned short locCID;	
    int sendSeq;		
    int firstRtmtSeq;		
    int sendWdwSeq;		
    int recvSeq;		
    int recvWdw;		
    int attnSendSeq;		
    int attnRecvSeq;		
    int maxSendSeq;		

    
    TimerElem ProbeTimer;	
    TimerElem FlushTimer;	
    TimerElem RetryTimer;	
    TimerElem AttnTimer;	
    TimerElem ResetTimer;	
	
    short openInterval;		
    short probeInterval;	
    short sendInterval;		
    short rtmtInterval;		

    short sendCtl;		
    short sendBlocking;		
    short openRetrys;		
    short rbuflen;		
    short sbuflen;		
    char pad;
    char lockFlag;
    char badSeqMax;		
    char badSeqCnt;		
    char useCheckSum;		
    char openState;		

    gbuf_t *rbuf_mb;		
    gbuf_t *crbuf_mb;
    gbuf_t *sbuf_mb;		
    gbuf_t *csbuf_mb;
    gbuf_t *attn_mb;		
    gbuf_t *deferred_mb;	
	
#ifdef NOT_USED
    char ioDone;		
#endif
    char probeCntr;		
    char pktSendMax;		
    char pktSendCnt;		
	
    int sendStamp;		
    int timerSeq;		
    short roundTrip;		
    short deviation;		
    
    unsigned sData:1;		
    unsigned waitingAck:1;	
    unsigned rData:1;		
    unsigned resentData:1;	
    unsigned sendDataAck:1;	
    unsigned sendAttnAck:1;	
    unsigned sendAttnData:1;	
    unsigned callSend:1;	
    unsigned rbufFull:1;	
    unsigned noXmitFlow:1;	

    unsigned secureCCB:1;	
    unsigned removing:1;	
    unsigned writeFlush:1;	

    unsigned delay:1;		

    ADSP_FRAME f;		
    ADSP_OPEN_DATA of;		
    gref_t *gref;			
    gbuf_t *sp_mp;
} CCB, *CCBPtr;

#define O_STATE_NOTHING		0	
#define O_STATE_LISTEN 		1	
#define O_STATE_OPENWAIT 	2 	

#define O_STATE_ESTABLISHED 	3	
#define O_STATE_OPEN		4	

#define B_CTL_PROBE		0x0001
#define B_CTL_OREQ		0x0002
#define B_CTL_OACK		0x0004
#define B_CTL_OREQACK		0x0008
#define B_CTL_ODENY		0x0010
#define B_CTL_CLOSE		0x0020
#define B_CTL_FRESET		0x0040
#define B_CTL_FRESETACK		0x0080
#define	B_CTL_RETRANSMIT	0x0100

#define kProbeTimerType offsetof(CCB, ProbeTimer)
#define kFlushTimerType offsetof(CCB, FlushTimer)
#define kRetryTimerType offsetof(CCB, RetryTimer)
#define kAttnTimerType offsetof(CCB, AttnTimer)
#define kResetTimerType offsetof(CCB, ResetTimer)

typedef struct {
    short len;			
    char flags;			
    char data[1];
} HDR, *HDRPtr;

#define	HDR_LEN	3		

#define F_GAP		0x03
#define F_EOM		0x04
#define F_WRAP		0x08
#define F_VALID		0x10
#define F_ENCRYPTED	0x20	
#define F_LAST		0x40	

#define sbufPtr(y) (&sp->sbuf[((y) < sp->sbuflen) ? (y) : ((y) - sp->sbuflen)])
#define rbufPtr(y) (&sp->rbuf[((y) < sp->rbuflen) ? (y) : ((y) - sp->rbuflen)])

void	CallUserRoutine(CCBPtr sp);	

		

void *qfind_b(void *qhead, word offset, word data);
void *qfind_w(void *qhead, word offset, word data);
void *qfind_p(void *qhead, word offset, void *ptr);
void *qfind_o(void *qhead, word offset, void *ptr);
void *qfind_m(CCBPtr qhead, void *match, ProcPtr compare_fnx);

void InsertTimerElem(TimerElemPtr *qhead, TimerElemPtr t, int val);
void RemoveTimerElem(TimerElemPtr *qhead, TimerElemPtr t);
void TimerQueueTick(TimerElemPtr *qhead);

typedef struct {
	void *ccbList;		

	TimerElemPtr slowTimers; 
	TimerElemPtr fastTimers; 

	unsigned short lastCID;		
	char inTimer;		
} GLOBAL;

extern GLOBAL adspGlobal;

#define AT_ADSP_STREAMS ((CCB **)&(adspGlobal.ccbList))

void CheckSend(CCBPtr);

struct qlink {
	struct qlink *qlinkp;
};

int qAddToEnd(struct qlink **, struct qlink *);

void adspioc_ack(int, gbuf_t *, gref_t *);
int CalcRecvWdw(CCBPtr);
int calcRecvQ(CCBPtr);
int CalcSendQFree(CCBPtr);
int adsp_sendddp(CCBPtr, gbuf_t *, int, AddrUnion *, int);
int CheckReadQueue(CCBPtr);
int CheckOkToClose(CCBPtr);

int RXData(CCBPtr, gbuf_t *, ADSP_FRAMEPtr, int);
int RXFResetAck(CCBPtr, ADSP_FRAMEPtr);
int RxClose(CCBPtr);
void CheckRecvSeq(CCBPtr, ADSP_FRAMEPtr);
int RXFReset(CCBPtr, ADSP_FRAMEPtr);
int RXAttention(CCBPtr, gbuf_t *, ADSP_FRAMEPtr, int);
CCBPtr FindSender(ADSP_FRAMEPtr, AddrUnion);
void DoClose(CCBPtr, int, int);
void completepb(CCBPtr, struct adspcmd *);
int adspReadAttention(CCBPtr, struct adspcmd *);
int adspMode(struct adspcmd *);
int CompleteQueue(struct adspcmd **, int);

void CleanupGlobals(void);
void InitGlobals(void);
void TimerStop(void);
void TimerTick(void);

void SndMsgUp(gref_t *, gbuf_t *);
int adspDeassignSocket(CCBPtr);
unsigned char adspAssignSocket(gref_t *gref, int);
int adspWriteHandler(gref_t *, gbuf_t *);
int adspReadHandler(gref_t *, gbuf_t *);

int adsp_wput(gref_t *gref, gbuf_t *m);
int adspRelease(gref_t *);
int adsp_close(gref_t *);
int adspAllocateCCB(gref_t *);

void NotifyUser(CCBPtr);
void UrgentUser(CCBPtr);

unsigned short NextCID(void);

#endif 
#endif 

#endif 
