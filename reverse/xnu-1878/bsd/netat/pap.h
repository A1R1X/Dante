

                                                                   

#ifndef _NETAT_PAP_H_
#define _NETAT_PAP_H_
#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define  AT_PAP_DATA_SIZE	      512    
#define  AT_PAP_STATUS_SIZE	      255    
#define  PAP_TIMEOUT		      120

#define  AT_PAP_TYPE_OPEN_CONN        0x01   
#define  AT_PAP_TYPE_OPEN_CONN_REPLY  0x02   
#define  AT_PAP_TYPE_SEND_DATA        0x03   
#define  AT_PAP_TYPE_DATA             0x04   
#define  AT_PAP_TYPE_TICKLE           0x05   
#define  AT_PAP_TYPE_CLOSE_CONN       0x06   
#define  AT_PAP_TYPE_CLOSE_CONN_REPLY 0x07   
#define  AT_PAP_TYPE_SEND_STATUS      0x08   
#define  AT_PAP_TYPE_SEND_STS_REPLY   0x09   
#define  AT_PAP_TYPE_READ_LW	      0x0A   

typedef struct {
        u_char     at_pap_connection_id;
        u_char	   at_pap_type;
        u_char     at_pap_sequence_number[2];
        u_char	   at_pap_responding_socket;
        u_char     at_pap_flow_quantum;
        u_char     at_pap_wait_time_or_result[2];
        u_char     at_pap_buffer[AT_PAP_DATA_SIZE];
} at_pap;

#define	AT_PAP_SETHDR		(('~'<<8)|0)
#define	AT_PAP_READ		(('~'<<8)|1)
#define	AT_PAP_WRITE		(('~'<<8)|2)
#define	AT_PAP_WRITE_EOF	(('~'<<8)|3)
#define	AT_PAP_WRITE_FLUSH	(('~'<<8)|4)
#define	AT_PAP_READ_IGNORE	(('~'<<8)|5)
#define	AT_PAPD_SET_STATUS	(('~'<<8)|40)
#define	AT_PAPD_GET_NEXT_JOB	(('~'<<8)|41)

extern	char	at_pap_status[];
extern  char   *pap_status ();

#define	NPAPSERVERS	10	
#define	NPAPSESSIONS	40	

#define AT_PAP_HDR_SIZE	(DDP_X_HDR_SIZE + ATP_HDR_SIZE)

#define	 ATP_DDP_HDR(c)	((at_ddp_t *)(c))

#define PAP_SOCKERR 	"Unable to open PAP socket"
#define P_NOEXIST 	"Printer not found"
#define P_UNREACH	"Unable to establish PAP session"

struct pap_state {
	u_char pap_inuse;	
	u_char pap_tickle; 	
	u_char pap_request; 	
	u_char pap_eof;		
	u_char pap_eof_sent; 	
	u_char pap_sent; 	

	u_char pap_error; 	
	u_char pap_timer; 	
	u_char pap_closing; 	
	u_char pap_request_count; 
	u_char pap_req_timer; 	
	u_char pap_ending; 	
	u_char pap_read_ignore; 

	u_char pap_req_socket;
	at_inet_t pap_to;
	int pap_flow;

	u_short pap_send_count; 

	u_short pap_rcv_count; 	

	u_short pap_tid; 	
	u_char  pap_connID; 	

 	int pap_ignore_id;	
	int pap_tickle_id;	
};

#endif 
#endif 
