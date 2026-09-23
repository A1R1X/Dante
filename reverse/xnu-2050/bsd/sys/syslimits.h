

#ifndef _SYS_SYSLIMITS_H_
#define _SYS_SYSLIMITS_H_

#include <sys/cdefs.h>

#if !defined(_ANSI_SOURCE)

#define	ARG_MAX		   (256 * 1024)	
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	CHILD_MAX		   266	
#define	GID_MAX		   2147483647U	
#endif 
#define	LINK_MAX		32767	
#define	MAX_CANON		 1024	
#define	MAX_INPUT		 1024	
#define	NAME_MAX		  255	
#define	NGROUPS_MAX		   16	
#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)
#define	UID_MAX		   2147483647U	

#define	OPEN_MAX		10240	

#endif 
#define	PATH_MAX		 1024	
#define	PIPE_BUF		  512	

#define	BC_BASE_MAX		   99	
#define	BC_DIM_MAX		 2048	
#define	BC_SCALE_MAX		   99	
#define	BC_STRING_MAX		 1000	
#define	CHARCLASS_NAME_MAX	   14	
#define	COLL_WEIGHTS_MAX	    2	
#define	EQUIV_CLASS_MAX		    2
#define	EXPR_NEST_MAX		   32	
#define	LINE_MAX		 2048	
#define	RE_DUP_MAX		  255	

#if __DARWIN_UNIX03
#define	NZERO			   20	
					
					
					
#else 
#define	NZERO			    0	
					
					
#endif 
#endif 

#endif 
