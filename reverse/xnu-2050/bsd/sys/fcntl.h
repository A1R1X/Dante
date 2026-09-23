

#ifndef _SYS_FCNTL_H_
#define	_SYS_FCNTL_H_

#include <sys/_types.h>
#include <sys/cdefs.h>
#ifndef KERNEL
#include <Availability.h>
#endif

#ifndef _SIZE_T
#define _SIZE_T
typedef __darwin_size_t	size_t;
#endif

#ifndef	_MODE_T
typedef	__darwin_mode_t	mode_t;
#define _MODE_T
#endif

#ifndef _OFF_T
typedef __darwin_off_t	off_t;
#define _OFF_T
#endif

#ifndef _PID_T
typedef __darwin_pid_t	pid_t;
#define _PID_T
#endif

#define	O_RDONLY	0x0000		
#define	O_WRONLY	0x0001		
#define	O_RDWR		0x0002		
#define	O_ACCMODE	0x0003		

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	FREAD		0x0001
#define	FWRITE		0x0002
#endif
#define	O_NONBLOCK	0x0004		
#define	O_APPEND	0x0008		
#ifndef O_SYNC		
#define	O_SYNC		0x0080		
#endif
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	O_SHLOCK	0x0010		
#define	O_EXLOCK	0x0020		
#define	O_ASYNC		0x0040		
#define	O_FSYNC		O_SYNC		
#define O_NOFOLLOW  0x0100      
#endif 
#define	O_CREAT		0x0200		
#define	O_TRUNC		0x0400		
#define	O_EXCL		0x0800		
#ifdef KERNEL
#define	FMARK		0x1000		
#define	FDEFER		0x2000		
#define	FHASLOCK	0x4000		
#endif
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	O_EVTONLY	0x8000		
#endif

#ifdef KERNEL
#define	FWASWRITTEN	0x10000		
#endif

#define	O_NOCTTY	0x20000		

#ifdef KERNEL
#define FNOCACHE	0x40000		
#define FNORDAHEAD	0x80000		
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define O_DIRECTORY	0x100000
#define O_SYMLINK	0x200000	
#endif

#ifndef O_DSYNC		
#define		O_DSYNC	0x400000	
#endif

#ifdef KERNEL
#define FNODIRECT	0x800000	
#endif

#if __DARWIN_C_LEVEL >= 200809L
#define	O_CLOEXEC	0x1000000	
#endif

#ifdef KERNEL
#define FENCRYPTED	0x2000000
#endif

#ifdef KERNEL
#define FSINGLE_WRITER	0x4000000       
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define O_DP_GETRAWENCRYPTED	0x0001
#endif

#ifdef KERNEL

#define	FFLAGS(oflags)	((oflags) + 1)
#define	OFLAGS(fflags)	((fflags) - 1)

#define	FMASK		(FREAD|FWRITE|FAPPEND|FASYNC|FFSYNC|FFDSYNC|FNONBLOCK)

#define	FCNTLFLAGS	(FAPPEND|FASYNC|FFSYNC|FFDSYNC|FNONBLOCK)
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	FAPPEND		O_APPEND	
#define	FASYNC		O_ASYNC		
#define	FFSYNC		O_FSYNC		
#define	FFDSYNC		O_DSYNC		
#define	FNONBLOCK	O_NONBLOCK	
#define	FNDELAY		O_NONBLOCK	
#define	O_NDELAY	O_NONBLOCK	
#endif

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define CPF_OVERWRITE 1
#define CPF_IGNORE_MODE 2
#define CPF_MASK (CPF_OVERWRITE|CPF_IGNORE_MODE)
#endif

#define	F_DUPFD		0		
#define	F_GETFD		1		
#define	F_SETFD		2		
#define	F_GETFL		3		
#define	F_SETFL		4		
#define	F_GETOWN	5		
#define F_SETOWN	6		
#define	F_GETLK		7		
#define	F_SETLK		8		
#define	F_SETLKW	9		
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define F_FLUSH_DATA    40
#define F_CHKCLEAN      41              
#define F_PREALLOCATE   42		
#define F_SETSIZE       43			
#define F_RDADVISE      44              
#define F_RDAHEAD       45              
#define F_READBOOTSTRAP 46              
#define F_WRITEBOOTSTRAP 47             
#define F_NOCACHE       48              
#define F_LOG2PHYS	49		
#define F_GETPATH       50              
#define F_FULLFSYNC     51		
#define F_PATHPKG_CHECK 52              
#define F_FREEZE_FS     53              
#define F_THAW_FS       54              
#define	F_GLOBAL_NOCACHE 55		

#ifdef PRIVATE
#define	F_OPENFROM	56		
#define	F_UNLINKFROM	57		
#define	F_CHECK_OPENEVT 58		
#endif 

#define F_ADDSIGS	59		

#define F_MARKDEPENDENCY 60             

#define F_ADDFILESIGS	61		

#define F_NODIRECT	62		
                                        

#define F_GETPROTECTIONCLASS	63		
#define F_SETPROTECTIONCLASS	64		

#define F_LOG2PHYS_EXT  65		

#define	F_GETLKPID		66		

#ifdef PRIVATE
#define F_SETSTATICCONTENT 		68		

#define F_MOVEDATAEXTENTS	69		
#endif

#define F_SETBACKINGSTORE	70	
#define F_GETPATH_MTMINFO	71 	

#define F_SETNOSIGPIPE		73	
#define F_GETNOSIGPIPE		74	

#define F_TRANSCODEKEY		75 	

#define F_SINGLE_WRITER		76	
                                        

#define F_GETPROTECTIONLEVEL	77	

#define FCNTL_FS_SPECIFIC_BASE  0x00010000

#endif 

