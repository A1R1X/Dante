

#ifndef	_SYS_CLIST_H_
#define _SYS_CLIST_H_

#ifdef KERNEL_PRIVATE

struct cblock {
	struct cblock *c_next;		
	char c_quote[CBQSIZE];		
	char c_info[CBSIZE];		
};

extern	struct cblock *cfree, *cfreelist;
extern	int cfreecount, nclist;
#endif 

#endif	

