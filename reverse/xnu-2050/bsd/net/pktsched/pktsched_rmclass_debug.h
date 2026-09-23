

#ifndef _NET_PKTSCHED_PKTSCHED_RMCLASS_DEBUG_H_
#define	_NET_PKTSCHED_PKTSCHED_RMCLASS_DEBUG_H_

#ifdef __cplusplus
extern "C" {
#endif

#ifdef BSD_KERNEL_PRIVATE

#ifdef	CBQ_TRACE
#ifndef NCBQTRACE
#define	NCBQTRACE (16 * 1024)
#endif

struct cbqtrace {
	int count;
	int function;		
	int trace_action;	
	int object;		
};

extern struct cbqtrace cbqtrace_buffer[];
extern struct cbqtrace *cbqtrace_ptr;
extern int cbqtrace_count;

#define	CBQTRACEINIT() {						\
	if (cbqtrace_ptr == NULL)					\
		cbqtrace_ptr = cbqtrace_buffer;				\
	else {								\
		cbqtrace_ptr = cbqtrace_buffer;				\
		bzero((void *)cbqtrace_ptr, sizeof (cbqtrace_buffer));	\
		cbqtrace_count = 0;					\
	}								\
}

#define	CBQTRACE(func, act, obj) {					\
	int *_p = &cbqtrace_ptr->count;					\
	*_p++ = ++cbqtrace_count;					\
	*_p++ = (int)(func);						\
	*_p++ = (int)(act);						\
	*_p++ = (int)(obj);						\
	if ((struct cbqtrace *)(void *)_p >= &cbqtrace_buffer[NCBQTRACE]) \
		cbqtrace_ptr = cbqtrace_buffer;				\
	else								\
		cbqtrace_ptr = (struct cbqtrace *)(void *)_p;		\
	}
#else

#define	CBQTRACEINIT()
#define	CBQTRACE(a, b, c)

#endif	

#endif 

#ifdef __cplusplus
}
#endif

#endif	