#if __DARWIN_C_LEVEL >= 200809L
#define	F_DUPFD_CLOEXEC		67	
#endif

#define	FD_CLOEXEC	1		

#define	F_RDLCK		1		
#define	F_UNLCK		2		
#define	F_WRLCK		3		
#ifdef KERNEL
#define	F_WAIT		0x010		
#define	F_FLOCK		0x020	 	
#define	F_POSIX		0x040	 	
#define	F_PROV		0x080		
#define F_WAKE1_SAFE    0x100           
#define	F_ABORT		0x200		
#endif

#ifndef SEEK_SET
#define	SEEK_SET	0	
#define	SEEK_CUR	1	
#define	SEEK_END	2	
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

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#define F_ALLOCATECONTIG  0x00000002    
#define F_ALLOCATEALL     0x00000004	

#define F_PEOFPOSMODE 3			
						
#define F_VOLPOSMODE	4		
#endif 

struct flock {
	off_t	l_start;	
	off_t	l_len;		
	pid_t	l_pid;		
	short	l_type;		
	short	l_whence;	
};

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#ifdef KERNEL
#pragma pack(4) 
#endif 

struct radvisory {
       off_t   ra_offset;
       int     ra_count;
};

#ifdef KERNEL
#pragma pack()
#endif 

typedef struct fsignatures {
	off_t		fs_file_start;
	void		*fs_blob_start;
	size_t		fs_blob_size;
} fsignatures_t;
#ifdef KERNEL

typedef struct user32_fsignatures {
	off_t		fs_file_start;
	user32_addr_t	fs_blob_start;
	user32_size_t	fs_blob_size;
} user32_fsignatures_t;

typedef struct user_fsignatures {
	off_t		fs_file_start;	
	user_addr_t	fs_blob_start;	
					
					
	user_size_t	fs_blob_size;	
} user_fsignatures_t;
#endif 

#define	LOCK_SH		0x01		
#define	LOCK_EX		0x02		
#define	LOCK_NB		0x04		
#define	LOCK_UN		0x08		

typedef struct fstore {
	unsigned int fst_flags;	
	int 	fst_posmode;	
	off_t	fst_offset;	
	off_t	fst_length;	
	off_t   fst_bytesalloc;	
} fstore_t;

typedef struct fbootstraptransfer {
  off_t fbt_offset;             
  size_t fbt_length;          
  void *fbt_buffer;             
} fbootstraptransfer_t;

#ifdef KERNEL

typedef struct user32_fbootstraptransfer {
  off_t fbt_offset;             
  user32_size_t fbt_length;          
  user32_addr_t fbt_buffer;             
} user32_fbootstraptransfer_t;

typedef struct user_fbootstraptransfer {
  off_t fbt_offset;             
  user_size_t fbt_length;		
  user_addr_t fbt_buffer;		
} user_fbootstraptransfer_t;

#endif 

#pragma pack(4)

struct log2phys {
	unsigned int	l2p_flags;	 
	off_t		l2p_contigbytes; 
					 
					 
	off_t		l2p_devoffset;   
					 
					 
};

#pragma pack()

#define	O_POPUP	   0x80000000   
#define	O_ALERT	   0x20000000	

#ifdef PRIVATE

struct fopenfrom {
	unsigned int	o_flags;	
	mode_t		o_mode;		
	char *		o_pathname;	
};

#ifdef KERNEL

struct user32_fopenfrom {
	unsigned int	o_flags;
	mode_t		o_mode;
	user32_addr_t	o_pathname;
};

struct user_fopenfrom {
	unsigned int	o_flags;
	mode_t		o_mode;
	user_addr_t	o_pathname;
};
#endif 

#endif 

#endif 

#ifndef KERNEL

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#ifndef _FILESEC_T
struct _filesec;
typedef struct _filesec	*filesec_t;
#define _FILESEC_T
#endif
typedef enum {
	FILESEC_OWNER = 1,
	FILESEC_GROUP = 2,
	FILESEC_UUID = 3,
	FILESEC_MODE = 4,
	FILESEC_ACL = 5,
	FILESEC_GRPUUID = 6,

	FILESEC_ACL_RAW = 100,
	FILESEC_ACL_ALLOCSIZE = 101
} filesec_property_t;

#define FILESEC_GUID FILESEC_UUID
#endif 

__BEGIN_DECLS
int	open(const char *, int, ...) __DARWIN_ALIAS_C(open);
int	creat(const char *, mode_t) __DARWIN_ALIAS_C(creat);
int	fcntl(int, int, ...) __DARWIN_ALIAS_C(fcntl);
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#ifdef PRIVATE

#ifndef _FILEPORT_T
#define _FILEPORT_T
typedef __darwin_mach_port_t fileport_t;
#define FILEPORT_NULL ((fileport_t)0)
#endif 

int     fileport_makeport(int, fileport_t*);
int     fileport_makefd(fileport_t);
#endif 
int	openx_np(const char *, int, filesec_t);

int open_dprotected_np ( const char *, int, int, int, ...);
int	flock(int, int);
filesec_t filesec_init(void);
filesec_t filesec_dup(filesec_t);
void	filesec_free(filesec_t);
int	filesec_get_property(filesec_t, filesec_property_t, void *);
int	filesec_query_property(filesec_t, filesec_property_t, int *);
int	filesec_set_property(filesec_t, filesec_property_t, const void *);
int	filesec_unset_property(filesec_t, filesec_property_t) __OSX_AVAILABLE_STARTING(__MAC_10_6, __IPHONE_3_2);
#define _FILESEC_UNSET_PROPERTY	((void *)0)
#define _FILESEC_REMOVE_ACL	((void *)1)
#endif 
__END_DECLS
#endif

#endif 
