

#ifndef _SYS_STAT_H_
#define	_SYS_STAT_H_

#include <sys/_types.h>
#include <sys/cdefs.h>
#ifdef KERNEL
#include <machine/types.h>
#else 
#include <Availability.h>
#endif 

#define __need_struct_timespec
#ifdef KERNEL
#define __need_struct_user64_timespec
#define __need_struct_user32_timespec
#endif 
#include <sys/_structs.h>

#ifndef _BLKCNT_T
typedef	__darwin_blkcnt_t	blkcnt_t;
#define	_BLKCNT_T
#endif

#ifndef _BLKSIZE_T
typedef	__darwin_blksize_t	blksize_t;
#define	_BLKSIZE_T
#endif

#ifndef _DEV_T
typedef	__darwin_dev_t		dev_t;		
#define _DEV_T
#endif

#ifndef	_INO_T
typedef	__darwin_ino_t		ino_t;		
#define _INO_T
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#ifndef	_INO64_T
typedef	__darwin_ino64_t	ino64_t;	
#define _INO64_T
#endif
#endif 

#ifndef	_MODE_T
typedef	__darwin_mode_t		mode_t;
#define _MODE_T
#endif

#ifndef _NLINK_T
typedef	__uint16_t		nlink_t;	
#define	_NLINK_T
#endif

#ifndef _UID_T
typedef __darwin_uid_t		uid_t;		
#define _UID_T
#endif

#ifndef _GID_T
typedef __darwin_gid_t		gid_t;
#define _GID_T
#endif

#ifndef _OFF_T
typedef __darwin_off_t		off_t;
#define _OFF_T
#endif

#ifndef	_TIME_T
#define	_TIME_T
typedef	__darwin_time_t		time_t;
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

struct ostat {
	__uint16_t	st_dev;		
	ino_t		st_ino;		
	mode_t		st_mode;	
	nlink_t		st_nlink;	
	__uint16_t	st_uid;		
	__uint16_t	st_gid;		
	__uint16_t	st_rdev;	
	__int32_t	st_size;	
	struct	timespec st_atimespec;	
	struct	timespec st_mtimespec;	
	struct	timespec st_ctimespec;	
	__int32_t	st_blksize;	
	__int32_t	st_blocks;	
	__uint32_t	st_flags;	
	__uint32_t	st_gen;		
};

#define __DARWIN_STRUCT_STAT64_TIMES \
	struct timespec st_atimespec;		 \
	struct timespec st_mtimespec;		 \
	struct timespec st_ctimespec;		 \
	struct timespec st_birthtimespec;	

#else 

#define __DARWIN_STRUCT_STAT64_TIMES \
	time_t		st_atime;		 \
	long		st_atimensec;		 \
	time_t		st_mtime;		 \
	long		st_mtimensec;		 \
	time_t		st_ctime;		 \
	long		st_ctimensec;		 \
	time_t		st_birthtime;		 \
	long		st_birthtimensec;	

#endif 

#define __DARWIN_STRUCT_STAT64 { \
	dev_t		st_dev;			 \
	mode_t		st_mode;		 \
	nlink_t		st_nlink;		 \
	__darwin_ino64_t st_ino;		 \
	uid_t		st_uid;			 \
	gid_t		st_gid;			 \
	dev_t		st_rdev;		 \
	__DARWIN_STRUCT_STAT64_TIMES \
	off_t		st_size;		 \
	blkcnt_t	st_blocks;		 \
	blksize_t	st_blksize;		 \
	__uint32_t	st_flags;		 \
	__uint32_t	st_gen;			 \
	__int32_t	st_lspare;		 \
	__int64_t	st_qspare[2];		 \
}

#if __DARWIN_64_BIT_INO_T

struct stat __DARWIN_STRUCT_STAT64;

#else 

