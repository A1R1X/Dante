

#ifndef _SYS_EV_H_
#define _SYS_EV_H_

#include <sys/appleapiopts.h>

#include <sys/queue.h>
#include <sys/cdefs.h>

struct eventreq {
  int      er_type;
#define EV_FD 1    
  int      er_handle;
  void    *er_data;
  int      er_rcnt;
  int      er_wcnt;
  int      er_ecnt;
  int      er_eventbits;
#define EV_RE  1
#define EV_WR  2
#define EV_EX  4
#define EV_RM  8
#define EV_MASK 0xf
};

typedef struct eventreq *er_t;

#define EV_RBYTES 0x100
#define EV_WBYTES 0x200
#define EV_RWBYTES (EV_RBYTES|EV_WBYTES)
#define EV_RCLOSED 0x400
#define EV_RCONN   0x800
#define EV_WCLOSED 0x1000
#define EV_WCONN   0x2000
#define EV_OOB     0x4000
#define EV_FIN     0x8000
#define EV_RESET   0x10000
#define EV_TIMEOUT 0x20000
#define EV_DMASK   0xffffff00

#ifndef KERNEL

__BEGIN_DECLS
int	modwatch(er_t, int);
int	watchevent(er_t, int);
int	waitevent(er_t, struct timeval *);
__END_DECLS

#endif

#ifdef BSD_KERNEL_PRIVATE

struct eventreq32 {
  int      er_type;
  int      er_handle;
  uint32_t er_data;
  int      er_rcnt;
  int      er_wcnt;
  int      er_ecnt;
  int      er_eventbits;
};

struct eventreq64 {
  int      er_type;
  int      er_handle;
  user_addr_t er_data;
  int      er_rcnt;
  int      er_wcnt;
  int      er_ecnt;
  int      er_eventbits;
};

struct eventqelt {
  TAILQ_ENTRY(eventqelt)  ee_slist;
  TAILQ_ENTRY(eventqelt)  ee_plist;
  struct eventreq64  ee_req;
  struct proc *    ee_proc;
  u_int            ee_flags;
#define EV_QUEUED	0x01
  u_int            ee_eventmask;
};

int waitevent_close(struct proc *p, struct fileproc *);
#endif 

#endif 
