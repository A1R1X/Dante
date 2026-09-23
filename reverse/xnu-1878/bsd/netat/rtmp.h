

#ifndef _NETAT_RTMP_H_
#define _NETAT_RTMP_H_
#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define RTMP_REQ_FUNC1		0x01	
#define RTMP_REQ_FUNC2		0x02	
#define RTMP_REQ_FUNC3		0x03	

#define RTMP_ROUTER_AGE		50	

typedef struct {
        at_net  	at_rtmp_this_net;
        u_char      	at_rtmp_id_length;
        u_char      	at_rtmp_id[1];
} at_rtmp;

#define RTMP_TUPLE_SIZE		3

#define RTMP_RANGE_FLAG 0x80
#define RTMP_DISTANCE   0x0f

typedef struct {
	at_net		at_rtmp_net;
	unsigned char	at_rtmp_data;
} at_rtmp_tuple;

#ifdef KERNEL_PRIVATE

void rtmp_purge(at_ifaddr_t *);
void rtmp_shutdown(void);
void rtmp_input (gbuf_t *, at_ifaddr_t *);
void RouterError(short, short);
void rtmp_init(void);
int zip_control (at_ifaddr_t *, int);
void routershutdown(void);
void trackrouter_rem_if(at_ifaddr_t *);
char	upshift8(char);
void ZIPwakeup(at_ifaddr_t *, int);

int elap_dataput(gbuf_t *, at_ifaddr_t *, u_char, char *);

#endif 

#endif 
#endif 
