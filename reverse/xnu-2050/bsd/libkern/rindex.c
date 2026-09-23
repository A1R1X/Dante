

#if defined(LIBC_SCCS) && !defined(lint)

#endif 

#include <sys/param.h>

char *
#ifdef STRRCHR
strrchr(p, ch)
#else
rindex(p, ch)
#endif
	register const char *p;
	register int ch;
{
	register char *save;

	for (save = NULL;; ++p) {
		if (*p == ch)
			save = (char *)p;
		if (!*p)
			return(save);
	}
	
}
