

#ifndef __KPI_SOCKET__
#define __KPI_SOCKET__

#include <sys/types.h>
#include <sys/kernel_types.h>
#include <sys/socket.h>

__BEGIN_DECLS

struct timeval;

typedef void (*sock_upcall)(socket_t so, void *cookie, int waitf);

extern errno_t sock_accept(socket_t so, struct sockaddr *from, int fromlen,
    int flags, sock_upcall callback, void *cookie, socket_t *new_so);

extern errno_t sock_bind(socket_t so, const struct sockaddr *to);

extern errno_t sock_connect(socket_t so, const struct sockaddr *to, int flags);

#ifdef KERNEL_PRIVATE

extern errno_t sock_connectwait(socket_t so, const struct timeval *tv);
#endif 

extern errno_t sock_getpeername(socket_t so, struct sockaddr *peername,
    int peernamelen);

extern errno_t sock_getsockname(socket_t so, struct sockaddr *sockname,
    int socknamelen);

extern errno_t sock_getsockopt(socket_t so, int level, int optname,
    void *optval, int *optlen);

extern errno_t sock_ioctl(socket_t so, unsigned long request, void *argp);

extern errno_t sock_setsockopt(socket_t so, int level, int optname,
    const void *optval, int optlen);

#ifdef KERNEL_PRIVATE

extern errno_t sock_settclassopt(socket_t so, const void* optval, size_t optlen);

extern errno_t sock_gettclassopt(socket_t so, void* optval, size_t* optlen);

#ifdef XNU_KERNEL_PRIVATE
extern void socket_set_traffic_mgt_flags_locked(socket_t so, u_int32_t flags);
extern void socket_clear_traffic_mgt_flags_locked(socket_t so, u_int32_t flags);
#endif 
#ifdef BSD_KERNEL_PRIVATE
extern void socket_set_traffic_mgt_flags(socket_t so, u_int32_t flags);
extern void socket_clear_traffic_mgt_flags(socket_t so, u_int32_t flags);
extern errno_t socket_defunct(struct proc *, socket_t so, int);
#endif 
#endif 

extern errno_t sock_listen(socket_t so, int backlog);

extern errno_t sock_receive(socket_t so, struct msghdr *msg, int flags,
    size_t *recvdlen);

extern errno_t sock_receivembuf(socket_t so, struct msghdr *msg, mbuf_t *data,
    int flags, size_t *recvlen);

extern errno_t sock_send(socket_t so, const struct msghdr *msg, int flags,
    size_t *sentlen);

extern errno_t sock_sendmbuf(socket_t so, const struct msghdr *msg, mbuf_t data,
    int flags, size_t *sentlen);

extern errno_t sock_shutdown(socket_t so, int how);

extern errno_t sock_socket(int domain, int type, int protocol,
    sock_upcall callback, void *cookie, socket_t *new_so);

extern void sock_close(socket_t so);

#ifdef KERNEL_PRIVATE

extern void sock_retain(socket_t so);

extern void sock_release(socket_t so);
#endif 

extern errno_t sock_setpriv(socket_t so, int on);

extern int sock_isconnected(socket_t so);

extern int sock_isnonblocking(socket_t so);

extern errno_t sock_gettype(socket_t so, int *domain, int *type, int *protocol);

#ifdef KERNEL_PRIVATE

extern errno_t sock_nointerrupt(socket_t so, int on);

extern socket_t sock_getlistener(socket_t so);

extern errno_t sock_getaddr(socket_t so, struct sockaddr **psockname,
    int peername);

extern void sock_freeaddr(struct sockaddr *sockname);

extern errno_t sock_setupcall(socket_t sock, sock_upcall callback, void* context);

#endif 

__END_DECLS
#endif 
