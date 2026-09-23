

#ifndef	_SYS_MSGBUF_H_
#define _SYS_MSGBUF_H_

#include <sys/cdefs.h>

#define	MAX_MSG_BSIZE	(1*1024*1024)
struct	msgbuf {
#define	MSG_MAGIC	0x063061
	int		msg_magic;
	int		msg_size;
	int		msg_bufx;		
	int		msg_bufr;		
	char	*msg_bufc;		
};

#ifdef XNU_KERNEL_PRIVATE
__BEGIN_DECLS
extern struct	msgbuf *msgbufp;
extern void log_putc(char);
extern void log_putc_locked(char);
extern int log_setsize(int size);
extern int log_dmesg(user_addr_t, uint32_t, int32_t *);
__END_DECLS
#endif 

#endif	
