

#ifndef	_I386_IOPB_H_
#define	_I386_IOPB_H_

#include <i386/tss.h>
#include <kern/queue.h>

#define	iopb_howmany(a,b)	(((a)+(b)-1)/(b))

#define	IOPB_MAX	0xffff		
#define	IOPB_BYTES	(iopb_howmany(IOPB_MAX+1,8))

typedef	unsigned char	isa_iopb[IOPB_BYTES];

struct iopb_tss {
	struct i386_tss	tss;		
	isa_iopb	bitmap;		
	unsigned int	barrier;	
	queue_head_t	io_port_list;	
	int		iopb_desc[2];	
};

typedef	struct iopb_tss	*iopb_tss_t;

#endif	