struct stat {
	dev_t	 	st_dev;		
	ino_t	  	st_ino;		
	mode_t	 	st_mode;	
	nlink_t		st_nlink;	
	uid_t		st_uid;		
	gid_t		st_gid;		
	dev_t		st_rdev;	
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
	struct	timespec st_atimespec;	
	struct	timespec st_mtimespec;	
	struct	timespec st_ctimespec;	
#else
	time_t		st_atime;	
	long		st_atimensec;	
	time_t		st_mtime;	
	long		st_mtimensec;	
	time_t		st_ctime;	
	long		st_ctimensec;	
#endif
	off_t		st_size;	
	blkcnt_t	st_blocks;	
	blksize_t	st_blksize;	
	__uint32_t	st_flags;	
	__uint32_t	st_gen;		
	__int32_t	st_lspare;	
	__int64_t	st_qspare[2];	
};

#endif 

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#if !__DARWIN_ONLY_64_BIT_INO_T

struct stat64 __DARWIN_STRUCT_STAT64;

#endif 

#endif 

#ifdef KERNEL
#ifdef BSD_KERNEL_PRIVATE

struct user64_stat {
	dev_t	 	st_dev;		
	ino_t	  	st_ino;		
	mode_t	 	st_mode;	
	nlink_t		st_nlink;	
	uid_t		st_uid;		
	gid_t		st_gid;		
	dev_t		st_rdev;	
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
	struct	user64_timespec st_atimespec; 
	struct	user64_timespec st_mtimespec; 
	struct	user64_timespec st_ctimespec; 
#else
	user64_time_t	st_atime;	
	user64_long_t	st_atimensec;	
	user64_time_t	st_mtime;	
	user64_long_t	st_mtimensec;	
	user64_time_t	st_ctime;	
	user64_long_t	st_ctimensec;	
#endif
	off_t		st_size;	
	blkcnt_t	st_blocks;	
	blksize_t	st_blksize;	
	__uint32_t	st_flags;	
	__uint32_t	st_gen;		
	__int32_t	st_lspare;	
	__int64_t	st_qspare[2];	
};

struct user32_stat {
	dev_t	 	st_dev;		
	ino_t	  	st_ino;		
	mode_t	 	st_mode;	
	nlink_t		st_nlink;	
	uid_t		st_uid;		
	gid_t		st_gid;		
	dev_t		st_rdev;	
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
	struct	user32_timespec st_atimespec; 
	struct	user32_timespec st_mtimespec; 
	struct	user32_timespec st_ctimespec; 
#else
	user32_time_t	st_atime;	
	user32_long_t	st_atimensec;	
	user32_time_t	st_mtime;	
	user32_long_t	st_mtimensec;	
	user32_time_t	st_ctime;	
	user32_long_t	st_ctimensec;	
#endif
	off_t		st_size;	
	blkcnt_t	st_blocks;	
	blksize_t	st_blksize;	
	__uint32_t	st_flags;	
	__uint32_t	st_gen;		
	__int32_t	st_lspare;	
	__int64_t	st_qspare[2];	
};

extern void munge_user64_stat(struct stat *sbp, struct user64_stat *usbp);
extern void munge_user32_stat(struct stat *sbp, struct user32_stat *usbp);

struct user64_stat64 {
	dev_t		st_dev;					
	mode_t		st_mode;				
	nlink_t		st_nlink;				
	ino64_t		st_ino;					
	uid_t		st_uid;					
	gid_t		st_gid;					
	dev_t		st_rdev;				
#ifndef _POSIX_C_SOURCE
	struct user64_timespec st_atimespec;		
	struct user64_timespec st_mtimespec;		
	struct user64_timespec st_ctimespec;		
	struct user64_timespec st_birthtimespec;	
#else
	user64_time_t	st_atime;				
	user64_long_t	st_atimensec;			
	user64_time_t	st_mtime;				
	user64_long_t	st_mtimensec;			
	user64_time_t	st_ctime;				
	user64_long_t	st_ctimensec;			
	user64_time_t	st_birthtime;			
	user64_long_t	st_birthtimensec;		
#endif
	off_t		st_size;				
	blkcnt_t	st_blocks;				
	blksize_t	st_blksize;				
	__uint32_t	st_flags;				
	__uint32_t	st_gen;					
	__uint32_t	st_lspare;				
	__int64_t	st_qspare[2];			
};

