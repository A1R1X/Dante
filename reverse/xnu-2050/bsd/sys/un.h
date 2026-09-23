

#ifndef _SYS_UN_H_
#define _SYS_UN_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>
#include <sys/_types.h>

#ifndef _SA_FAMILY_T
#define _SA_FAMILY_T
typedef __uint8_t		sa_family_t;
#endif

struct	sockaddr_un {
	unsigned char	sun_len;	
	sa_family_t	sun_family;	
	char		sun_path[104];	
};

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#define SOL_LOCAL		0

#define LOCAL_PEERCRED          0x001           
#define LOCAL_PEERPID           0x002           

#endif	

#ifdef KERNEL
#ifdef PRIVATE
#include <kern/locks.h>
__BEGIN_DECLS
struct mbuf;
struct socket;
struct sockopt;

int	uipc_usrreq(struct socket *so, int req, struct mbuf *m,
		struct mbuf *nam, struct mbuf *control);
int	uipc_ctloutput (struct socket *so, struct sockopt *sopt);
int	unp_connect2(struct socket *so, struct socket *so2);
void	unp_dispose(struct mbuf *m);
int	unp_externalize(struct mbuf *rights);
void	unp_init(void) __attribute__((section("__TEXT, initcode")));
extern	struct pr_usrreqs uipc_usrreqs;
int     unp_lock(struct socket *, int, void *);
int     unp_unlock(struct socket *, int, void *);
lck_mtx_t* unp_getlock(struct socket *, int);
__END_DECLS
#endif 
#else 

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#define SUN_LEN(su) \
	(sizeof(*(su)) - sizeof((su)->sun_path) + strlen((su)->sun_path))
#endif	

#endif 

#endif 
