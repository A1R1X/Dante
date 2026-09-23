

#ifndef _NETINET_TCP_H_
#define _NETINET_TCP_H_
#include <sys/appleapiopts.h>
#include <sys/_types.h>
#include <machine/endian.h>

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
typedef	__uint32_t tcp_seq;
typedef __uint32_t tcp_cc;		

#define tcp6_seq	tcp_seq	
#define tcp6hdr		tcphdr	

struct tcphdr {
	unsigned short	th_sport;	
	unsigned short	th_dport;	
	tcp_seq	th_seq;			
	tcp_seq	th_ack;			
#if __DARWIN_BYTE_ORDER == __DARWIN_LITTLE_ENDIAN
	unsigned int	th_x2:4,	
			th_off:4;	
#endif
#if __DARWIN_BYTE_ORDER == __DARWIN_BIG_ENDIAN
	unsigned int	th_off:4,	
			th_x2:4;	
#endif
	unsigned char	th_flags;
#define	TH_FIN	0x01
#define	TH_SYN	0x02
#define	TH_RST	0x04
#define	TH_PUSH	0x08
#define	TH_ACK	0x10
#define	TH_URG	0x20
#define	TH_ECE	0x40
#define	TH_CWR	0x80
#define	TH_FLAGS	(TH_FIN|TH_SYN|TH_RST|TH_ACK|TH_URG|TH_ECE|TH_CWR)

	unsigned short	th_win;		
	unsigned short	th_sum;		
	unsigned short	th_urp;		
};

#define	TCPOPT_EOL		0
#define	TCPOPT_NOP		1
#define	TCPOPT_MAXSEG		2
#define TCPOLEN_MAXSEG		4
#define TCPOPT_WINDOW		3
#define TCPOLEN_WINDOW		3
#define TCPOPT_SACK_PERMITTED	4		
#define TCPOLEN_SACK_PERMITTED	2
#define TCPOPT_SACK		5		
#define TCPOLEN_SACK		8		
#define TCPOPT_TIMESTAMP	8
#define TCPOLEN_TIMESTAMP	10
#define TCPOLEN_TSTAMP_APPA		(TCPOLEN_TIMESTAMP+2) 
#define TCPOPT_TSTAMP_HDR		\
    (TCPOPT_NOP<<24|TCPOPT_NOP<<16|TCPOPT_TIMESTAMP<<8|TCPOLEN_TIMESTAMP)

#define	MAX_TCPOPTLEN		40	

#define	TCPOPT_CC		11		
#define TCPOPT_CCNEW		12
#define TCPOPT_CCECHO		13
#define	   TCPOLEN_CC			6
#define	   TCPOLEN_CC_APPA		(TCPOLEN_CC+2)
#define	   TCPOPT_CC_HDR(ccopt)		\
    (TCPOPT_NOP<<24|TCPOPT_NOP<<16|(ccopt)<<8|TCPOLEN_CC)
#define	TCPOPT_SIGNATURE		19	
#define	   TCPOLEN_SIGNATURE		18

#define TCPOPT_SACK_PERMIT_HDR	\
(TCPOPT_NOP<<24|TCPOPT_NOP<<16|TCPOPT_SACK_PERMITTED<<8|TCPOLEN_SACK_PERMITTED)
#define	TCPOPT_SACK_HDR		(TCPOPT_NOP<<24|TCPOPT_NOP<<16|TCPOPT_SACK<<8)

#define	MAX_SACK_BLKS	6	
#define	TCP_MAX_SACK	3	

#define	TCP_MSS	512

#define	TCP_MINMSS 216

#define	TCP_MINMSSOVERLOAD 1000

#define	TCP6_MSS	1024

#define	TCP_MAXWIN	65535	
#define	TTCP_CLIENT_SND_WND	4096	

#define TCP_MAX_WINSHIFT	14	

#define TCP_MAXHLEN	(0xf<<2)	
#define TCP_MAXOLEN	(TCP_MAXHLEN - sizeof(struct tcphdr))
					
#endif 

#define	TCP_NODELAY             0x01    
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	TCP_MAXSEG              0x02    
#define TCP_NOPUSH              0x04    
#define TCP_NOOPT               0x08    
#define TCP_KEEPALIVE           0x10    
#define TCP_CONNECTIONTIMEOUT   0x20    
#define PERSIST_TIMEOUT		0x40	

#define TCP_RXT_CONNDROPTIME	0x80	

#define TCP_RXT_FINDROP	0x100	

#ifdef PRIVATE
#define	TCP_INFO		0x200	
#define TCP_NOTSENT_LOWAT	0x201	
#define TCP_MEASURE_SND_BW	0x202	
#define TCP_MEASURE_BW_BURST	0x203	
#define TCP_PEER_PID		0x204	

#pragma pack(4)

#define	TCPI_OPT_TIMESTAMPS	0x01
#define	TCPI_OPT_SACK		0x02
#define	TCPI_OPT_WSCALE		0x04
#define	TCPI_OPT_ECN		0x08

#define TCPI_FLAG_LOSSRECOVERY	0x01	

struct tcp_info {
	u_int8_t	tcpi_state;			
	u_int8_t	tcpi_options;		
	u_int8_t	tcpi_snd_wscale;	
	u_int8_t	tcpi_rcv_wscale;	

	u_int32_t	tcpi_flags;			

	u_int32_t	tcpi_rto;			
	u_int32_t	tcpi_snd_mss;		
	u_int32_t	tcpi_rcv_mss;		

	u_int32_t	tcpi_rttcur;		
	u_int32_t	tcpi_srtt;			
	u_int32_t	tcpi_rttvar;		

	u_int32_t	tcpi_snd_ssthresh;	
	u_int32_t	tcpi_snd_cwnd;		

	u_int32_t	tcpi_rcv_space;		

	u_int32_t	tcpi_snd_wnd;		
	u_int32_t	tcpi_snd_nxt;		
	u_int32_t	tcpi_rcv_nxt;		
	
	int32_t		tcpi_last_outif;	
	u_int32_t	tcpi_snd_sbbytes;	
	
	u_int64_t	tcpi_txbytes __attribute__((aligned(8)));
										
	u_int64_t	tcpi_txretransmitbytes __attribute__((aligned(8)));
										
	u_int64_t	tcpi_txunacked __attribute__((aligned(8)));
										
	u_int64_t	tcpi_rxbytes __attribute__((aligned(8)));
									
	u_int64_t	tcpi_rxduplicatebytes __attribute__((aligned(8)));
									
	u_int64_t	tcpi_snd_bw __attribute__((aligned(8)));		
};

struct tcp_measure_bw_burst {
	u_int32_t	min_burst_size; 
	u_int32_t	max_burst_size; 
};

struct info_tuple {
	u_int8_t	itpl_proto;
	union {
		struct sockaddr		_itpl_sa;
		struct sockaddr_in	_itpl_sin;
		struct sockaddr_in6	_itpl_sin6;
	} itpl_localaddr;
	union {
		struct sockaddr		_itpl_sa;
		struct sockaddr_in	_itpl_sin;
		struct sockaddr_in6	_itpl_sin6;
	} itpl_remoteaddr;
};

#define itpl_local_sa		itpl_localaddr._itpl_sa
#define itpl_local_sin 		itpl_localaddr._itpl_sin
#define itpl_local_sin6		itpl_localaddr._itpl_sin6
#define itpl_remote_sa 		itpl_remoteaddr._itpl_sa
#define itpl_remote_sin		itpl_remoteaddr._itpl_sin
#define itpl_remote_sin6	itpl_remoteaddr._itpl_sin6

#pragma pack()

#endif 
#endif 

#endif
