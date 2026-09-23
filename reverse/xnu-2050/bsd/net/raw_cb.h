

#ifndef _NET_RAW_CB_H_
#define _NET_RAW_CB_H_
#include <sys/appleapiopts.h>

#include <sys/queue.h>

#ifdef PRIVATE

struct rawcb {
	LIST_ENTRY(rawcb) list;
	struct	socket *rcb_socket;	
	struct	sockaddr *rcb_faddr;	
	struct	sockaddr *rcb_laddr;	
	struct	sockproto rcb_proto;	
	uint32_t	reserved[4];		
};

#define	sotorawcb(so)		((struct rawcb *)(so)->so_pcb)

#define	RAWSNDQ		8192
#define	RAWRCVQ		8192
#endif 

#ifdef KERNEL_PRIVATE
extern LIST_HEAD(rawcb_list_head, rawcb) rawcb_list;

int	 raw_attach(struct socket *, int);
void	 raw_ctlinput(int, struct sockaddr *, void *);
void	 raw_detach(struct rawcb *);
void	 raw_disconnect(struct rawcb *);
void	 raw_init(void);
void	 raw_input(struct mbuf *,
	    struct sockproto *, struct sockaddr *, struct sockaddr *);

extern	struct pr_usrreqs raw_usrreqs;
#endif 

#endif
