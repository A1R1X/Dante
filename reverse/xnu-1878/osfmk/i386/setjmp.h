

#ifndef	_I386_SETJMP_H_
#define	_I386_SETJMP_H_

typedef	struct jmp_buf {
	int	jmp_buf[6];	
} jmp_buf_t;

#endif	
