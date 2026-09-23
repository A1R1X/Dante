

#ifndef _BSD_I386_EXEC_H_
#define _BSD_I386_EXEC_H_

#ifdef BSD_KERNEL_PRIVATE

#define	__LDPGSZ	4096

#define	N_BADMAG(ex) \
	((ex).a_magic != NMAGIC && (ex).a_magic != OMAGIC && \
	    (ex).a_magic != ZMAGIC)

#define N_TXTADDR(X)	0

#define N_DATADDR(ex) \
	(N_TXTADDR(ex) + ((ex).a_magic == OMAGIC ? (ex).a_text \
	: __LDPGSZ + ((ex).a_text - 1 & ~(__LDPGSZ - 1))))

#define	N_TXTOFF(ex) \
	((ex).a_magic == ZMAGIC ? __LDPGSZ : sizeof(struct exec))

#define	N_DATOFF(ex) \
	(N_TXTOFF(ex) + ((ex).a_magic != ZMAGIC ? (ex).a_text : \
	__LDPGSZ + ((ex).a_text - 1 & ~(__LDPGSZ - 1))))

#define N_SYMOFF(ex) \
	(N_TXTOFF(ex) + (ex).a_text + (ex).a_data + (ex).a_trsize + \
	    (ex).a_drsize)

#define	N_STROFF(ex) 	(N_SYMOFF(ex) + (ex).a_syms)

struct exec {
#define	OMAGIC	0407		
#define	NMAGIC	0410		
#define	ZMAGIC	0413		
#define QMAGIC	0314		
	unsigned int	a_magic;	

	unsigned int	a_text;		
	unsigned int	a_data;		
	unsigned int	a_bss;		
	unsigned int	a_syms;		
	unsigned int	a_entry;	
	unsigned int	a_trsize;	
	unsigned int	a_drsize;	
};

#endif 

#endif 
