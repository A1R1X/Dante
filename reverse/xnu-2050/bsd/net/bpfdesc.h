

#ifndef _NET_BPFDESC_H_
#define _NET_BPFDESC_H_
#include <sys/appleapiopts.h>
#ifdef KERNEL_PRIVATE

#include <sys/select.h>
#include <kern/thread_call.h>

struct bpf_d {
	struct bpf_d	*bd_next;	
	

	caddr_t		bd_sbuf;	
	caddr_t		bd_hbuf;	
	caddr_t		bd_fbuf;	
	int 		bd_slen;	
	int 		bd_hlen;	

	int		bd_bufsize;	

	struct bpf_if  *bd_bif;		
	u_int32_t		bd_rtout;	
	struct bpf_insn *bd_filter; 	
	u_int32_t		bd_rcount;	
	u_int32_t		bd_dcount;	

	u_char		bd_promisc;	
	u_char		bd_state;	
	u_char		bd_immediate;	
	int		bd_async;	
	int		bd_sig;		
#ifdef __APPLE__
	pid_t		bd_sigio;
#else
	struct sigio *	bd_sigio;	
#endif

#if BSD < 199103
	u_char		bd_selcoll;	
	int		bd_timedout;
	struct proc *	bd_selproc;	
#else
	u_char		bd_pad;		
	struct selinfo	bd_sel;		
#endif
	int		bd_hdrcmplt;	
	int		bd_seesent;	
	int		bd_oflags;	
	thread_call_t bd_thread_call; 
#if CONFIG_MACF_NET
	struct label *	bd_label;	
#endif
	int		bd_traffic_class; 
	int		bd_extendedhdr;	
};

#define BPF_IDLE		0    
#define BPF_WAITING		1    
#define BPF_TIMED_OUT 	2	 
#define BPF_DRAINING	3	 

#define bpf_ready(bd)	((bd)->bd_hlen != 0 ||		\
			 (((bd)->bd_immediate || (bd)->bd_state == BPF_TIMED_OUT) && \
			  (bd)->bd_slen != 0))

struct bpf_if {
	struct bpf_if *bif_next;	
	struct bpf_d *bif_dlist;	
	u_int bif_dlt;			
	u_int bif_hdrlen;		
	u_int bif_exthdrlen;		
	struct ifnet *bif_ifp;		
	bpf_send_func	bif_send;
	bpf_tap_func	bif_tap;
};

#endif 
#endif