struct user32_stat64 {
	dev_t		st_dev;					
	mode_t		st_mode;				
	nlink_t		st_nlink;				
	ino64_t		st_ino;					
	uid_t		st_uid;					
	gid_t		st_gid;					
	dev_t		st_rdev;				
#ifndef _POSIX_C_SOURCE
	struct user32_timespec st_atimespec;		
	struct user32_timespec st_mtimespec;		
	struct user32_timespec st_ctimespec;		
	struct user32_timespec st_birthtimespec;	
#else
	user32_time_t	st_atime;				
	user32_long_t	st_atimensec;			
	user32_time_t	st_mtime;				
	user32_long_t	st_mtimensec;			
	user32_time_t	st_ctime;				
	user32_long_t	st_ctimensec;			
	user32_time_t	st_birthtime;			
	user32_long_t	st_birthtimensec;		
#endif
	off_t		st_size;				
	blkcnt_t	st_blocks;				
	blksize_t	st_blksize;				
	__uint32_t	st_flags;				
	__uint32_t	st_gen;					
	__uint32_t	st_lspare;				
	__int64_t	st_qspare[2];			
} __attribute__((packed,aligned(4)));

extern void munge_user64_stat64(struct stat64 *sbp, struct user64_stat64 *usbp);
extern void munge_user32_stat64(struct stat64 *sbp, struct user32_stat64 *usbp);

#endif 

#endif 

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define st_atime st_atimespec.tv_sec
#define st_mtime st_mtimespec.tv_sec
#define st_ctime st_ctimespec.tv_sec
#define st_birthtime st_birthtimespec.tv_sec
#endif 

#ifndef S_IFMT

#define	S_IFMT		0170000		
#define	S_IFIFO		0010000		
#define	S_IFCHR		0020000		
#define	S_IFDIR		0040000		
#define	S_IFBLK		0060000		
#define	S_IFREG		0100000		
#define	S_IFLNK		0120000		
#define	S_IFSOCK	0140000		
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	S_IFWHT		0160000		
#endif

#define	S_IRWXU		0000700		
#define	S_IRUSR		0000400		
#define	S_IWUSR		0000200		
#define	S_IXUSR		0000100		

#define	S_IRWXG		0000070		
#define	S_IRGRP		0000040		
#define	S_IWGRP		0000020		
#define	S_IXGRP		0000010		

#define	S_IRWXO		0000007		
#define	S_IROTH		0000004		
#define	S_IWOTH		0000002		
#define	S_IXOTH		0000001		

#define	S_ISUID		0004000		
#define	S_ISGID		0002000		
#define	S_ISVTX		0001000		

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	S_ISTXT		S_ISVTX		
#define	S_IREAD		S_IRUSR		
#define	S_IWRITE	S_IWUSR		
#define	S_IEXEC		S_IXUSR		
#endif
#endif	

#define	S_ISBLK(m)	(((m) & S_IFMT) == S_IFBLK)	
#define	S_ISCHR(m)	(((m) & S_IFMT) == S_IFCHR)	
#define	S_ISDIR(m)	(((m) & S_IFMT) == S_IFDIR)	
#define	S_ISFIFO(m)	(((m) & S_IFMT) == S_IFIFO)	
#define	S_ISREG(m)	(((m) & S_IFMT) == S_IFREG)	
#define	S_ISLNK(m)	(((m) & S_IFMT) == S_IFLNK)	
#define	S_ISSOCK(m)	(((m) & S_IFMT) == S_IFSOCK)	
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	S_ISWHT(m)	(((m) & S_IFMT) == S_IFWHT)	
#endif

#define	S_TYPEISMQ(buf)		(0)	
#define	S_TYPEISSEM(buf)	(0)	
#define	S_TYPEISSHM(buf)	(0)	

#define	S_TYPEISTMO(buf)	(0)	

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	ACCESSPERMS	(S_IRWXU|S_IRWXG|S_IRWXO)	
							
#define	ALLPERMS	(S_ISUID|S_ISGID|S_ISTXT|S_IRWXU|S_IRWXG|S_IRWXO)
							
#define	DEFFILEMODE	(S_IRUSR|S_IWUSR|S_IRGRP|S_IWGRP|S_IROTH|S_IWOTH)

#define S_BLKSIZE	512		

