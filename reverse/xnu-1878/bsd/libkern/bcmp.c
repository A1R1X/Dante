

#warning bcmp() not optimized for ppc
#if defined(ppc)

#if defined(LIBC_SCCS) && !defined(lint)

#endif 

#include <sys/types.h>

int
bcmp(b1, b2, length)
	const void *b1, *b2;
	register size_t length;
{
	register char *p1, *p2;

	if (length == 0)
		return(0);
	p1 = (char *)b1;
	p2 = (char *)b2;
	do
		if (*p1++ != *p2++)
			break;
	while (--length);
	return(length);
}

#endif 
