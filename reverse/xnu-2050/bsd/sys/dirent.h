

#ifndef _SYS_DIRENT_H 
#define _SYS_DIRENT_H 

#include <sys/_types.h>
#include <sys/cdefs.h>

#ifndef	_INO_T
typedef	__darwin_ino_t	ino_t;		
#define _INO_T
#endif

#define __DARWIN_MAXNAMLEN	255

#pragma pack(4)

#if !__DARWIN_64_BIT_INO_T
struct dirent {
	ino_t d_ino;			
	__uint16_t d_reclen;		
	__uint8_t  d_type; 		
	__uint8_t  d_namlen;		
	char d_name[__DARWIN_MAXNAMLEN + 1];	
};
#endif 

#pragma pack()

#define __DARWIN_MAXPATHLEN	1024

#define __DARWIN_STRUCT_DIRENTRY { \
	__uint64_t  d_ino;       \
	__uint64_t  d_seekoff;   \
	__uint16_t  d_reclen;    \
	__uint16_t  d_namlen;    \
	__uint8_t   d_type;      \
	char      d_name[__DARWIN_MAXPATHLEN];  \
}

#if __DARWIN_64_BIT_INO_T
struct dirent __DARWIN_STRUCT_DIRENTRY;
#endif 

#ifdef KERNEL

struct direntry __DARWIN_STRUCT_DIRENTRY;
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	d_fileno	d_ino		
#define	MAXNAMLEN	__DARWIN_MAXNAMLEN

#define	DT_UNKNOWN	 0
#define	DT_FIFO		 1
#define	DT_CHR		 2
#define	DT_DIR		 4
#define	DT_BLK		 6
#define	DT_REG		 8
#define	DT_LNK		10
#define	DT_SOCK		12
#define	DT_WHT		14

#define	IFTODT(mode)	(((mode) & 0170000) >> 12)
#define	DTTOIF(dirtype)	((dirtype) << 12)
#endif

#endif 