#define	UF_SETTABLE	0x0000ffff	
#define	UF_NODUMP	0x00000001	
#define	UF_IMMUTABLE	0x00000002	
#define	UF_APPEND	0x00000004	
#define UF_OPAQUE	0x00000008	

	
#define UF_COMPRESSED	0x00000020	
#define UF_TRACKED		0x00000040	

#define UF_HIDDEN	0x00008000	
					

#define	SF_SETTABLE	0xffff0000	
#define	SF_ARCHIVED	0x00010000	
#define	SF_IMMUTABLE	0x00020000	
#define	SF_APPEND	0x00040000	

	
	

#ifdef KERNEL

#define	OPAQUE		(UF_OPAQUE)
#define	APPEND		(UF_APPEND | SF_APPEND)
#define	IMMUTABLE	(UF_IMMUTABLE | SF_IMMUTABLE)
#endif
#endif

#ifndef KERNEL

__BEGIN_DECLS

int	chmod(const char *, mode_t) __DARWIN_ALIAS(chmod);
int	fchmod(int, mode_t) __DARWIN_ALIAS(fchmod);
int	fstat(int, struct stat *) __DARWIN_INODE64(fstat);
int	lstat(const char *, struct stat *) __DARWIN_INODE64(lstat);
int	mkdir(const char *, mode_t);
int	mkfifo(const char *, mode_t);
int	stat(const char *, struct stat *) __DARWIN_INODE64(stat);
int	mknod(const char *, mode_t, dev_t);
mode_t	umask(mode_t);

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#ifndef _FILESEC_T
struct _filesec;
typedef struct _filesec	*filesec_t;
#define _FILESEC_T
#endif
int	chflags(const char *, __uint32_t);
int	chmodx_np(const char *, filesec_t);
int	fchflags(int, __uint32_t);
int	fchmodx_np(int, filesec_t);
int	fstatx_np(int, struct stat *, filesec_t) __DARWIN_INODE64(fstatx_np);
int	lchflags(const char *, __uint32_t) __OSX_AVAILABLE_STARTING(__MAC_10_5, __IPHONE_2_0);
int	lchmod(const char *, mode_t) __OSX_AVAILABLE_STARTING(__MAC_10_5, __IPHONE_2_0);
int	lstatx_np(const char *, struct stat *, filesec_t) __DARWIN_INODE64(lstatx_np);
int	mkdirx_np(const char *, filesec_t);
int	mkfifox_np(const char *, filesec_t);
int	statx_np(const char *, struct stat *, filesec_t) __DARWIN_INODE64(statx_np);
int	umaskx_np(filesec_t) __OSX_AVAILABLE_BUT_DEPRECATED(__MAC_10_4,__MAC_10_6,__IPHONE_NA,__IPHONE_NA);

#if !__DARWIN_ONLY_64_BIT_INO_T

int	fstatx64_np(int, struct stat64 *, filesec_t) __OSX_AVAILABLE_BUT_DEPRECATED(__MAC_10_5,__MAC_10_6,__IPHONE_NA,__IPHONE_NA);
int	lstatx64_np(const char *, struct stat64 *, filesec_t) __OSX_AVAILABLE_BUT_DEPRECATED(__MAC_10_5,__MAC_10_6,__IPHONE_NA,__IPHONE_NA);
int	statx64_np(const char *, struct stat64 *, filesec_t) __OSX_AVAILABLE_BUT_DEPRECATED(__MAC_10_5,__MAC_10_6,__IPHONE_NA,__IPHONE_NA);
int	fstat64(int, struct stat64 *) __OSX_AVAILABLE_BUT_DEPRECATED(__MAC_10_5,__MAC_10_6,__IPHONE_NA,__IPHONE_NA);
int	lstat64(const char *, struct stat64 *) __OSX_AVAILABLE_BUT_DEPRECATED(__MAC_10_5,__MAC_10_6,__IPHONE_NA,__IPHONE_NA);
int	stat64(const char *, struct stat64 *) __OSX_AVAILABLE_BUT_DEPRECATED(__MAC_10_5,__MAC_10_6,__IPHONE_NA,__IPHONE_NA);
#endif 
#endif 

__END_DECLS
#endif 
#endif 
