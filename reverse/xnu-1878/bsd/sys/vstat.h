

#ifndef _SYS_VSTAT_H_
#define	_SYS_VSTAT_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#warning obsolete header! delete the include from your sources

#ifdef __APPLE_API_OBSOLETE

#include <sys/time.h>
#include <sys/attr.h>

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

struct vstat {
	fsid_t			vst_volid;		
	fsobj_id_t		vst_nodeid;		
	fsobj_type_t		vst_vnodetype;	
	fsobj_tag_t		vst_vnodetag;	
	mode_t	  		vst_mode;		
	nlink_t	  		vst_nlink;		
	uid_t	  		vst_uid;		
	gid_t	  		vst_gid;		
	dev_t			vst_dev;		
	dev_t	  		vst_rdev;		
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
	struct	timespec vst_atimespec;	
	struct	timespec vst_mtimespec;	
	struct	timespec vst_ctimespec;	
#else
	time_t	  		vst_atime;		
	long	  		vst_atimensec;	
	time_t	  		vst_mtime;		
	long	  		vst_mtimensec;	
	time_t	  		vst_ctime;		
	long	  		vst_ctimensec;	
#endif
	off_t	  		vst_filesize;	
	quad_t	  		vst_blocks;		
	u_int32_t 		vst_blksize;	
	u_int32_t 		vst_flags;		
};

#endif 
#endif 

#endif 
