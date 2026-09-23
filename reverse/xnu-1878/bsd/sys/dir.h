

#ifndef _SYS_DIR_H_
#define	_SYS_DIR_H_

#ifdef KERNEL
#include <sys/dirent.h>
#else
#include <dirent.h>
#endif

#define direct dirent

#undef DIRSIZ
#define DIRSIZ(dp) \
    (((unsigned long)&((struct direct *)0)->d_name + (dp)->d_namlen+1 + 3) & ~3)

#endif 
