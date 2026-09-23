

#ifndef _HFS_MOUNT_H_
#define _HFS_MOUNT_H_

#include <sys/appleapiopts.h>

#include <sys/mount.h>
#include <sys/time.h>

#define OVERRIDE_UNKNOWN_PERMISSIONS 0

#define UNKNOWNUID ((uid_t)99)
#define UNKNOWNGID ((gid_t)99)
#define UNKNOWNPERMISSIONS (S_IRWXU | S_IROTH | S_IXOTH)		

#ifdef __APPLE_API_UNSTABLE
struct hfs_mount_args {
#ifndef KERNEL
	char	*fspec;			
#endif
	uid_t	hfs_uid;		
	gid_t	hfs_gid;		
	mode_t	hfs_mask;		
	u_int32_t hfs_encoding;	
	struct	timezone hfs_timezone;	
	int		flags;			
	int     journal_tbuffer_size;   
	int		journal_flags;          
	int		journal_disable;        
};

#define HFSFSMNT_NOXONFILES	0x1	
#define HFSFSMNT_WRAPPER	0x2	
#define HFSFSMNT_EXTENDED_ARGS  0x4     

#define HFS_ENCODINGBIAS	1	    
#define HFS_EXTEND_FS		2
#define HFS_ENCODINGHINT	3	    
#define HFS_ENABLE_JOURNALING   0x082969
#define HFS_DISABLE_JOURNALING  0x031272
#define HFS_GET_JOURNAL_INFO    0x6a6e6c69
#define HFS_SET_PKG_EXTENSIONS  0x121031
#define HFS_REPLAY_JOURNAL	0x6a6e6c72
#define HFS_ENABLE_RESIZE_DEBUG 4	

#endif 

#endif 
