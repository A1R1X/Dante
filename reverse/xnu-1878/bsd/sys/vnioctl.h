

#ifndef _SYS_VNIOCTL_H_
#define _SYS_VNIOCTL_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#define _PATH_VNTAB	"/etc/vntab"	

typedef enum {
	vncontrol_readwrite_io_e = 0
} vncontrol_t;

struct vn_ioctl {
	char *		vn_file;	
	int			vn_size;	
	vncontrol_t	vn_control;
};

#ifdef KERNEL_PRIVATE

struct vn_ioctl_64 {
	u_int64_t	vn_file;	
	int			vn_size;	
	vncontrol_t	vn_control;
};

struct vn_ioctl_32 {
	u_int32_t	vn_file;	
	int			vn_size;	
	vncontrol_t	vn_control;
};

#endif 

#define VNIOCATTACH	_IOWR('F', 0, struct vn_ioctl)	
#define VNIOCDETACH	_IOWR('F', 1, struct vn_ioctl)	
#define VNIOCGSET	_IOWR('F', 2, u_int32_t )		
#define VNIOCGCLEAR	_IOWR('F', 3, u_int32_t )		
#define VNIOCUSET	_IOWR('F', 4, u_int32_t )		
#define VNIOCUCLEAR	_IOWR('F', 5, u_int32_t )		
#define VNIOCSHADOW	_IOWR('F', 6, struct vn_ioctl)	
#ifdef KERNEL_PRIVATE
#define VNIOCATTACH64	_IOWR('F', 0, struct vn_ioctl_64)	
#define VNIOCDETACH64	_IOWR('F', 1, struct vn_ioctl_64)	
#define VNIOCSHADOW64	_IOWR('F', 6, struct vn_ioctl_64)	
#ifdef __LP64__
#define VNIOCATTACH32	_IOWR('F', 0, struct vn_ioctl_32)	
#define VNIOCDETACH32	_IOWR('F', 1, struct vn_ioctl_32)	
#define VNIOCSHADOW32	_IOWR('F', 6, struct vn_ioctl_32)	
#endif
#endif 

#define VN_LABELS	0x1	
#define VN_FOLLOW	0x2	
#define VN_DEBUG	0x4	
#define VN_IO		0x8	
#define VN_DONTCLUSTER	0x10	
#define VN_RESERVE	0x20	

#endif	
