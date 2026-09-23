

#ifndef _NET_IF_GIF_H_
#define _NET_IF_GIF_H_
#include <sys/appleapiopts.h>

#include <netinet/in.h>

#ifdef KERNEL_PRIVATE
struct encaptab;

struct gif_softc {
	ifnet_t			gif_if;	   
	struct sockaddr	*gif_psrc; 
	struct sockaddr	*gif_pdst; 
#ifdef __APPLE__
	protocol_family_t gif_proto; 
#endif
	union {
		struct route  gifscr_ro;    
#if INET6
		struct route_in6 gifscr_ro6; 
#endif
	} gifsc_gifscr;
	int		gif_flags;
	int		gif_called;
	const struct encaptab *encap_cookie4;
	const struct encaptab *encap_cookie6;
	TAILQ_ENTRY(gif_softc) gif_link; 
	bpf_tap_mode	tap_mode;
	bpf_packet_func tap_callback;
	char 	gif_ifname[IFNAMSIZ];
};

#define gif_ro gifsc_gifscr.gifscr_ro
#if INET6
#define gif_ro6 gifsc_gifscr.gifscr_ro6
#endif

#endif 

#define GIF_MTU		(1280)	
#define	GIF_MTU_MIN	(1280)	
#define	GIF_MTU_MAX	(8192)	

#endif 
