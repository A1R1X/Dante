

#ifndef NET_KEXT_NET_H
#define NET_KEXT_NET_H

#include <sys/appleapiopts.h>

#include <sys/queue.h>
#include <sys/cdefs.h>

#ifdef BSD_KERNEL_PRIVATE

#include <sys/kpi_socketfilter.h>

extern void	sflt_init(void) __attribute__((section("__TEXT, initcode")));
extern void	sflt_initsock(struct socket *so);
extern void	sflt_termsock(struct socket *so);
extern errno_t	sflt_attach_internal(struct socket *so, sflt_handle	handle);
extern void	sflt_notify(struct socket *so, sflt_event_t event, void *param);
extern int	sflt_ioctl(struct socket *so, u_long cmd, caddr_t data);
extern int	sflt_bind(struct socket *so, const struct sockaddr *nam);
extern int	sflt_listen(struct socket *so);
extern int	sflt_accept(struct socket *head, struct socket *so,
						const struct sockaddr *local,
						const struct sockaddr	*remote);
extern int	sflt_getsockname(struct socket *so, struct sockaddr **local);
extern int	sflt_getpeername(struct socket *so, struct sockaddr **remote);
extern int	sflt_connectin(struct socket *head, const struct sockaddr *remote);
extern int	sflt_connectout(struct socket *so, const struct sockaddr *nam);
extern int	sflt_setsockopt(struct socket *so, struct sockopt *sopt);
extern int	sflt_getsockopt(struct socket *so, struct sockopt *sopt);
extern int	sflt_data_out(struct socket *so, const struct sockaddr	*to,
						  mbuf_t *data, mbuf_t *control,
						  sflt_data_flag_t flags);
extern int	sflt_data_in(struct socket *so, const struct sockaddr *from,
						 mbuf_t *data, mbuf_t *control, sflt_data_flag_t flags);

#endif 

#define NFF_BEFORE		0x01
#define NFF_AFTER		0x02

#define NKE_OK 0
#define NKE_REMOVE -1

#pragma pack(4)

struct so_nke
{	unsigned int nke_handle;
	unsigned int nke_where;
	int nke_flags; 
	u_int32_t reserved[4];	
};

#pragma pack()

#endif 

