

#ifndef _SYS__SELECT_H_
#define	_SYS__SELECT_H_

int	 select(int, fd_set * __restrict, fd_set * __restrict,
		fd_set * __restrict, struct timeval * __restrict)
#if defined(_DARWIN_C_SOURCE) || defined(_DARWIN_UNLIMITED_SELECT)
		__DARWIN_EXTSN_C(select)
#else 
#  if defined(__LP64__) && !__DARWIN_NON_CANCELABLE
		__DARWIN_1050(select)
#  else 
		__DARWIN_ALIAS_C(select)
#  endif 
#endif 
		;

#endif 
