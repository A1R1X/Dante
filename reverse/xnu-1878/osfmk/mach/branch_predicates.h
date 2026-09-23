

#ifndef	_MACH_BRANCH_PREDICATES_H
#define	_MACH_BRANCH_PREDICATES_H

#define	__probable(x)	__builtin_expect((x), 1)
#define	__improbable(x)	__builtin_expect((x), 0)
#endif 
