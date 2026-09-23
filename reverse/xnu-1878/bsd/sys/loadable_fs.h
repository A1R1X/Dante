

#ifndef	_SYS_LOADABLE_FS_
#define _SYS_LOADABLE_FS_

#define FS_DIR_LOCATION		"/System/Library/Filesystems"
#define FS_DIR_SUFFIX		".fs"
#define FS_UTIL_SUFFIX		".util"
#define FS_OPEN_SUFFIX		".openfs.tiff"
#define FS_CLOSED_SUFFIX	".fs.tiff"
#define FS_NAME_SUFFIX		".name"
#define FS_LABEL_SUFFIX		".label"

#define FSUC_PROBE		'p'	
	 

#define FSUC_PROBEFORINIT	'P'	
	 

#define FSUC_MOUNT		'm'	
	 

#define FSUC_REPAIR		'r'	 
	

#define	FSUC_INITIALIZE		'i'	
	 

#define FSUC_UNMOUNT		'u'	
	 

#define FSUC_MOUNT_FORCE	'M'	

#define FSUR_RECOGNIZED		(-1)	

#define FSUR_UNRECOGNIZED	(-2)	
#define FSUR_IO_SUCCESS		(-3)	
#define FSUR_IO_FAIL		(-4)	
#define FSUR_IO_UNCLEAN		(-5)	

#define FSUR_INVAL		(-6)	
#define FSUR_LOADERR		(-7)	
#define FSUR_INITRECOGNIZED	(-8)	

#define	DEVICE_READONLY		"readonly"
#define	DEVICE_WRITABLE		"writable"

#define	DEVICE_REMOVABLE	"removable"
#define	DEVICE_FIXED		"fixed"

#define	MNTOPT_FS		"filesystem=" 
#define	MNTOPT_REMOVABLE	"removable"

#endif	
