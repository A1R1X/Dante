

#ifndef _SYS_UNPCB_H_
#define _SYS_UNPCB_H_

#include <sys/appleapiopts.h>
#include <sys/queue.h>
#include <sys/un.h>
#include <sys/ucred.h>

typedef u_quad_t        unp_gen_t;

#if defined(__LP64__)
struct _unpcb_list_entry {
    u_int32_t   le_next; 
    u_int32_t   le_prev;
}; 
#define _UCPCB_LIST_HEAD(name, type)	\
struct name {				\
	u_int32_t	lh_first;	\
};
#define _UNPCB_LIST_ENTRY(x)		struct _unpcb_list_entry
#define _UNPCB_PTR(x)			u_int32_t
#else 
#define _UCPCB_LIST_HEAD(name, type)	LIST_HEAD(name, type)
#define _UNPCB_LIST_ENTRY(x)		LIST_ENTRY(x)
#define _UNPCB_PTR(x)			x
#endif

#ifdef PRIVATE
#ifndef KERNEL
_UCPCB_LIST_HEAD(unp_head, unpcb);
#else
LIST_HEAD(unp_head, unpcb);
#define sotounpcb(so)   ((struct unpcb *)((so)->so_pcb))

struct	unpcb {
	LIST_ENTRY(unpcb) unp_link;	
	struct socket	*unp_socket;	
	struct vnode	*unp_vnode;	
	ino_t			unp_ino;	
	struct unpcb	*unp_conn;	
	struct unp_head	unp_refs;	
	LIST_ENTRY(unpcb) unp_reflink;	
	struct sockaddr_un *unp_addr;	
	int		unp_cc;		
	int		unp_mbcnt;	
	unp_gen_t	unp_gencnt;	
	int		unp_flags;	
	struct xucred	unp_peercred;	
	decl_lck_mtx_data( ,unp_mtx);	
	int		rw_thrcount;    
};
#endif 

#define UNP_HAVEPC			0x0001
#define UNP_HAVEPCCACHED		0x0002
#define UNP_DONTDISCONNECT		0x0004
#define	UNP_TRACE_MDNS			0x1000

#ifdef KERNEL
struct  unpcb_compat {
#else 
#define unpcb_compat unpcb
struct	unpcb {
#endif 
	_UNPCB_LIST_ENTRY(unpcb_compat)	unp_link;	
	_UNPCB_PTR(struct socket *)	unp_socket;	
	_UNPCB_PTR(struct vnode *)	unp_vnode;	
	u_int32_t			unp_ino;	
	_UNPCB_PTR(struct unpcb_compat *) unp_conn;	
#if defined(KERNEL)
	u_int32_t			unp_refs;
#else
	struct unp_head			unp_refs;	
#endif
	_UNPCB_LIST_ENTRY(unpcb_compat) unp_reflink;	
	_UNPCB_PTR(struct sockaddr_un *) unp_addr;	
	int				unp_cc;		
	int				unp_mbcnt;	
	unp_gen_t			unp_gencnt;	
};

#ifdef  _SYS_SOCKETVAR_H_

#pragma pack(4)

struct  xunpcb {
	u_int32_t			xu_len;		
	_UNPCB_PTR(struct unpcb_compat *) xu_unpp;	
	struct unpcb_compat		xu_unp;		
	union {
		struct sockaddr_un	xuu_addr;	
		char			xu_dummy1[256];
	} xu_au;
#define xu_addr xu_au.xuu_addr
	union {
		struct sockaddr_un	xuu_caddr;	
		char			xu_dummy2[256];
	} xu_cau;
#define xu_caddr xu_cau.xuu_caddr
	struct xsocket			xu_socket;
	u_quad_t			xu_alignment_hack;
};

#if !CONFIG_EMBEDDED

struct xunpcb64_list_entry {
    u_int64_t   le_next;
    u_int64_t   le_prev;
};

struct xunpcb64 {
	u_int32_t			xu_len;		
	u_int64_t			xu_unpp;	
	struct xunpcb64_list_entry	xunp_link;	
	u_int64_t			xunp_socket;	
	u_int64_t			xunp_vnode;	
	u_int64_t			xunp_ino;	
	u_int64_t			xunp_conn;	
	u_int64_t			xunp_refs;	
	struct xunpcb64_list_entry	xunp_reflink;	
	int				xunp_cc;		
	int				xunp_mbcnt;	
	unp_gen_t			xunp_gencnt;	
	int				xunp_flags;	
        union {
                struct sockaddr_un      	xuu_addr;
                char                    	xu_dummy1[256];
        } 				xu_au;		
#define xunp_addr xu_au.xuu_addr
        union {
                struct sockaddr_un      	xuu_caddr;
                char                    	xu_dummy2[256];
        }				xu_cau;		
#define xunp_caddr xu_cau.xuu_caddr
	struct xsocket64	xu_socket;
};

#endif 

#pragma pack()

#endif 

#endif 

struct	xunpgen {
	u_int32_t	xug_len;
	u_int		xug_count;
	unp_gen_t	xug_gen;
	so_gen_t	xug_sogen;
};

#endif 
