

#ifndef	_ARCH_I386_REG_HELP_H_
#define	_ARCH_I386_REG_HELP_H_

#define	BITS_WIDTH(msb, lsb)	((msb)-(lsb)+1)
#define	BIT_WIDTH(pos)		(1)	

#define	MKMASK(width, offset)	(((unsigned)-1)>>(32-(width))<<(offset))
#define	BITSMASK(msb, lsb)	MKMASK(BITS_WIDTH(msb, lsb), lsb & 0x1f)
#define	BITMASK(pos)		MKMASK(BIT_WIDTH(pos), pos & 0x1f)

#if	__ASSEMBLER__
# define	REG_ADDR(type, addr)	(addr)
#else	
# define	REG_ADDR(type, addr)	(*(volatile type *)(addr))
#endif	

#define	CONTENTS(foo)	(*(unsigned *) &(foo))

#define	STACK_INCR	4
#define	ROUND_FRAME(x)	((((unsigned)(x)) + STACK_INCR - 1) & ~(STACK_INCR-1))

#define	__STR(x)	#x		
#define	STRINGIFY(x)	__STR(x)

#define	REG_PAIR_DEF(type0, name0, type1, name1)		\
	struct {						\
		type0	name0 __attribute__(( aligned(8) ));	\
		type1	name1;					\
	} name0##_##name1

#define	REG_PAIR(name0, name1, the_name)			\
	name0##_##name1.the_name

#endif	
