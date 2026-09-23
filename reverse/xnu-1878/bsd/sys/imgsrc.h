

#ifndef _SYS_IMGSRC_H_
#define _SYS_IMGSRC_H_

#include <stdint.h>

#define MNT_IMGSRC_BY_INDEX	0x20000000	

typedef struct imgsrc_info 
{
	uint32_t	ii_height;	
	uint32_t 	ii_flags;	
	dev_t		ii_dev;		
	char		ii_reserved[24];
} *imgsrc_info_t;

struct mnt_imgsrc_args {
	uint32_t 	mi_height;	
	uint32_t	mi_flags;	
	const char*	mi_devpath;	
};

#ifdef BSD_KERNEL_PRIVATE
struct user64_mnt_imgsrc_args {
	uint32_t 	mi_height;
	uint32_t	mi_flags;
	user64_addr_t 	mi_devpath;
}; 

struct user32_mnt_imgsrc_args {
	uint32_t 	mi_height;
	uint32_t	mi_flags;
	user32_addr_t	mi_devpath;
}; 
#endif 
#endif 
