

#ifndef _NET_IF_DL_H_
#define _NET_IF_DL_H_
#include <sys/appleapiopts.h>

struct sockaddr_dl {
	u_char	sdl_len;	
	u_char	sdl_family;	
	u_short	sdl_index;	
	u_char	sdl_type;	
	u_char	sdl_nlen;	
	u_char	sdl_alen;	
	u_char	sdl_slen;	
	char	sdl_data[12];	

#ifndef __APPLE__
	
	u_short	sdl_rcf;	
	u_short	sdl_route[16];	
#endif
};

#define LLADDR(s) ((caddr_t)((s)->sdl_data + (s)->sdl_nlen))
#ifdef KERNEL_PRIVATE
#define CONST_LLADDR(s) ((const u_char*)((s)->sdl_data + (s)->sdl_nlen))
#endif

#ifdef BSD_KERNEL_PRIVATE
#define SDL(s) ((struct sockaddr_dl *)(void *)s)
#endif

#ifndef KERNEL

#include <sys/cdefs.h>

__BEGIN_DECLS
void	link_addr(const char *, struct sockaddr_dl *);
char	*link_ntoa(const struct sockaddr_dl *);
__END_DECLS

#endif 

#endif
